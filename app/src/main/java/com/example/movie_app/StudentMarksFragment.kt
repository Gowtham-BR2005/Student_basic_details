package com.example.movie_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import com.example.movie_app.R

class StudentMarksFragment : Fragment(R.layout.fragment_student_marks) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etMarks = view.findViewById<EditText>(R.id.etMarks)
        val tvTotal = view.findViewById<TextView>(R.id.tvTotal)
        val tvGrade = view.findViewById<TextView>(R.id.tvGrade)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {
            val marks = etMarks.text.toString().toIntOrNull() ?: 0

            val total = marks
            val grade = when {
                marks >= 90 -> "A"
                marks >= 75 -> "B"
                marks >= 50 -> "C"
                else -> "Fail"
            }

            val status = if (marks >= 50) "Pass" else "Fail"

            tvTotal.text = "Total: $total"
            tvGrade.text = "Grade: $grade"
            tvStatus.text = "Status: $status"
        }
    }
}