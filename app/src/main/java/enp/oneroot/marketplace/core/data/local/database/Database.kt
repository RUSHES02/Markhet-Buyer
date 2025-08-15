package enp.oneroot.marketplace.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import enp.oneroot.marketplace.core.data.local.mapper.Converters
import enp.oneroot.marketplace.priceControl.data.local.dao.PriceDao
import enp.oneroot.marketplace.priceControl.data.local.entity.PriceEntity

@Database(
	entities = [BuyerEntity::class, PriceEntity:: class],
	version = 3
)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val buyerDao: BuyerDao
	
	abstract val priceDao: PriceDao
}