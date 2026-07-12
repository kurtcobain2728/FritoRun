package com.fritorun.data

data class MockUser(
    val email: String,
    val password: String,
    val name: String,
    val isDriver: Boolean
)

object MockAuthProvider {
    private val mockUsers = listOf(
        MockUser(
            email = "usuarioprueba@gmail.com",
            password = "123456",
            name = "Usuario Prueba",
            isDriver = false
        ),
        MockUser(
            email = "taxistaprueba@gmail.com",
            password = "12345678",
            name = "Taxista Prueba",
            isDriver = true
        )
    )

    var currentUser: MockUser? = null
        private set

    fun login(email: String, password: String): MockUser? {
        val user = mockUsers.find {
            it.email.equals(email.trim(), ignoreCase = true) && it.password == password
        }
        currentUser = user
        return user
    }

    fun logout() {
        currentUser = null
    }

    fun isLoggedIn(): Boolean = currentUser != null
}
