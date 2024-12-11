package com.example.markhetbuyerclient.profile.data.remote.mapper

import com.example.markhetbuyerclient.profile.data.remote.dto.UpdateUserDto
import com.example.markhetbuyerclient.profile.domain.modal.UpdateUser

fun UpdateUserDto.toUpdateUser(): UpdateUser{
	return UpdateUser(
		message = message,
		status = status
	)
}
