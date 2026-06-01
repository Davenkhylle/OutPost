package com.example.outpost.screen.login

import com.example.outpost.screen.register.UserRepo

class LoginPresenter(
    private val view: LoginContract.View
) : LoginContract.Presenter {

    override fun login(username: String, pass: String) {

        if (username.isEmpty() || pass.isEmpty()) {
            view.showError("Please fill all fields")
            return
        }

        val user = UserRepo.getUsers().find {
            it.username == username && it.password == pass
        }

        if (user != null) {
            view.showLoginSuccess(username)
        } else {
            view.showError("Invalid username or password")
        }
    }
}