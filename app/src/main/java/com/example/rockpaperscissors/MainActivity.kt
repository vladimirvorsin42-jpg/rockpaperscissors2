package com.example.rockpaperscissors

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNavigationView = findViewById(R.id.bottom_navigation)

        // Устанавливаем начальный фрагмент
        if (savedInstanceState == null) {
            loadFragment(GameFragment())
        }

        // Обработка выбора пунктов меню
        bottomNavigationView.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            when (item.itemId) {
                R.id.navigation_game -> selectedFragment = GameFragment()
                R.id.navigation_rules -> selectedFragment = RulesFragment()
                R.id.navigation_about -> selectedFragment = AboutFragment()
            }
            if (selectedFragment != null) {
                loadFragment(selectedFragment)
                true
            } else false
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}