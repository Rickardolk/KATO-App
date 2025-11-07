package com.example.katoapp.viewModel

import android.content.Context
import android.widget.Toast
import androidx.compose.material3.TopAppBar
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.database
import kotlinx.coroutines.launch

class AuthenticationViewModel : ViewModel() {
    val autRef = FirebaseAuth.getInstance()
    val dbRef = FirebaseDatabase.getInstance().getReference("db_kato/pengguna")

    fun register(
        username: String,
        email: String,
        password: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch {
            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()){
                autRef.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful){
                            val userId = autRef.currentUser?.uid
                            val user  = mapOf(
                                "username" to username,
                                "email" to email
                            )
                            userId?.let {
                                dbRef.child(it).setValue(user)
                                    .addOnSuccessListener {
                                        navController.navigate("Dashboard_user")
                                        Toast.makeText(
                                            context,
                                            "Register Berhasil",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }
                        }
                    }
                    .addOnFailureListener {
                        Toast.makeText(
                            context,
                            "Email sudah terdaftar",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            } else {
                Toast.makeText(
                    context,
                    "Kolom tidak boleh kodong",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun login(
        email: String,
        password: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch {
            if (email.isNotEmpty() && password.isNotEmpty()){
                autRef.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            navController.navigate("Dashboard_User")
                            Toast.makeText(
                                context,
                                "Login Berhasil",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                    .addOnFailureListener {
                        Toast.makeText(
                            context,
                            "Password salah",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            } else {
                Toast.makeText(
                    context,
                    "Kolom tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun resetPass(
        email: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch {
            if (email.isNotEmpty()){
                autRef.sendPasswordResetEmail(email)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful){
                            navController.navigate("Login_Screen")
                            Toast.makeText(
                                context,
                                "Pesan reset password dikirim ke email anda",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                    .addOnFailureListener {
                        Toast.makeText(
                            context,
                            "Email tidak terdaftar",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            } else {
                Toast.makeText(
                    context,
                    "Kolom tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun loginWithGoogle(
        idToken: String,
        context: Context,
        navController: NavController
    ) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        autRef.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = autRef.currentUser
                    val userId = user?.uid
                    val userData = mapOf(
                        "username" to (user?.displayName ?: ""),
                        "email" to (user?.email ?: "")
                    )

                    userId?.let {
                        dbRef.child(it).setValue(userData)
                    }

                    Toast.makeText(context, "Login Google berhasil", Toast.LENGTH_SHORT).show()
                    navController.navigate("Dashboard_User")
                } else {
                    Toast.makeText(context, "Login gagal: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}