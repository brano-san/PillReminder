package tech.unispace.pillreminder

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import tech.unispace.pillreminder.data.AppDatabase
import tech.unispace.pillreminder.data.Backup
import tech.unispace.pillreminder.data.PressureDivider
import tech.unispace.pillreminder.data.Tracker
import tech.unispace.pillreminder.data.TrackerType

@RunWith(AndroidJUnit4::class)
class PressureDividerTest {
    @Test
    fun dividersFollowTrackerThroughBackupAndDeletion() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        try {
            val dao = db.trackerDao()
            val tracker = Tracker(id = 42, type = TrackerType.PRESSURE, startEpochDay = 20700)
            dao.upsert(tracker)
            dao.upsertPressureDivider(PressureDivider(trackerId = tracker.id, dayEpochDay = 20701, label = "Начало"))
            dao.upsertPressureDivider(dao.getPressureDividers().single().copy(label = "Смена лечения"))
            dao.upsert(tracker.copy(remindEnabled = false))
            val backup = Backup.exportJson(db)
            Backup.importJson(db, backup)
            val restored = dao.getAll().single()
            val divider = dao.getPressureDividers().single()
            assertEquals(restored.id, divider.trackerId)
            assertEquals(20701L, divider.dayEpochDay)
            assertEquals("Смена лечения", divider.label)
            assertTrue(dao.getAllEntries().isEmpty())

            dao.deleteWithHistory(restored.id)
            assertTrue(dao.getPressureDividers().isEmpty())
            val old = JSONObject(backup).put("version", 8).apply { remove("pressureDividers") }
            Backup.importJson(db, old.toString())
            assertEquals(TrackerType.PRESSURE, dao.getAll().single().type)
            assertTrue(dao.getPressureDividers().isEmpty())
        } finally {
            db.close()
        }
    }
}
