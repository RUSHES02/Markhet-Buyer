package enp.oneroot.marketplace.authentication.presentation.viewModel

sealed class AuthenticationAction {
	object Login : AuthenticationAction()
	object SignUp : AuthenticationAction()
}