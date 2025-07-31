package com.example.on_off // PASTIKAN INI SESUAI DENGAN LOKASI FOLDER ANDA!

import android.graphics.drawable.TransitionDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity // Ini yang paling sering hilang/salah

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var button: Button
    private var isToggledOn: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        button = findViewById(R.id.button)

        // Dapatkan TransitionDrawable dari ImageView
        val transitionDrawable = imageView.drawable
        val castedDrawable = if (transitionDrawable is TransitionDrawable) {
            transitionDrawable
        } else {
            // Opsional: Log error atau berikan pesan jika drawable bukan TransitionDrawable
            // Log.e("MainActivity", "Drawable for ImageView is not a TransitionDrawable")
            null
        }

        button.setOnClickListener {
            if (castedDrawable != null) {
                if (isToggledOn) {
                    // Jika sedang ON, transisi kembali ke OFF
                    castedDrawable.reverseTransition(3000) // Transisi balik
                } else {
                    // Jika sedang OFF, transisi ke ON
                    castedDrawable.startTransition(3000) // Transisi maju
                }
                isToggledOn = !isToggledOn
            }
        }
    }
}