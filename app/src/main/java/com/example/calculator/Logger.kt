package com.example.calculator

import android.util.Log

interface ILogger {
    fun log(message: String)
}


class AndroidLogger : ILogger {
    override fun log(message: String) {
        Log.d("CalculatorLog", message)
    }
}