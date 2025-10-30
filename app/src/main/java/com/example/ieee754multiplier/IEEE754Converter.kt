package com.example.ieee754multiplier

object IEEE754Converter {
    fun floatToIEEE754(value: Float): IEEE754Result {
        val bits = value.toRawBits()

        // Extract components
        val sign = (bits ushr 31) and 0x1
        val exponent = (bits ushr 23) and 0xFF
        val mantissa = bits and 0x7FFFFF

        // Convert to binary string
        val binary = String.format("%32s", Integer.toBinaryString(bits)).replace(' ', '0')

        // Convert to hex string
        val hex = String.format("%08X", bits)

        return IEEE754Result(sign, exponent, mantissa, binary, hex)
    }

    fun multiplyIEEE754(num1: Float, num2: Float): Float {
        return num1 * num2
    }
}