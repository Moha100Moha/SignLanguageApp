package com.alsabri.signlanguage

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class DetailActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var tvDetailName: TextView
    private lateinit var ivDetailImage: ImageView
    private lateinit var btnSpeak: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Инициализация Text-to-Speech
        tts = TextToSpeech(this, this)

        // Получение данных из Intent
        val gestureName = intent.getStringExtra("GESTURE_NAME") ?: ""
        val gestureImage = intent.getIntExtra("GESTURE_IMAGE", 0)
        val gestureDesc = intent.getStringExtra("GESTURE_DESC") ?: ""

        // Привязка элементов интерфейса
        tvDetailName = findViewById(R.id.tvDetailName)
        ivDetailImage = findViewById(R.id.ivDetailImage)
        btnSpeak = findViewById(R.id.btnSpeak)
        btnBack = findViewById(R.id.btnBack)

        // Заполнение данными
        tvDetailName.text = gestureName
        ivDetailImage.setImageResource(gestureImage)

        // Кнопка озвучивания // При нажатии кнопки "Озвучить"
        btnSpeak.setOnClickListener {
            speakText(gestureName)
        }

        // Кнопка назад
        btnBack.setOnClickListener {
            finish()
        }
    }

    // Инициализация языка для TTS
    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("ru") // русский язык
        }
    }

    // Функция озвучивания текста
    private fun speakText(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    // Освобождение ресурсов TTS
    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}