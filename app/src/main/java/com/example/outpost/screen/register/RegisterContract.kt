package com.example.outpost.screen.register

interface RegisterContract {

    interface View {
        fun showSuccess()
        fun showError(message: String)
        fun goToLogin()
    }

    interface Presenter {
        fun register(username: String, email: String, pass: String, repass: String)
    }
}