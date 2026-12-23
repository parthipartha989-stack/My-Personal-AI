
package com.example.helloworld

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 30, 24, 20)
        layout.setBackgroundColor(0xFF101827.toInt())

        val title = TextView(this)
        title.text = "My Personal AI"
        title.textSize = 26f
        title.setTextColor(0xFFFFFFFF.toInt())
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Your Tamil + English AI Assistant"
        subtitle.setTextColor(0xFF9CA3AF.toInt())
        layout.addView(subtitle)

        val chat = TextView(this)
        chat.text = "\nவணக்கம்! I'm your Personal AI.\nHow can I help you today?"
        chat.textSize = 18f
        chat.setTextColor(0xFFFFFFFF.toInt())
        layout.addView(chat)

        val input = EditText(this)
        input.hint = "Type your message..."
        input.setTextColor(0xFFFFFFFF.toInt())
        input.setHintTextColor(0xFF9CA3AF.toInt())
        layout.addView(input)

        val send = Button(this)
        send.text = "Send"
        layout.addView(send)

        send.setOnClickListener {
            val message = input.text.toString()
            if (message.isNotBlank()) {
                chat.append("\n\nYou: $message")
                chat.append("\nAI: Message received! AI connection will be added next.")
                input.text.clear()
            }
        }

        setContentView(layout)
    }
}
