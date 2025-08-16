package enp.oneroot.marketplace.core.data.local.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.DeleteColumn
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.AutoMigrationSpec
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import enp.oneroot.marketplace.core.data.local.mapper.Converters
import enp.oneroot.marketplace.priceControl.data.local.dao.PriceDao
import enp.oneroot.marketplace.priceControl.data.local.entity.PriceEntity

@Database(
	entities = [BuyerEntity::class, PriceEntity:: class],
	version = 2,
	autoMigrations = [
		AutoMigration(from = 1, to = 2),
//		AutoMigration(from = 2, to = 3),
//		AutoMigration(from = 3, to = 4),
	]
)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {

	@DeleteColumn(tableName = "buyerentity", columnName = "cropList")
	class BuyerMigrations: AutoMigrationSpec
	abstract val buyerDao: BuyerDao
	
	abstract val priceDao: PriceDao
}