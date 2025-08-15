package enp.oneroot.marketplace.core.data.local.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // 1. Create new table with correct schema
        db.execSQL("""
            CREATE TABLE buyer_new (
                id TEXT NOT NULL PRIMARY KEY,
                crops TEXT NOT NULL,
                district TEXT NOT NULL,
                isVerified INTEGER NOT NULL,
                language TEXT NOT NULL,
                mobileNumber TEXT NOT NULL,
                name TEXT NOT NULL,
                pincode TEXT NOT NULL,
                taluk TEXT NOT NULL,
                village TEXT NOT NULL,
                state TEXT NOT NULL DEFAULT '',
                profileImage TEXT DEFAULT NULL,
                score INTEGER NOT NULL DEFAULT 0,
                userPlan TEXT NOT NULL DEFAULT 'Free'
            )
        """)

//        // 2. Copy existing data (convert crops from plain string to JSON array string)
//        database.execSQL("""
//            INSERT INTO buyer_new (id, crops, district, isVerified, language, mobileNumber, name, pincode, taluk, village, state)
//            SELECT id, json_array(crops), district, isVerified, language, mobileNumber, name, pincode, taluk, village, '', NULL
//            FROM buyer
//        """)

        // 3. Drop old table and rename new
        db.execSQL("DROP TABLE buyer")
        db.execSQL("ALTER TABLE buyer_new RENAME TO buyer")
    }
}
