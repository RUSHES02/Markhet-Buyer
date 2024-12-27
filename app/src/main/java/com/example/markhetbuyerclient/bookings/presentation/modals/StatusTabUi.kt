package com.example.markhetbuyerclient.bookings.presentation.modals

import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.bookings.presentation.components.StatusBarType

var StatusList = mutableListOf(
	listOf(
		BookingStatusUi(
			status = BookingStatus.INITIATED,
			heading = "Booking Initiated",
			subheading = "Your order has been placed successfully.",
			barType = StatusBarType.COMPLETED
		),
	),
	listOf(
		BookingStatusUi(
			status = BookingStatus.PENDING,
			heading = "Order Pending",
			subheading = "Your order has been placed successfully.",
			barType = StatusBarType.COMPLETED
		),
	),
	mutableListOf(
		BookingStatusUi(
			status = BookingStatus.BOOKED,
			heading = "Booking Status",
			subheading = "Your order has been placed successfully.",
			barType = StatusBarType.COMPLETED
		),
		BookingStatusUi(
			status = BookingStatus.REJECTED,
			heading = "Booking Status",
			subheading = "Your order is pending. The farmer will respond shortly.",
			barType = StatusBarType.FAILED
		),
	),
	mutableListOf(
		BookingStatusUi(
			status = BookingStatus.COMPLETED,
			heading = "Order Completeness",
			subheading = "Your order has been successfully completed.",
			barType = StatusBarType.COMPLETED
		),
		BookingStatusUi(
			status = BookingStatus.CANCELLED,
			heading = "Order Completeness",
			subheading = "The order could not be completed. Please check the details and try again or contact support for assistance.",
			barType = StatusBarType.FAILED
		),
	)
)