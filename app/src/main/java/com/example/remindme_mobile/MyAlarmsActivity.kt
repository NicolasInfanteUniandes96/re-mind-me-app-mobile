package com.example.remindme_mobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.view.View

class MyAlarmsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_alarms)

        findViewById<MaterialButton>(R.id.btn_go_new_alarm).setOnClickListener {
            startActivity(Intent(this, NewAlarmActivity::class.java))
        }

        findViewById<View>(R.id.card_alarm_wakeup).setOnClickListener {
            startActivity(Intent(this, ActiveAlarmActivity::class.java))
        }
    }
}
