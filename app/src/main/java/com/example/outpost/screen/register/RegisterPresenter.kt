package com.example.outpost.screen.register

class RegisterPresenter(
    private val view: RegisterContract.View,
    private val repo: UserRepo
) : RegisterContract.Presenter {

    override fun register(username: String, email: String, pass: String, repass: String) {

        if (username.isEmpty() || email.isEmpty() || pass.isEmpty() || repass.isEmpty()) {
            view.showError("Please fill all fields")
            return
        }

        if (pass != repass) {
            view.showError("Password mismatch")
            return
        }

        repo.register(username, email, pass)

        view.showSuccess()
        view.goToLogin()
    }
}