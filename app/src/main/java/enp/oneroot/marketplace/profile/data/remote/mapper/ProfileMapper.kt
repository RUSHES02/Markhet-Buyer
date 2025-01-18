package enp.oneroot.marketplace.profile.data.remote.mapper

import enp.oneroot.marketplace.profile.data.remote.dto.UpdateUserDto
import enp.oneroot.marketplace.profile.domain.modal.UpdateUser

fun UpdateUserDto.toUpdateUser(): UpdateUser{
	return UpdateUser(
		message = message,
		status = status
	)
}
