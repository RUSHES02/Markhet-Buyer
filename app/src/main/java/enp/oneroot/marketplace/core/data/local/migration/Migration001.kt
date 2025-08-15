package enp.oneroot.marketplace.core.data.local.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // Convert crops to JSON array format
        val cursor = db.query(
            "SELECT name FROM sqlite_master WHERE type='table' AND name='buyerentity'"
        )
        val exists = cursor.count > 0
        cursor.close()
        if (exists) {
            try {
                db.execSQL("UPDATE buyerentity SET crops = json_array(crops)")
            } catch (e: Exception) {
                // If buyer table doesn't exist or crops already formatted
            }

            db.execSQL("ALTER TABLE buyerentity ADD COLUMN state TEXT NOT NULL DEFAULT ''")
            db.execSQL("ALTER TABLE buyerentity ADD COLUMN profileImage TEXT NOT NULL DEFAULT ''")
            db.execSQL("ALTER TABLE buyerentity ADD COLUMN score INTEGER NOT NULL DEFAULT 0")
            db.execSQL("ALTER TABLE buyerentity ADD COLUMN userPlan TEXT NOT NULL DEFAULT 'Free'")
        }
    }
}
