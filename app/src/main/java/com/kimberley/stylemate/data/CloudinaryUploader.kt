package com.kimberley.stylemate.utils

import android.content.Context
import android.net.Uri
import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Properties

object CloudinaryUploader {

    // Load from local.properties
    private val props = Properties().apply {
        val stream = File("local.properties").inputStream()
        load(stream)
    }

    private val config = mapOf(
        "cloud_name" to props.getProperty("CLOUD_NAME"),
        "api_key" to props.getProperty("API_KEY"),
        "api_secret" to props.getProperty("API_SECRET")
    )

    private val cloudinary = Cloudinary(config)

    /**
     * Uploads an image to Cloudinary and returns its secure URL.
     */
    suspend fun uploadImage(context: Context, uri: Uri): String = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val tempFile = File.createTempFile("upload_", ".jpg", context.cacheDir)
            tempFile.outputStream().use { inputStream?.copyTo(it) }

            val result = cloudinary.uploader().upload(tempFile, ObjectUtils.emptyMap())
            inputStream?.close()
            tempFile.delete()

            result["secure_url"] as? String ?: throw Exception("Upload failed: URL missing")
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
