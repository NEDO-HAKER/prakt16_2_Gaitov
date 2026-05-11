package com.example.prakt16_2_gaitov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import java.lang.NumberFormatException

class TextEnter : AppCompatActivity() {

    lateinit var side1: EditText
    lateinit var side2: EditText
    lateinit var side3: EditText
    lateinit var spin: Spinner
    lateinit var pref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text_enter)

        side1 = findViewById(R.id.side1)
        side2 = findViewById(R.id.side2)
        side3 = findViewById(R.id.side3)
        spin = findViewById(R.id.spinner1)

        ArrayAdapter.createFromResource(
            this,
            R.array.spinner_items,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
            )
            spin.adapter = adapter
        }

        pref = getSharedPreferences("Settings", Context.MODE_PRIVATE)
        val lastPos = pref.getInt("last_figure", 0)
        spin.setSelection(lastPos)

        spin.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                pref.edit().putInt("last_figure", position).apply()

                when (position) {
                    0 -> {
                        side1.visibility = View.VISIBLE
                        side2.visibility = View.GONE
                        side3.visibility = View.GONE
                    }
                    1 -> {
                        side1.visibility = View.VISIBLE
                        side2.visibility = View.VISIBLE
                        side3.visibility = View.GONE
                    }
                    2 -> {
                        side1.visibility = View.VISIBLE
                        side2.visibility = View.VISIBLE
                        side3.visibility = View.VISIBLE
                    }
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    fun handler(view: View) {
        val pos = spin.selectedItemPosition
        var p = 0.0
        var s1 = 0.0
        var s2 = 0.0
        var s3 = 0.0

        try {

            when (pos) {
                0 -> {
                    s1 = side1.text.toString().toDouble()
                }
                1 -> {
                    s1 = side1.text.toString().toDouble()
                    s2 = side2.text.toString().toDouble()
                }
                2 -> {
                    s1 = side1.text.toString().toDouble()
                    s2 = side2.text.toString().toDouble()
                    s3 = side3.text.toString().toDouble()
                }
            }

            if (pos == 0) {
                if (s1.toString().isNotEmpty()) {
                    if (s1 > 0) {
                        pref = getPreferences(MODE_PRIVATE)
                        var ed = pref.edit()
                        ed.putString("side1", side1.getText().toString())
                        ed.apply()

                        p = 2 * Math.PI * s1

                        val alert = AlertDialog.Builder(this)
                            .setTitle("Успешно")
                            .setMessage("Перейти на следующий экран?")
                            .setPositiveButton("YES") { _, _ ->
                                val intent1 = Intent(this, PerimetrScreen::class.java)
                                intent1.putExtra("p", String.format("%.2f", p))
                                intent1.putExtra("figure", spin.selectedItem.toString())
                                startActivity(intent1)
                            }
                            .create()
                            .show()
                    } else {
                        val alert = AlertDialog.Builder(this)
                            .setTitle("Ошибка")
                            .setMessage("Такой фигуры не бывает")
                            .setPositiveButton("OK", null)
                            .create()
                            .show()
                    }
                } else {
                    val alert = AlertDialog.Builder(this)
                        .setTitle("Ошибка")
                        .setMessage("У вас есть незаполненные поля")
                        .setPositiveButton("OK", null)
                        .create()
                        .show()
                }
            } else if (pos == 1) {
                if (s1.toString().isNotEmpty() && s2.toString().isNotEmpty()) {
                    if (s1 > 0 && s2 > 0) {
                    pref = getPreferences(MODE_PRIVATE)
                    var ed = pref.edit()
                    ed.putString("side1", side1.getText().toString())
                    ed.putString("side2", side2.getText().toString())
                    ed.apply()

                    p = 2 * (s1 + s2)

                    val alert = AlertDialog.Builder(this)
                        .setTitle("Успешно")
                        .setMessage("Перейти на следующий экран?")
                        .setPositiveButton("YES") { _, _ ->
                            val intent1 = Intent(this, PerimetrScreen::class.java)
                            intent1.putExtra("p", String.format("%.2f", p))
                            intent1.putExtra("figure", spin.selectedItem.toString())
                            startActivity(intent1)
                        }
                        .create()
                        .show()
                    } else {
                        val alert = AlertDialog.Builder(this)
                            .setTitle("Ошибка")
                            .setMessage("Такой фигуры не бывает")
                            .setPositiveButton("OK", null)
                            .create()
                            .show()
                    }
                } else {
                    val alert = AlertDialog.Builder(this)
                        .setTitle("Ошибка")
                        .setMessage("У вас есть незаполненные поля")
                        .setPositiveButton("OK", null)
                        .create()
                        .show()
                }
            } else if (pos == 2) {
                if (s1.toString().isNotEmpty() && s2.toString().isNotEmpty() && s3.toString().isNotEmpty()) {
                    if (s1 > 0 && s2 > 0 && s3 > 0) {
                        if ((s1+s2 > s3) && (s1+s3 > s2) && (s2+s3 > s1)) {
                            pref = getPreferences(MODE_PRIVATE)
                            var ed = pref.edit()
                            ed.putString("side1", side1.getText().toString())
                            ed.putString("side2", side2.getText().toString())
                            ed.putString("side3", side3.getText().toString())
                            ed.apply()

                            p = s1 + s2 + s3

                            val alert = AlertDialog.Builder(this)
                                .setTitle("Успешно")
                                .setMessage("Перейти на следующий экран?")
                                .setPositiveButton("YES") { _, _ ->
                                    val intent1 = Intent(this, PerimetrScreen::class.java)
                                    intent1.putExtra("p", String.format("%.2f", p))
                                    intent1.putExtra("figure", spin.selectedItem.toString())
                                    startActivity(intent1)
                                }
                                .create()
                                .show()
                        } else {
                            val alert = AlertDialog.Builder(this)
                                .setTitle("Ошибка")
                                .setMessage("Такой фигуры не бывает")
                                .setPositiveButton("OK", null)
                                .create()
                                .show()
                        }
                    } else {
                        val alert = AlertDialog.Builder(this)
                            .setTitle("Ошибка")
                            .setMessage("Такой фигуры не бывает")
                            .setPositiveButton("OK", null)
                            .create()
                            .show()
                    }
                } else {
                    val alert = AlertDialog.Builder(this)
                        .setTitle("Ошибка")
                        .setMessage("У вас есть незаполненные поля")
                        .setPositiveButton("OK", null)
                        .create()
                        .show()
                }
            } else {
                val alert = AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Некорректный выбор spinner")
                    .setPositiveButton("OK", null)
                    .create()
                    .show()
            }
        }
        catch (e: NumberFormatException) {
            val alert = AlertDialog.Builder(this)
                .setTitle("Ошибка")
                .setMessage("Поля заполнены некорректно")
                .setPositiveButton("OK", null)
                .create()
                .show()
        }
    }
}