package com.ref.rrs.feature.utils


sealed class Resource<out T> {
<<<<<<< HEAD
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String, val exception: Throwable? = null) : Resource<Nothing>()
    object Loading : Resource<Nothing>()
=======
    object Loading : Resource<Nothing>()
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val exception: String) : Resource<Nothing>()
>>>>>>> feature/profile
}