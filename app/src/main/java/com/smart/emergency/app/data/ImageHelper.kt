package com.smart.emergency.app.data

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageHelper {
    fun saveImagePermanently(context: Context, uri: Uri): String {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return ""
            // Create a permanent file in app's internal storage
            val fileName = "incident_${System.currentTimeMillis()}.jpg"
            val file = File(context.filesDir, fileName)
            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            inputStream.close()
            outputStream.close()
            file.absolutePath // Return the permanent path
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }
}