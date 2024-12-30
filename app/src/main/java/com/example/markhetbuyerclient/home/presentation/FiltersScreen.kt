package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.home.domain.BananaFilters
import com.example.markhetbuyerclient.home.domain.DryCoconutFilters
import com.example.markhetbuyerclient.home.domain.TenderCocFilters
import com.example.markhetbuyerclient.home.domain.TurmericFilters
import com.example.markhetbuyerclient.home.domain.modal.FilterCategory
import com.example.markhetbuyerclient.home.presentation.components.FilterTag
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.home.presentation.state.TenderCoconutFilterState
import com.example.markhetbuyerclient.home.presentation.state.TurmericFilterState
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersScreen(
	navController: NavController,
	cropType: CropTypes,
	setHarvestedFilter: (Boolean) -> Unit,
	setVerifiedFilter: (Boolean) -> Unit,
	setLocationFilter: (List<FilterTagUi>, List<FilterTagUi>) -> Unit,
	setVarietyFilter: (List<FilterTagUi>) -> Unit,
	setTurmericFilter: (List<FilterTagUi>, List<FilterTagUi>) -> Unit,
	applyFilters: () -> Unit,
	filtersState: FiltersState
) {
	val districtList = filtersState.districts.toMutableList()
	val talukList = filtersState.taluks.toMutableList()
	val varietyFilterList = filtersState.varieties.toMutableList()
	var harvestFilter = filtersState.harvested
	harvestFilter = if (cropType == CropTypes.DRY_COCONUT) harvestFilter.copy(name = "Harvested") else harvestFilter
	var verifiedFilter = filtersState.verified
	val polishedFilterList = (filtersState as? TurmericFilterState)?.polished?.toMutableList() ?: mutableListOf()
	val typeFilterList = (filtersState as? TurmericFilterState)?.type?.toMutableList() ?: mutableListOf()
	
	val locationList = when (cropType) {
		CropTypes.TENDER_COCONUT -> TenderCocFilters.districtList
		CropTypes.DRY_COCONUT -> DryCoconutFilters.districtList
		CropTypes.TURMERIC -> TurmericFilters.districtList
		CropTypes.BANANA -> BananaFilters.districtList
	}.map {
		FilterTagUi(name = it, category = FilterCategory.DISTRICT, isSelected = false)
	}.toMutableList().apply {
		addAll(
			when (cropType) {
				CropTypes.TENDER_COCONUT -> TenderCocFilters.talukList
				CropTypes.DRY_COCONUT -> DryCoconutFilters.talukList
				CropTypes.TURMERIC -> TurmericFilters.talukList
				CropTypes.BANANA -> BananaFilters.talukList
			}.map {
				FilterTagUi(name = it, category = FilterCategory.TALUK, isSelected = false)
			}
		)
	}
	
	val varietyList = when (cropType) {
		CropTypes.TENDER_COCONUT -> TenderCocFilters.varietyList
		CropTypes.DRY_COCONUT -> DryCoconutFilters.varietyList
		CropTypes.TURMERIC -> TurmericFilters.varietyList
		CropTypes.BANANA -> BananaFilters.varietyList
	}.map {
		FilterTagUi(name = it, category = FilterCategory.VARIETY, isSelected = false)
	}.toMutableList()
	
	Scaffold(
		modifier = Modifier.fillMaxSize(),
		topBar = {
			CustomAppBar(
				title = "Filters",
				onBackClick = { navController.popBackStack() }
			)
		}
	) { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding)
				.padding(16.dp)
				.verticalScroll(rememberScrollState()),
			verticalArrangement = Arrangement.spacedBy(25.dp)
		) {
			CategoryFilter(
				category = "Location",
				list = locationList,
				onAddFilter = { tag, selected ->
					if (tag.category == FilterCategory.DISTRICT) {
						if (selected) districtList.add(tag.copy(isSelected = true))
						else districtList.removeAll { it.name == tag.name }
					} else {
						if (selected) talukList.add(tag.copy(isSelected = true))
						else talukList.removeAll { it.name == tag.name }
					}
				}
			)
			
			if (varietyList.size > 1) {
				CategoryFilter(
					category = "Crop Variety",
					list = varietyList,
					onAddFilter = { tag, selected ->
						if (selected) varietyList.add(tag.copy(isSelected = true))
						else varietyList.remove(tag.copy(isSelected = false))
					}
				)
			}
			
			if (cropType == CropTypes.TURMERIC) {
				val polishedList = TurmericFilters.polishTypeList.map {
					FilterTagUi(name = it, category = FilterCategory.OTHER, isSelected = false)
				}.toMutableList()
				val typeList = TurmericFilters.turmericTypeList.map {
					FilterTagUi(name = it, category = FilterCategory.OTHER, isSelected = false)
				}.toMutableList()
				CategoryFilter(
					category = "Polish Type",
					list =  polishedList ,
					onAddFilter = { tag, selected ->
						if (selected) polishedFilterList.add(tag.copy(isSelected = true))
						else polishedFilterList.remove(tag.copy(isSelected = false))
					}
				)
				
				CategoryFilter(
					category = "Turmeric Type",
					list = typeList,
					onAddFilter = { tag, selected ->
						if (selected) typeFilterList.add(tag.copy(isSelected = true))
						else typeFilterList.remove(tag.copy(isSelected = false))
					}
				)
			}
			
			CategoryFilter(
				category = "Is Farm Verified",
				list = mutableListOf(verifiedFilter),
				onAddFilter = { tag, selected ->
					verifiedFilter = verifiedFilter.copy(isSelected = selected)
				}
			)
			
			CategoryFilter(
				category = if (cropType != CropTypes.DRY_COCONUT) "Is Crop Ready To Harvest" else "Is Harvested",
				list = mutableListOf(harvestFilter),
				onAddFilter = { tag, selected ->
					harvestFilter = harvestFilter.copy(isSelected = selected)
				}
			)
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier.fillMaxWidth(),
				text = "Apply Filters",
				onClick = {
					setHarvestedFilter(harvestFilter.isSelected)
					setVerifiedFilter(verifiedFilter.isSelected)
					setLocationFilter(districtList, talukList)
					setVarietyFilter(varietyFilterList)
					setTurmericFilter(polishedFilterList, typeFilterList)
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
			style = MaterialTheme.typography.labelMedium,
			color = greySecondary1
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
		filtersState = TenderCoconutFilterState(),
		navController = rememberNavController(),
		setTurmericFilter = {a, b -> },
	)
}