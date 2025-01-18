package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.presentation.modal.LoginUser

data class OnBoardUserState(
	val user: LoginUser = LoginUser(),
)
