package com.smart.emergency.app.data

import android.content.Context
import androidx.core.content.edit

object UserRepository {

    private const val PREFS_NAME = "user_prefs"

    fun registerUser(
        context: Context,
        fullName: String,
        studentNumber: String,
        email: String,
        password: String
    ) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putString("user_${studentNumber}_fullName", fullName)
            putString("user_${studentNumber}_email", email)
            putString("user_${studentNumber}_password", password)
            putBoolean("user_${studentNumber}_exists", true)
        }
    }

    fun loginUser(context: Context, studentNumber: String, password: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val exists = prefs.getBoolean("user_${studentNumber}_exists", false)
        val savedPassword = prefs.getString("user_${studentNumber}_password", "")
        return exists && savedPassword == password
    }

    fun isStudentNumberTaken(context: Context, studentNumber: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean("user_${studentNumber}_exists", false)
    }

    fun hasVoted(context: Context, studentNumber: String, incidentId: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean("vote_${studentNumber}_${incidentId}", false)
    }

    fun recordVote(context: Context, studentNumber: String, incidentId: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putBoolean("vote_${studentNumber}_${incidentId}", true)
        }
    }

    fun saveLoggedInUser(context: Context, studentNumber: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putString("logged_in_user", studentNumber)
        }
    }

    fun getLoggedInUser(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString("logged_in_user", "") ?: ""
    }

    fun clearLoggedInUser(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            remove("logged_in_user")
        }
    }
}
