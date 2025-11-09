package ro.pub.cs.systems.eim.practicaltest01

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class PracticalTest01SecondaryActivity : AppCompatActivity(){
    private lateinit var nr_of_touch : EditText
    private lateinit var ok_button : Button
    private lateinit var cancel_button: Button

    private val listener = View.OnClickListener{ v->

        when(v.id) {
            R.id.ok_button -> send_ok()
            R.id.cancel_button -> send_cancel()
        }
    }

    private fun send_ok () {
        setResult(Activity.RESULT_OK)
        finish()
    }
    private fun send_cancel() {
        setResult(Activity.RESULT_CANCELED)
        finish()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_secondary)

        nr_of_touch = findViewById(R.id.nr_of_touch)
        ok_button = findViewById(R.id.ok_button)
        cancel_button = findViewById(R.id.cancel_button)

        ok_button.setOnClickListener(listener)
        cancel_button.setOnClickListener(listener)

        val int = intent
        val nr_touch = int.getIntExtra("ro.pub.cs.systems.eim.practicaltest01.NR_PRESS_BUTTON_KEY",0)
        nr_of_touch.setText(nr_touch.toString())


    }
}
