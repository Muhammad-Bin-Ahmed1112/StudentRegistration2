package com.example.studentreg

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.studentreg.databinding.ActivityRegistrationBinding
import com.google.android.material.textfield.TextInputLayout

class RegistrationActivity : AppCompatActivity() {
    private lateinit var b: ActivityRegistrationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.toolbar.setNavigationOnClickListener { finish() }
        listOf(b.nameLayout, b.emailLayout, b.rollLayout).forEach { field ->
            field.editText?.doAfterTextChanged { field.error = null }
        }
        b.roll.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_DONE) { submit(); true } else false
        }
        b.submit.setOnClickListener { submit() }
    }

    private fun TextInputLayout.value() = editText?.text?.toString()?.trim().orEmpty()

    private fun submit() {
        val name = b.nameLayout.value()
        val email = b.emailLayout.value()
        val roll = b.rollLayout.value()

        b.nameLayout.error = if (name.isEmpty()) "Enter your full name" else null
        b.emailLayout.error = when {
            email.isEmpty() -> "Enter your email address"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email, like name@example.com"
            else -> null
        }
        b.rollLayout.error = if (roll.isEmpty()) "Enter your roll number" else null

        val invalid = listOf(b.nameLayout, b.emailLayout, b.rollLayout).firstOrNull { it.error != null }
        if (invalid != null) {
            invalid.editText?.requestFocus()
            return
        }
        startActivity(Intent(this, SuccessActivity::class.java)
            .putExtra("name", name).putExtra("email", email).putExtra("roll", roll))
        finish() // system Back from success goes to Welcome, not the old form
    }
}
