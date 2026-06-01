package com.example.outpost.screen.register

data class User(
    val username: String,
    val email: String,
    val password: String
)

object UserRepo {

    private val users = mutableListOf<User>()

    fun register(username: String, email: String, password: String) {
        users.add(User(username, email, password))
    }

    fun getUsers(): List<User> {
        return users
    }

    fun findUser(username: String, password: String): User? {
        return users.find { it.username == username && it.password == password }
    }
}