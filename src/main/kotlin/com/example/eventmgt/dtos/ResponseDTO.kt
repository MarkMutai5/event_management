package com.example.eventmgt.dtos

data class ResponseDTO<T>(
    val message: String,
    val success: Boolean,
    val data: T? = null //allows me to manipulate the response, whether to be an array or an object
)
