package com.chethan.channapatnanammapride

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val verifyCard = findViewById<CardView>(R.id.verifyCard)
        val howCard = findViewById<CardView>(R.id.howCard)
        val makerCard = findViewById<CardView>(R.id.makerCard)
        val catalogCard = findViewById<CardView>(R.id.catalogCard)

        verifyCard.setOnClickListener {
            startActivity(Intent(this, VerifyToyActivity::class.java))
        }

        howCard.setOnClickListener {
            startActivity(Intent(this, HowItsMadeActivity::class.java))
        }

        makerCard.setOnClickListener {
            startActivity(Intent(this, MeetMakerActivity::class.java))
        }

        catalogCard.setOnClickListener {
            startActivity(Intent(this, ToyCatalogActivity::class.java))
        }
    }
}