package id.ac.polbeng.akshaandestian.onlineservice.activities

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.akshaandestian.onlineservice.databinding.ActivityLoginBinding
import id.ac.polbeng.akshaandestian.onlineservice.helpers.SessionHandler
import id.ac.polbeng.akshaandestian.onlineservice.models.LoginResponse
import id.ac.polbeng.akshaandestian.onlineservice.models.User
import id.ac.polbeng.akshaandestian.onlineservice.services.ServiceBuilder
import id.ac.polbeng.akshaandestian.onlineservice.services.UserService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val session = SessionHandler(applicationContext)
        if (session.isLoggedIn()) {
            loadMainActivity()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (TextUtils.isEmpty(email)) {
                binding.etEmail.error = "Email tidak boleh kosong!"
                binding.etEmail.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(password)) {
                binding.etPassword.error = "Password tidak boleh kosong!"
                binding.etPassword.requestFocus()
                return@setOnClickListener
            }

            val filter = HashMap<String, String>()
            filter["email"] = email
            filter["password"] = password

            val userService: UserService = ServiceBuilder.buildService(UserService::class.java)
            val requestCall: Call<LoginResponse> = userService.loginUser(filter)

            showLoading(true)

            requestCall.enqueue(object : Callback<LoginResponse> {
                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    showLoading(false)
                    Toast.makeText(
                        this@LoginActivity,
                        "Error terjadi ketika sedang login: $t",
                        Toast.LENGTH_LONG
                    ).show()
                }

                override fun onResponse(
                    call: Call<LoginResponse>,
                    response: Response<LoginResponse>
                ) {
                    showLoading(false)
                    val loginResponse: LoginResponse? = response.body()
                    if (response.isSuccessful && loginResponse != null && !loginResponse.error) {
                        val user: User? = loginResponse.data
                        if (user != null) {
                            session.saveUser(user)
                            Toast.makeText(
                                this@LoginActivity,
                                "Pengguna ${user.nama} dengan email ${user.email} berhasil login!",
                                Toast.LENGTH_LONG
                            ).show()
                            loadMainActivity()
                        } else {
                            Toast.makeText(
                                this@LoginActivity,
                                "Gagal login: Data pengguna tidak ditemukan",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    } else {
                        Toast.makeText(
                            this@LoginActivity,
                            "Gagal login: " + (loginResponse?.message ?: response.message()),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            })
        }

        binding.tvDaftar.setOnClickListener {
            val intent = Intent(applicationContext, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadMainActivity() {
        val intent = Intent(applicationContext, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
