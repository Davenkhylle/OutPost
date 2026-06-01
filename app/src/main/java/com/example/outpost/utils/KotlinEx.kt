package com.example.outpost.utils

import android.app.Activity
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

fun Activity.getEditTextValue(id: Int): String =
        (findViewById<EditText>(id)).text.toString()

fun Activity.setEditTextValue(id: Int, data: String) =
        (findViewById<EditText>(id)).setText(data)

fun Activity.disableEditText(id: Int) {
        (findViewById<EditText>(id)).isEnabled = false
}

fun Activity.enableEditText(id: Int) {
        (findViewById<EditText>(id)).isEnabled = true
}

fun Activity.getTextViewValue(id: Int): String =
        (findViewById<TextView>(id)).text.toString()

fun Activity.setTextViewValue(id: Int, data: String) =
        (findViewById<TextView>(id)).setText(data)

fun Activity.showToast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()