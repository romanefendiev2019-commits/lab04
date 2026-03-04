import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isIndicatorVisible = true
    private var isCenterButtonActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val redButton: Button = findViewById(R.id.redButton)
        val blueButton: Button = findViewById(R.id.blueButton)
        val yellowButton: Button = findViewById(R.id.yellowButton)
        val greenButton: Button = findViewById(R.id.greenButton)

        val orangeButton: Button = findViewById(R.id.orangeButton)
        val purpleButton: Button = findViewById(R.id.purpleButton)

        val statusIndicator: View = findViewById(R.id.statusIndicator)
        val statusText: TextView = findViewById(R.id.statusText)
        val messageText: TextView = findViewById(R.id.messageText)

        redButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_red_dark))
            messageText.text = "Активирован красный режим"
            messageText.setTextColor(getColor(android.R.color.holo_red_dark))
            Toast.makeText(this, "Красный активирован", Toast.LENGTH_SHORT).show()
        }

        blueButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_blue_dark))
            messageText.text = "Активирован синий режим"
            messageText.setTextColor(getColor(android.R.color.holo_blue_dark))
            Toast.makeText(this, "Синий активирован", Toast.LENGTH_SHORT).show()
        }

        yellowButton.setOnClickListener {
            if (isCenterButtonActive) {
                yellowButton.text = "Неактивно"
                yellowButton.backgroundTintList = getColorStateList(android.R.color.darker_gray)
                messageText.text = "Центральная кнопка деактивирована"
            } else {
                yellowButton.text = "Центр"
                yellowButton.backgroundTintList = getColorStateList(android.R.color.holo_orange_dark)
                messageText.text = "Центральная кнопка активирована"
            }
            isCenterButtonActive = !isCenterButtonActive
        }

        greenButton.setOnClickListener {
            if (isIndicatorVisible) {
                statusIndicator.visibility = View.INVISIBLE
                statusText.text = "Статус: Скрыт"
                messageText.text = "Индикатор скрыт"
            } else {
                statusIndicator.visibility = View.VISIBLE
                statusText.text = "Статус: Вкл"
                messageText.text = "Индикатор показан"
            }
            isIndicatorVisible = !isIndicatorVisible
        }

        // Новые кнопки
        orangeButton.setOnClickListener {
            messageText.text = "Нажата оранжевая кнопка"
            Toast.makeText(this, "Оранж", Toast.LENGTH_SHORT).show()
        }

        purpleButton.setOnClickListener {
            messageText.text = "Нажата фиолетовая кнопка"
            Toast.makeText(this, "Фиол", Toast.LENGTH_SHORT).show()
        }
    }
}