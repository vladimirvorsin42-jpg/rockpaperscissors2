package com.example.rockpaperscissors

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.util.*

class GameFragment : Fragment() {

    private lateinit var tvPlayerChoice: TextView
    private lateinit var tvComputerChoice: TextView
    private lateinit var tvResult: TextView
    private lateinit var btnRock: ImageButton
    private lateinit var btnPaper: ImageButton
    private lateinit var btnScissors: ImageButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_game, container, false)

        tvPlayerChoice = view.findViewById(R.id.tv_player_choice)
        tvComputerChoice = view.findViewById(R.id.tv_computer_choice)
        tvResult = view.findViewById(R.id.tv_result)
        btnRock = view.findViewById(R.id.btn_rock)
        btnPaper = view.findViewById(R.id.btn_paper)
        btnScissors = view.findViewById(R.id.btn_scissors)

        // Устанавливаем слушатели на кнопки
        btnRock.setOnClickListener { playGame(Move.ROCK) }
        btnPaper.setOnClickListener { playGame(Move.PAPER) }
        btnScissors.setOnClickListener { playGame(Move.SCISSORS) }

        return view
    }

    private fun playGame(playerMove: Move) {
        // Отображаем выбор игрока
        tvPlayerChoice.text = "Вы выбрали: ${playerMove.displayName}"

        // Генерируем случайный ход компьютера
        val computerMove = Move.values()[Random().nextInt(Move.values().size)]
        tvComputerChoice.text = "Компьютер выбрал: ${computerMove.displayName}"

        // Определяем результат
        val result = when {
            playerMove == computerMove -> "Ничья!"
            playerMove beats computerMove -> "Вы выиграли!"
            else -> "Вы проиграли!"
        }
        tvResult.text = result
    }

    // Вспомогательная функция для определения победы
    private infix fun Move.beats(other: Move): Boolean {
        return (this == Move.ROCK && other == Move.SCISSORS) ||
                (this == Move.SCISSORS && other == Move.PAPER) ||
                (this == Move.PAPER && other == Move.ROCK)
    }

    // Перечисление возможных ходов
    enum class Move(val displayName: String) {
        ROCK("Камень"),
        PAPER("Бумага"),
        SCISSORS("Ножницы")
    }
}