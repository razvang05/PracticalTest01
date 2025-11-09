package ro.pub.cs.systems.eim.practicaltest01

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PracticalTest01MainActivity : AppCompatActivity() {

    private lateinit var buton_navigate_to_second : Button
    private lateinit var buton_press_me : Button
    private lateinit var buton_press_me_too : Button
    private lateinit var left_edit_text : EditText
    private lateinit var right_edit_text : EditText

    companion object {
        private const val LEFT="key_left"
        private const val RIGHT ="key_right"
    }

    private val TAG = "test1"
    private val  REQUEST_SECOND = 2020

    private val listenerbutton = View.OnClickListener{v ->
        when(v.id) {
            R.id.navigate_to_second -> navigate_to_secondary()
            R.id.press_me -> increment_left()
            R.id.press_me_too -> increment_right()
        }
    }

    private fun navigate_to_secondary () {
        val left_count = (left_edit_text.text.toString()).toInt()
        val right_count =(right_edit_text.text.toString()).toInt()
        val intent = Intent("ro.pub.cs.systems.eim.practicaltest01.intent.action.PracticalTest01SecondaryActivity")
        intent.putExtra("ro.pub.cs.systems.eim.practicaltest01.NR_PRESS_BUTTON_KEY",left_count+right_count)
        startActivityForResult(intent,REQUEST_SECOND)


    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(requestCode == REQUEST_SECOND) {
            Toast.makeText(this,"Second activity returned with "+resultCode, Toast.LENGTH_LONG).show()
        }
    }

    private fun increment_left() {

        var left_contor = (left_edit_text.text.toString()).toInt()
        left_contor++
        left_edit_text.setText(left_contor.toString())

    }

    private fun increment_right() {
        var right_contor = (right_edit_text.text.toString()).toInt()
        right_contor++
        right_edit_text.setText(right_contor.toString())
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG,"onSaveInstance() called")
        outState.putString(LEFT,left_edit_text.text.toString())
        outState.putString(RIGHT,right_edit_text.text.toString())

    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        Log.d(TAG,"onrestore() called")
        if(savedInstanceState.containsKey(LEFT)) {
            val left_value = savedInstanceState.getString(LEFT)
            if(left_value !=null) {
                left_edit_text.setText(left_value)
            }
        } else {
            left_edit_text.setText("0")
        }
        if(savedInstanceState.containsKey(RIGHT)) {
            val right_value = savedInstanceState.getString(RIGHT)
            if(right_value!=null) {
                right_edit_text.setText(right_value)
            }
        } else {
            right_edit_text.setText("0")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_main)
        Log.d(TAG,"oncreate() called")

        buton_navigate_to_second = findViewById(R.id.navigate_to_second)
        buton_press_me = findViewById(R.id.press_me)
        buton_press_me_too = findViewById(R.id.press_me_too)
        left_edit_text = findViewById(R.id.left_edittext)
        right_edit_text = findViewById(R.id.right_edittext)

        buton_navigate_to_second.setOnClickListener(listenerbutton)
        buton_press_me.setOnClickListener(listenerbutton)
        buton_press_me_too.setOnClickListener(listenerbutton)


    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() called")
    }

}