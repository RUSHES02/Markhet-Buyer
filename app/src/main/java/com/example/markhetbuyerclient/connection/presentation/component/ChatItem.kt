package com.example.markhetbuyerclient.connection.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.markhetbuyerclient.connection.presentation.modal.Chat

@Composable
fun ChatItem(
	chat: Chat,
	onChatClick: (String) -> Unit,
	onCallClick: (String) -> Unit // New callback for call button
) {
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.clickable { onChatClick(chat.userId) }
			.padding(16.dp)
	) {
		// Profile Picture
		AsyncImage(
			model = chat.profilePictureUrl,
			contentDescription = "${chat.userName}'s Profile Picture",
			contentScale = ContentScale.Crop,
			modifier = Modifier
				.size(48.dp)
				.background(Color.Gray, CircleShape)
				.padding(2.dp)
				.background(Color.White, CircleShape)
				.clip(CircleShape)
		)
		
		Spacer(modifier = Modifier.width(16.dp))
		
		Column(
			modifier = Modifier
				.weight(1f)
				.align(Alignment.CenterVertically)
		) {
			// Name
			Text(
				text = chat.userName,
				style = MaterialTheme.typography.titleMedium,
				fontWeight = FontWeight.Bold
			)
			
			// Last Message
			Text(
				text = chat.lastMessage,
				style = MaterialTheme.typography.bodyMedium,
				color = Color.Gray,
				maxLines = 1,
				overflow = TextOverflow.Ellipsis
			)
		}
		
		// Time and Call Button
		Column(
			horizontalAlignment = Alignment.End,
			modifier = Modifier.align(Alignment.CenterVertically)
		) {
			// Time
			Text(
				text = chat.lastMessageTime,
				style = MaterialTheme.typography.bodySmall,
				color = Color.Gray
			)
			
			Spacer(modifier = Modifier.height(8.dp))
			
			// Call Button
			IconButton(
				onClick = { onCallClick(chat.userId) } // Trigger callback when clicked
			) {
				Icon(
					imageVector = Icons.Default.Call, // Material Icon for Call
					contentDescription = "Call ${chat.userName}",
					tint = MaterialTheme.colorScheme.primary
				)
			}
		}
	}
}

@Preview
@Composable
private fun ChatItemPreview() {
	ChatItem(
		chat = Chat(
			lastMessage = "",
			lastMessageTime = "",
			profilePictureUrl = "",
			userId = "",
			userName = "Abhijaan"
		),
		onChatClick = {},
		onCallClick = {}
	)
}