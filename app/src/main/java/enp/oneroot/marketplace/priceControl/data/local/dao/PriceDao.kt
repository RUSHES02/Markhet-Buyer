package enp.oneroot.marketplace.priceControl.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.marketplace.priceControl.data.local.entity.PriceEntity

@Dao
interface PriceDao {
	
	@Upsert
	suspend fun upsertPrice(priceEntity: PriceEntity)
	
	@Query("SELECT * FROM price")
	fun getAllPrice(): List<PriceEntity>?
	
	@Query("SELECT * FROM price WHERE id = :id")
	fun getPriceById(id: String): PriceEntity?
	
	@Query("SELECT * FROM price WHERE cropVariety = :variety")
	fun getPriceByVariety(variety: String): PriceEntity?
	
	@Query("DELETE FROM price WHERE id = :id")
	suspend fun deletePriceById(id: String)
	
	@Query("DELETE FROM price")
	suspend fun deleteAllPrice()
}