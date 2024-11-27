package com.example.markhetbuyerclient.connection.presentation.modal

data class Chat(
	val userId: String,
	val userName: String,
	val profilePictureUrl: String,
	val lastMessage: String,
	val lastMessageTime: String
)