package com.example.cse224

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Linear_layout_ex : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_linear_layout_ex)
        val subject1=findViewById<EditText>(R.id.etsub1)
        val subject2=findViewById<EditText>(R.id.etsub2)
        val subject3=findViewById<EditText>(R.id.etsub3)
        val Button1=findViewById<Button>(R.id.btncal)
        val Result=findViewById<TextView>(R.id.txtresult)
        Button1.setOnClickListener {

            if (subject1.text.isEmpty() || subject2.text.isEmpty() || subject3.text.isEmpty()) {
                Result.text = "Please enter all subject marks"
            }
            else {
                val sub1 = subject1.text.toString().toInt()
                val sub2 = subject2.text.toString().toInt()
                val sub3 = subject3.text.toString().toInt()

                val gp1 = sub1 / 10.0
                val gp2 = sub2 / 10.0
                val gp3 = sub3 / 10.0

                val cgpa = (gp1 + gp2 + gp3) / 3

                Result.text = "CGPA: %.2f".format(cgpa)
            }
        }

    }
}