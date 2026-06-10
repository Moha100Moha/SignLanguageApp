package com.alsabri.signlanguage

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GestureAdapter

    // Список 10 жестов русского жестового языка
    private val gestureList = listOf(
        Gesture("Привет", R.drawable.gesture_privet, "Помашите рукой в знак приветствия"),
        Gesture("Спасибо", R.drawable.gesture_spasibo, "Прикоснитесь пальцами ко рту и опустите руку вниз"),
        Gesture("Пожалуйста", R.drawable.gesture_pozhaluista, "Скрестите руки на груди и кивните"),
        Gesture("Да", R.drawable.gesture_da, "Кивните головой вниз"),
        Gesture("Нет", R.drawable.gesture_net, "Покачайте головой из стороны в сторону"),
        Gesture("Помогите", R.drawable.gesture_pomogite, "Поднимите обе руки вверх"),
        Gesture("Я тебя люблю", R.drawable.gesture_lublu, "Скрестите руки на груди"),
        Gesture("Имя", R.drawable.gesture_imya, "Укажите на себя указательным пальцем"),
        Gesture("Где", R.drawable.gesture_gde, "Поднимите плечи и разведите руки в стороны"),
        Gesture("Хорошо", R.drawable.gesture_horosho, "Поднимите большой палец вверх")
    )
    // При запуске приложения
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        // Показываем список
        recyclerView.layoutManager = LinearLayoutManager(this)
        // При нажатии → переходим на DetailActivity
        adapter = GestureAdapter(gestureList) { gesture ->
            // Переход на экран детального просмотра
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("GESTURE_NAME", gesture.name)
            intent.putExtra("GESTURE_IMAGE", gesture.imageResId)
            intent.putExtra("GESTURE_DESC", gesture.description)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}