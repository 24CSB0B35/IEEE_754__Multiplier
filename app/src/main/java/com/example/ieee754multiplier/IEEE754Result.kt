package com.example.ieee754multiplier

data class IEEE754Result(
    val sign: Int,
    val exponent: Int,
    val mantissa: Int,
    val binary: String,
    val hex: String
)