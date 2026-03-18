package com.example.movie_app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Button
import android.widget.Toast

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [StudentDetailsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class StudentDetailsFragment : Fragment(R.layout.fragment_student_details) {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }

        var etName = view?.findViewById<EditText>(R.id.etName)
        var etAge = view?.findViewById<EditText>(R.id.etAge)
        var etAddress = view?.findViewById<EditText>(R.id.etAddress)
        val name= etName?.text.toString()
        val age = etAge?.text.toString()
        val address = etAddress?.text.toString()
        var submit = view?.findViewById<Button>(R.id.btnSubmit)
        submit?.setOnClickListener {

            Toast.makeText(requireActivity() as MainActivity, "Name: $name, Age: $age, Address: $address", Toast.LENGTH_SHORT).show()

    }}

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_student_details, container, false)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment StudentDetailsFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            StudentDetailsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}