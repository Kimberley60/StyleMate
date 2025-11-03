package com.kimberley.stylemate.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.kimberley.stylemate.model.User
import com.kimberley.stylemate.navigation.ROUT_HOME
import com.kimberley.stylemate.navigation.ROUT_LOGIN
import com.kimberley.stylemate.navigation.ROUT_REGISTER
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase



class AuthViewModel(
    private val navController: NavController,
    private val context: Context
) {
    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(username: String, email: String, password: String, confirmPassword: String) {
        when {
            username.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank() -> {
                Toast.makeText(context, "Email, password, and username cannot be blank", Toast.LENGTH_LONG).show()
            }
            password != confirmPassword -> {
                Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            }
            else -> {
                mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userData = User(
                            username = username,
                            email = email,
                            password = password,
                            userId = mAuth.currentUser?.uid ?: ""
                        )

                        val userRef = FirebaseDatabase.getInstance()
                            .getReference("Users")
                            .child(mAuth.currentUser?.uid ?: "")

                        userRef.setValue(userData).addOnCompleteListener { dbTask ->
                            if (dbTask.isSuccessful) {
                                Toast.makeText(context, "Registered Successfully", Toast.LENGTH_LONG).show()
                                navController.navigate(ROUT_LOGIN)
                            } else {
                                Toast.makeText(context, dbTask.exception?.message ?: "Registration failed", Toast.LENGTH_LONG).show()
                                navController.navigate(ROUT_REGISTER)
                            }
                        }
                    } else {
                        Toast.makeText(context, task.exception?.message ?: "Signup failed", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    fun login(email: String, password: String) {
        when {
            email.isBlank() || password.isBlank() -> {
                Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
            }
            else -> {
                mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()
                        navController.navigate(ROUT_HOME)
                    } else {
                        Toast.makeText(context, task.exception?.message ?: "Login failed", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    fun logout() {
        mAuth.signOut()
        Toast.makeText(context, "Logged out successfully", Toast.LENGTH_SHORT).show()
        navController.navigate(ROUT_LOGIN)
    }

    fun isLoggedIn(): Boolean = mAuth.currentUser != null
}
