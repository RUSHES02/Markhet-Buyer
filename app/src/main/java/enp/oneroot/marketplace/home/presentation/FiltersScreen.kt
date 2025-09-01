package enp.oneroot.marketplace.home.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.home.domain.BananaFilters
import enp.oneroot.marketplace.home.domain.DryCoconutFilters
import enp.oneroot.marketplace.home.domain.TenderCocFilters
import enp.oneroot.marketplace.home.domain.TurmericFilters
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.components.FilterTag
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.TenderCoconutFilterState
import enp.oneroot.marketplace.home.presentation.state.TurmericFilterState
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersScreen(
	navController: NavController,
	cropType: CropTypes,
	setFilters: (
		cnfReady: Boolean?,
		pakkaReady: Boolean?,
		farmerReported: Boolean?,
		districts: List<FilterTagUi>?,
		taluks: List<FilterTagUi>?,
		varieties: List<FilterTagUi>?,
		polishType: List<FilterTagUi>?,
		turmericType: List<FilterTagUi>?,
	) -> Unit,
	filtersState: FiltersState
) {
	val d = Log.d("FiltersScreen", "Filters: ${filtersState}")
	val analytics: Analytics = koinInject()
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	val districtList = filtersState.districts.toMutableList()
	val talukList = filtersState.taluks.toMutableList()
	val varietyFilterList = filtersState.varieties.toMutableList()
	var cnfReadyFilter = filtersState.cnfReady
	cnfReadyFilter = if (cropType == CropTypes.DRY_COCONUT) cnfReadyFilter.copy(name = stringResource(R.string.harvested))
		else cnfReadyFilter.copy(name = stringResource(R.string.pakka_ready))
	var mayBeReadyFilter = filtersState.mayBeReady.copy(name = stringResource(R.string.may_be_ready))
	var farmerReportedFilter = filtersState.farmerReported.copy(name = stringResource(R.string.farmer_reported))
	val polishedFilterList = (filtersState as? TurmericFilterState)?.polished?.toMutableList() ?: mutableListOf()
	val typeFilterList = (filtersState as? TurmericFilterState)?.type?.toMutableList() ?: mutableListOf()
	val cropReportedType: CropReportedType? = filtersState.cropReportedType
	val locationList = when (cropType) {
		CropTypes.TENDER_COCONUT -> TenderCocFilters.districtMap[lngTag]
		CropTypes.DRY_COCONUT -> DryCoconutFilters.districtMap[lngTag]
		CropTypes.TURMERIC -> TurmericFilters.districtMap[lngTag]
		CropTypes.BANANA -> BananaFilters.districtMap[lngTag]
		else -> emptyList()
	}!!.map {
		FilterTagUi(name = it, category = FilterCategory.DISTRICT, isSelected = false)
	}.toMutableList().apply {
		addAll(
			when (cropType) {
				CropTypes.TENDER_COCONUT -> TenderCocFilters.talukMap[lngTag]
				CropTypes.DRY_COCONUT -> DryCoconutFilters.talukMap[lngTag]
				CropTypes.TURMERIC -> TurmericFilters.talukMap[lngTag]
				CropTypes.BANANA -> BananaFilters.talukMap[lngTag]
				else -> emptyList()
			}!!.map {
				FilterTagUi(name = it, category = FilterCategory.TALUK, isSelected = false)
			}
		)
	}
	
	val varietyList = when (cropType) {
		CropTypes.TENDER_COCONUT -> TenderCocFilters.varietyMap[lngTag]
		CropTypes.DRY_COCONUT -> DryCoconutFilters.varietyMap[lngTag]
		CropTypes.TURMERIC -> TurmericFilters.varietyMap[lngTag]
		CropTypes.BANANA -> BananaFilters.varietyMap[lngTag]
		else -> emptyList()
	}!!.map {
		FilterTagUi(name = it, category = FilterCategory.VARIETY, isSelected = false)
	}.toMutableList()
	
	LaunchedEffect(Unit) {
		analytics.farm.trackFiltersPage()
	}
	Scaffold(
		modifier = Modifier.fillMaxSize(),
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.filters),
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
				category = stringResource(R.string.location),
				list = locationList,
				selectedList = (districtList + talukList).toMutableList(),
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
					category = stringResource(R.string.crop_variety),
					list = varietyList,
					selectedList = varietyFilterList,
					onAddFilter = { tag, selected ->
						if (selected) varietyFilterList.add(tag.copy(isSelected = true))
						else varietyFilterList.removeAll { it.name == tag.name }
					}
				)
			}
			
			if (cropType == CropTypes.TURMERIC) {
				val polishedList = TurmericFilters.polishTypeMap[lngTag]!!.map {
					FilterTagUi(name = it, category = FilterCategory.OTHER, isSelected = false)
				}.toMutableList()
				val typeList = TurmericFilters.turmericTypeMap[lngTag]!!.map {
					FilterTagUi(name = it, category = FilterCategory.OTHER, isSelected = false)
				}.toMutableList()
				CategoryFilter(
					category = stringResource(R.string.polish_type),
					list =  polishedList ,
					selectedList = polishedFilterList,
					onAddFilter = { tag, selected ->
						if (selected) polishedFilterList.add(tag.copy(isSelected = true))
						else polishedFilterList.removeAll { it.name == tag.name }
					}
				)
				
				CategoryFilter(
					category = stringResource(R.string.turmeric_type),
					list = typeList,
					selectedList = typeFilterList,
					onAddFilter = { tag, selected ->
						if (selected) typeFilterList.add(tag.copy(isSelected = true))
						else typeFilterList.removeAll { it.name == tag.name }
					}
				)
			}
			
			CategoryFilter(
				category = stringResource(R.string.crop_reported_type),
				list = mutableListOf(mayBeReadyFilter),
				selectedList = mutableListOf(mayBeReadyFilter, cnfReadyFilter, farmerReportedFilter),
				onAddFilter = { tag, selected ->
					if (selected){
						when(tag.category){
                            FilterCategory.PAKKA_READY -> {
								mayBeReadyFilter = mayBeReadyFilter.copy(isSelected = true)
								cnfReadyFilter = cnfReadyFilter.copy(isSelected = false)
								farmerReportedFilter = farmerReportedFilter.copy(isSelected = false)
							}
                            FilterCategory.MAYBE_READY -> {
								mayBeReadyFilter = mayBeReadyFilter.copy(isSelected = true)
								cnfReadyFilter = cnfReadyFilter.copy(isSelected = false)
								farmerReportedFilter = farmerReportedFilter.copy(isSelected = false)
							}
                            FilterCategory.FARMER_REPORTED -> {
								mayBeReadyFilter = mayBeReadyFilter.copy(isSelected = false)
								cnfReadyFilter = cnfReadyFilter.copy(isSelected = false)
								farmerReportedFilter = farmerReportedFilter.copy(isSelected = true)
							}
                            else -> {}
                        }
					}
				}
			)
			
//			CategoryFilter(
//				category = if (cropType != CropTypes.DRY_COCONUT) stringResource(R.string.is_crop_ready_to_harvest)
//					else stringResource(R.string.is_harvested),
//				list = mutableListOf(cnfReadyFilter),
//				selectedList = mutableListOf(cnfReadyFilter),
//				onAddFilter = { tag, selected ->
//					cnfReadyFilter = cnfReadyFilter.copy(isSelected = selected)
//				}
//			)
//
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier.fillMaxWidth(),
				text = stringResource(R.string.apply_filters),
				onClick = {
					Log.d("FiltersScreen", "Filters: $districtList || $talukList || $varietyFilterList")
					setFilters(
						cnfReadyFilter.isSelected,
						mayBeReadyFilter.isSelected,
						farmerReportedFilter.isSelected,
						districtList,
						talukList,
						varietyFilterList,
						polishedFilterList,
						typeFilterList,
					)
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
	selectedList: MutableList<FilterTagUi>,
	onAddFilter: (FilterTagUi, Boolean) -> Unit,
) {
	Log.d("FilterScreen", "Filters SelectedCategory: $selectedList")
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
				val isTagSelected = selectedList.any { it.name == tag.name && it.isSelected }
				FilterTag(
					filterTag = tag
						.copy(
							isSelected = isTagSelected
						),
					onClick = { selected ->
						Log.d("FilterScreen", "Filters Selected: $tag || $selected")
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
		filtersState = TenderCoconutFilterState(),
		navController = rememberNavController(),
		setFilters = { a, b, c, d, e, f, g, h -> },
	)
}