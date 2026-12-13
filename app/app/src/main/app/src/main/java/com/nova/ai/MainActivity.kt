
package com.nova.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 12, 20)
    private val purple = Color.rgb(145, 95, 255)
    private lateinit var messages: LinearLayout
    private lateinit var input: EditText
    private lateinit var scroll: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(18, 20, 18, 12)
        }

        val header = TextView(this).apply {
            text = "NOVA AI  ✦\nYour Offline Coding Assistant"
            textSize = 22f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(8, 15, 8, 25)
        }

        root.addView(header)

        val status = TextView(this).apply {
            text = "● LOCAL AI ENGINE NOT CONNECTED"
            textSize = 11f
            setTextColor(Color.YELLOW)
            gravity = Gravity.CENTER
            setPadding(8, 8, 8, 15)
        }

        root.addView(status)

        scroll = ScrollView(this)

        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 10, 4, 10)
        }

        scroll.addView(messages)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        addMessage(
            "NOVA",
            "Hello! I'm NOVA, your coding assistant. " +
            "My local AI engine will be connected in the next steps."
        )

        val bottom = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        input = EditText(this).apply {
            hint = "Ask NOVA to write code..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 14f
            setPadding(14, 12, 14, 12)
            setBackgroundColor(Color.rgb(35, 32, 48))
        }

        bottom.addView(
            input,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val send = Button(this).apply {
            text = "SEND"
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
            setOnClickListener {
                val question = input.text.toString().trim()

                if (question.isNotEmpty()) {
                    addMessage("YOU", question)
                    input.text.clear()

                    addMessage(
                        "NOVA",
                        "Your message is ready. The offline AI engine " +
                        "will be connected in the next development step."
                    )
                }
            }
        }

        bottom.addView(send)

        root.addView(bottom)

        setContentView(root)
    }

    private fun addMessage(sender: String, message: String) {
        val view = TextView(this).apply {
            text = "$sender\n$message"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(15, 14, 15, 14)
            setBackgroundColor(
                if (sender == "YOU")
                    Color.rgb(48, 39, 72)
                else
                    Color.rgb(30, 30, 43)
            )
        }

        val params = LinearLayout.LayoutParams(
            -1, -2
        )

        params.setMargins(0, 6, 0, 6)
        messages.addView(view, params)

        scroll.post {
            scroll.fullScroll(View.FOCUS_DOWN)
        }
    }
}
