package com.example.markhetbuyerclient.connection.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.connection.presentation.component.ChatItem
import com.example.markhetbuyerclient.connection.presentation.modal.Chat

@Composable
fun ChatListScreen(
	chats: List<Chat>,
	onChatClick: (String) -> Unit
) {
	Column(modifier = Modifier.fillMaxSize()) {
		// Title or Header for the Chat List
		Text(
			text = "Chats",
			style = MaterialTheme.typography.headlineMedium,
			modifier = Modifier
				.padding(16.dp)
				.fillMaxWidth()
		)
		
		LazyColumn(modifier = Modifier.fillMaxSize()) {
			items(chats.size) { index ->
				ChatItem(
					chat = chats[index],
					onChatClick = onChatClick,
					onCallClick = { userId ->
					}
				)
			}
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun ChatListScreenPreview() {
	val sampleChats = listOf(
		Chat(
			userId = "1",
			userName = "Alice Johnson",
			profilePictureUrl = "https://via.placeholder.com/150",
			lastMessage = "Hey! How's it going?",
			lastMessageTime = "10:30 AM"
		),
		Chat(
			userId = "2",
			userName = "Bob Smith",
			profilePictureUrl = "https://via.placeholder.com/150",
			lastMessage = "Are we meeting tomorrow?",
			lastMessageTime = "Yesterday"
		),
		Chat(
			userId = "3",
			userName = "Charlie Lee",
			profilePictureUrl = "https://via.placeholder.com/150",
			lastMessage = "I’ll send you the files.",
			lastMessageTime = "2:15 PM"
		)
	)
	
	ChatListScreen(chats = sampleChats, onChatClick = {})
}