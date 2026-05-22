package com.example.vmp_practice3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.random.Random
import android.os.Build
import androidx.annotation.RequiresApi
@RequiresApi(Build.VERSION_CODES.O)

class MainActivity : ComponentActivity() {

    private val rpsChoices = arrayOf("Камінь", "Ножиці", "Папір")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etDateInput = findViewById<EditText>(R.id.etDateInput)
        val btnAge = findViewById<Button>(R.id.btnAge)
        val btnSeconds = findViewById<Button>(R.id.btnSeconds)
        val tvDateResult = findViewById<TextView>(R.id.tvDateResult)
        val btnRock = findViewById<Button>(R.id.btnRock)
        val btnScissors = findViewById<Button>(R.id.btnScissors)
        val btnPaper = findViewById<Button>(R.id.btnPaper)
        val tvGameResult = findViewById<TextView>(R.id.tvGameResult)
        val etPrimeIndex = findViewById<EditText>(R.id.etPrimeIndex)
        val btnFindPrime = findViewById<Button>(R.id.btnFindPrime)
        val tvPrimeResult = findViewById<TextView>(R.id.tvPrimeResult)

        btnAge.setOnClickListener {
            try {
                val date = LocalDate.parse(etDateInput.text.toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                val age = Period.between(date, LocalDate.now()).years
                tvDateResult.text = "Вам $age років"
            } catch (e: Exception) {
                tvDateResult.text = "Помилка формату. Введіть дату у форматі ДД/ММ/РРРР."
            }
        }

        btnSeconds.setOnClickListener {
            try {
                val date = LocalDate.parse(etDateInput.text.toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                val startDateTime = LocalDateTime.of(-365, 5, 2, 11, 30)
                val endDateTime = LocalDateTime.of(date, LocalTime.of(12, 0))
                val seconds = ChronoUnit.SECONDS.between(startDateTime, endDateTime)
                tvDateResult.text = "З 11:30 2.05.366 до н.е. пройшло:\n$seconds секунд"
            } catch (e: Exception) {
                tvDateResult.text = "Помилка формату. Введіть дату у форматі ДД/ММ/РРРР."
            }
        }

        btnRock.setOnClickListener { playRPS("Камінь", tvGameResult) }
        btnScissors.setOnClickListener { playRPS("Ножиці", tvGameResult) }
        btnPaper.setOnClickListener { playRPS("Папір", tvGameResult) }

        btnFindPrime.setOnClickListener {
            val input = etPrimeIndex.text.toString().toIntOrNull()
            if (input != null && input > 0) {
                val prime = getNthPrime(input)
                tvPrimeResult.text = "Просте число №$input — це $prime"
            } else {
                tvPrimeResult.text = "Введіть коректне число більше 0"
            }
        }
    }

    private fun playRPS(userChoice: String, resultView: TextView) {
        val pcChoice = rpsChoices[Random.nextInt(rpsChoices.size)]
        val resultText = when {
            userChoice == pcChoice -> "Нічия!"
            userChoice == "Камінь" && pcChoice == "Ножиці" -> "Ви перемогли!"
            userChoice == "Ножиці" && pcChoice == "Папір" -> "Ви перемогли!"
            userChoice == "Папір" && pcChoice == "Камінь" -> "Ви перемогли!"
            else -> "Комп'ютер переміг!"
        }
        resultView.text = "Ви: $userChoice | ПК: $pcChoice\nРезультат: $resultText"
    }

    private fun getNthPrime(n: Int): Int {
        var count = 0
        var num = 1
        while (count < n) {
            num++
            if (isPrime(num)) count++
        }
        return num
    }

    private fun isPrime(num: Int): Boolean {
        if (num <= 1) return false
        for (i in 2..Math.sqrt(num.toDouble()).toInt()) {
            if (num % i == 0) return false
        }
        return true
    }
}