package enp.oneroot.marketplace.home.presentation.modals

import enp.oneroot.marketplace.home.domain.modal.FilterCategory

/**
 * Represents a filter tag in the user interface.
 *
 * This data class holds the information needed to display and interact with a filter tag
 * in a UI component, such as a chip or a button. It includes the tag's name, the category it
 * belongs to, its selection state, and an optional variable name for internal use.
 *
 * @property name The display name of the filter tag, shown to the user.
 * @property category The category to which this filter tag belongs. Defaults to [FilterCategory.OTHER].
 * @property isSelected Indicates whether the filter tag is currently selected.
 * @property variableName An optional internal variable name associated with this tag.
 *                       This can be used for filtering or other backend operations. Defaults to an empty string.
 */
data class FilterTagUi(
	val name: String,
	val category: FilterCategory = FilterCategory.OTHER,
	val isSelected: Boolean,
	val variableName: String = ""
)
