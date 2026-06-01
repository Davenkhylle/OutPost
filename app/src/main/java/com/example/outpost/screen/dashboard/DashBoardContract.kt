package com.example.outpost.screen.dashboard

interface DashboardContract {

    interface View {
        fun showWelcome(username: String)
    }

    interface Presenter {
        fun loadUser(username: String?)
    }
}