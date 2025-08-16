package enp.oneroot.marketplace.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import enp.oneroot.marketplace.core.domain.modal.UserPlan

/**
 * Represents a buyer entity in the local rooms database.
 *
 * This class defines the structure of a buyer record, including their unique ID,
 * the crops they are interested in, their location details, verification status,
 * preferred language, contact number, name, and address information.
 */
@Entity
data class BuyerEntity (
	@PrimaryKey
	val id: String,
	val crops: List<String>,
	val cropList: List<String>,
	val state: String,
	val district: String,
	val isVerified: Boolean,
	val language: String,
	val mobileNumber: String,
	val name: String,
	val pincode: String,
	val taluk: String,
	val village: String,
	val profileImage: String,
	val score: Int = 0,
	val userPlan: String = "Free",
)