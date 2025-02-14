package enp.oneroot.marketplace.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BuyerDao {
	
	@Upsert
	suspend fun updateBuyer(buyer: BuyerEntity)
	
	@Query("SELECT * FROM buyerentity")
	fun getBuyerDetails(): Flow<BuyerEntity>
	
	@Query("DELETE FROM buyerentity")
	fun deleteBuyer()
}