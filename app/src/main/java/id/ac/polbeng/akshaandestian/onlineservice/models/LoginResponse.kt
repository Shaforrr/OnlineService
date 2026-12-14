package id.ac.polbeng.akshaandestian.onlineservice.models

data class LoginResponse(
    val message: String,
    val error: Boolean,
    val data: User? = null
)
