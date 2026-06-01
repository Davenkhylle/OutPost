package com.example.outpost.screen.login

interface LoginContract {
    interface View {
        fun showLoginSuccess(username: String)
        fun showError(message: String)
    }

    interface Presenter {
        fun login(username: String, pass: String)
    }
}