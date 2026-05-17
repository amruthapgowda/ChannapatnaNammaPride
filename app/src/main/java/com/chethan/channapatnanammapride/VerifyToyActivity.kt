package com.chethan.channapatnanammapride

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class VerifyToyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_toy)

        val toyIdInput = findViewById<EditText>(R.id.toyIdInput)
        val verifyButton = findViewById<Button>(R.id.verifyButton)

        val resultCard = findViewById<CardView>(R.id.resultCard)

        val toyName = findViewById<TextView>(R.id.toyName)
        val artisanName = findViewById<TextView>(R.id.artisanName)
        val toyStory = findViewById<TextView>(R.id.toyStory)

        verifyButton.setOnClickListener {

            val enteredId = toyIdInput.text.toString()

            if (enteredId == "123456") {

                resultCard.visibility = View.VISIBLE

                toyName.text = "Traditional Lacquer Horse"

                artisanName.text = "Artisan: Ramesh Gowda"

                toyStory.text =
                    "Handcrafted using Hale wood and natural dyes in Channapatna."

            } else {

                Toast.makeText(
                    this,
                    "Invalid Toy ID",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}