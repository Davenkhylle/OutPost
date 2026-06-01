package com.example.outpost.screen.dashboard

class DashboardPresenter(
    private val view: DashboardContract.View
) : DashboardContract.Presenter {

    override fun loadUser(username: String?) {
        view.showWelcome(username ?: "User")
    }
}