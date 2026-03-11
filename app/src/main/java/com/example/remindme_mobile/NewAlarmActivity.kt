package com.example.remindme_mobile

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class NewAlarmActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_alarm)

        findViewById<View>(R.id.btn_back_new_alarm).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btn_save_alarm_mock).setOnClickListener { finish() }
    }
}
