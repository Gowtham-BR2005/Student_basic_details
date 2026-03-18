package com.example.movie_app
import  com.example.movie_app.StudentMarksFragment
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.movie_app.R
import com.example.movie_app.StudentDetailsFragment


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btnDetails = findViewById<Button>(R.id.btnDetails)
        val btnMarks = findViewById<Button>(R.id.btnMarks)

        // Load default fragment
        loadFragment(StudentDetailsFragment())

        btnDetails.setOnClickListener {
            loadFragment(StudentDetailsFragment())
        }

        btnMarks.setOnClickListener {
            loadFragment(StudentMarksFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
        }

