package com.example.markhetbuyerclient.home.presentation.modals

import com.example.markhetbuyerclient.home.domain.modal.FilterCategory

data class FilterTagUi(
	val name: String,
	val category: FilterCategory = FilterCategory.OTHER,
	val isSelected: Boolean,
	val variableName: String = ""
)
