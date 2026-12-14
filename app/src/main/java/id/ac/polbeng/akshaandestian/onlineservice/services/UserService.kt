package id.ac.polbeng.akshaandestian.onlineservice.services

import id.ac.polbeng.akshaandestian.onlineservice.models.DefaultResponse
import id.ac.polbeng.akshaandestian.onlineservice.models.LoginResponse
import id.ac.polbeng.akshaandestian.onlineservice.models.User
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.QueryMap

interface UserService {
    @GET("login")
    fun loginUser(
        @QueryMap filter: HashMap<String, String>
    ): Call<LoginResponse>

    @POST("users")
    fun registerUser(
        @Body newUser: User
    ): Call<DefaultResponse>
}
