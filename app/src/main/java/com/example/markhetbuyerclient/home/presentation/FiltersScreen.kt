package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.home.domain.BananaFilters
import com.example.markhetbuyerclient.home.domain.DryCoconutFilters
import com.example.markhetbuyerclient.home.domain.TenderCocFilters
import com.example.markhetbuyerclient.home.domain.TurmericFilters
import com.example.markhetbuyerclient.home.domain.modal.FilterCategory
import com.example.markhetbuyerclient.home.presentation.components.FilterTag
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.ui.theme.greyDark
import com.example.markhetbuyerclient.ui.theme.primaryColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersScreen(
	navController: NavController,
	cropType: CropTypes,
	setHarvestedFilter: (Boolean) -> Unit,
	setVerifiedFilter: (Boolean) -> Unit,
	setLocationFilter: (List<FilterTagUi>, List<FilterTagUi>) -> Unit,
	setVarietyFilter: (List<FilterTagUi>) -> Unit,
	applyFilters: () -> Unit,
	filtersState: FiltersState,
) {
	val districtList: MutableList<FilterTagUi> = filtersState.districts.toMutableList()
	val talukList: MutableList<FilterTagUi> = filtersState.taluks.toMutableList()
	val varietyFilterList: MutableList<FilterTagUi> = filtersState.varieties.toMutableList()
	var harvestFilter = filtersState.harvested
	var verifiedFilter = filtersState.verified
	
	Scaffold(
		modifier = Modifier
			.fillMaxSize(),
		topBar = {
			TopAppBar(
				title = {
					Text(
						modifier = Modifier,
						textAlign = TextAlign.Center,
						text = "Filters",
						fontSize = 21.sp
					)
				},
				navigationIcon = {
					IconButton(
						onClick = {
							navController.popBackStack()
						}
					) {
						Icon(
							imageVector = Icons.Default.ArrowBackIosNew,
							contentDescription = "Back"
						)
					}
				},
				expandedHeight = 50.dp
			)
		}
	) { innerPadding ->
		Column (
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
				.padding(16.dp)
				.verticalScroll(rememberScrollState()),
			verticalArrangement = Arrangement.spacedBy(25.dp)
		){
			val locationList: MutableList<FilterTagUi> = when (cropType) {
				CropTypes.TENDER_COCONUT -> {
					val list = TenderCocFilters.districtList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.DISTRICT,
							isSelected = false
						)
					}.toMutableList()
					list.addAll(
						TenderCocFilters.talukList.map {
							FilterTagUi(
								name = it,
								category = FilterCategory.TALUK,
								isSelected = false
							)
						}
					)
					list
				}
				
				CropTypes.DRY_COCONUT -> {
					val list = DryCoconutFilters.districtList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.DISTRICT,
							isSelected = false
						)
					}.toMutableList()
					list.addAll(
						TenderCocFilters.talukList.map {
							FilterTagUi(
								name = it,
								category = FilterCategory.TALUK,
								isSelected = false
							)
						}
					)
					list
				}
				
				CropTypes.TURMERIC -> {
					val list = TurmericFilters.districtList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.DISTRICT,
							isSelected = false
						)
					}.toMutableList()
					list.addAll(
						TurmericFilters.talukList.map {
							FilterTagUi(
								name = it,
								category = FilterCategory.TALUK,
								isSelected = false
							)
						}
					)
					list
				}
				
				CropTypes.BANANA -> {
					val list = BananaFilters.districtList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.DISTRICT,
							isSelected = false
						)
					}.toMutableList()
					list.addAll(
						BananaFilters.talukList.map {
							FilterTagUi(
								name = it,
								category = FilterCategory.TALUK,
								isSelected = false
							)
						}
					)
					list
				}
			}
			CategoryFilter(
				category = "Location",
				list = locationList,
				onAddFilter = { tag, selected ->
					if(tag.category == FilterCategory.DISTRICT){
						if (selected){
							districtList.add(tag.copy(isSelected = true))
						}else{
							districtList.removeAll { it.name == tag.name }
						}
					}else {
						if (selected){
							talukList.add(tag.copy(isSelected = true))
						}else{
							talukList.removeAll { it.name == tag.name }
						}
					}
				},
			)
			
			val varietyList: MutableList<FilterTagUi> = when (cropType) {
				CropTypes.TENDER_COCONUT -> {
					TenderCocFilters.varietyList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.VARIETY,
							isSelected = false
						)
					}.toMutableList()
				}
				CropTypes.DRY_COCONUT -> {
					DryCoconutFilters.varietyList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.VARIETY,
							isSelected = false
						)
					}.toMutableList()
				}
				CropTypes.TURMERIC -> {
					TurmericFilters.varietyList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.VARIETY,
							isSelected = false
						)
					}.toMutableList()
				}
				CropTypes.BANANA -> {
					BananaFilters.varietyList.map {
						FilterTagUi(
							name = it,
							category = FilterCategory.VARIETY,
							isSelected = false
						)
					}.toMutableList()
				}
			}
			if (varietyList.size > 1) {
				CategoryFilter(
					category = "Crop Variety",
					list = varietyList,
					onAddFilter = { tag, selected ->
						if (selected) {
							varietyList.add(tag.copy(isSelected = true))
						} else {
							varietyList.remove(tag.copy(isSelected = false))
						}
					},
				)
			}
			
			CategoryFilter(
				category = "Is Farm Verified",
				list = mutableListOf(verifiedFilter),
				onAddFilter = { tag, selected ->
					verifiedFilter = verifiedFilter.copy(isSelected = selected)
				},
			)
			
			CategoryFilter(
				category = "Is Crop ready to Harvest",
				list = mutableListOf(harvestFilter),
				onAddFilter = { tag, selected ->
					harvestFilter = harvestFilter.copy(isSelected = selected)
				},
			)
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Apply Filters",
				onClick = {
					setHarvestedFilter(harvestFilter.isSelected)
					setVerifiedFilter(verifiedFilter.isSelected)
					setLocationFilter(
						districtList,
						talukList
					)
					setVarietyFilter(varietyFilterList)
					applyFilters()
					navController.popBackStack()
				}
			)
		}
	}
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CategoryFilter(
	category: String,
	list: MutableList<FilterTagUi>,
	onAddFilter: (FilterTagUi, Boolean) -> Unit,
) {
	Column(
		modifier = Modifier
			.fillMaxWidth(),
		verticalArrangement = Arrangement
			.spacedBy(16.dp),
	) {
		Text(
			text = category,
			fontSize = 16.sp,
			lineHeight = 24.sp,
			color = greyDark
		)
	
		FlowRow (
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp)
		){
			list.forEach { tag ->
				FilterTag(
					filterTag = tag,
					onClick = { selected ->
						onAddFilter(tag, selected)
					}
				)
			}
		}
	}
}

@Preview
@Composable
private fun FiltersScreenPreview() {
	FiltersScreen(
		cropType = CropTypes.TURMERIC,
		setHarvestedFilter = { },
		setVerifiedFilter = { },
		setLocationFilter = { a, b -> },
		setVarietyFilter = { },
		applyFilters = { },
		filtersState = FiltersState(),
		navController = rememberNavController(),
	)
}