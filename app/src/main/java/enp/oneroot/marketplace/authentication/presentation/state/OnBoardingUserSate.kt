package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.presentation.modal.OnBoardingUser

/**
 * Represents the state of a user during the onboarding process.
 *
 * This data class encapsulates the current state of an onboarding user, including
 * the user's information as represented by the [OnBoardingUser] class.
 *
 * @property user The [OnBoardingUser] object containing details about the user being onboarded.
 *                 Defaults to an empty [OnBoardingUser] instance.
 */
data class OnBoardingUserSate(
	val user: OnBoardingUser = OnBoardingUser(),
)
