package project3.poshak.project3

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import project3.poshak.project3.components.CustomInputView
import project3.poshak.project3.components.StyledButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Connect input fields

        val nameInput = findViewById<CustomInputView>(
            R.id.nameInput
        )

        val emailInput = findViewById<CustomInputView>(
            R.id.emailInput
        )

        val numberInput = findViewById<CustomInputView>(
            R.id.numberInput
        )


        // Connect Validate Button

        val validateButton = findViewById<StyledButton>(
            R.id.validateButton
        )

        validateButton.setOnClickListener {

            val nameValid = nameInput.validateNotEmpty()

            val emailValid = emailInput.validateNotEmpty()

            val numberValid = numberInput.validateNotEmpty()

            if (nameValid && emailValid && numberValid) {

                val email = emailInput.getText()

                // Check email format

                if (!android.util.Patterns.EMAIL_ADDRESS
                        .matcher(email).matches()) {

                    emailInput.setErrorText(
                        "Enter a valid email address"
                    )

                    return@setOnClickListener
                }

                // Success message

                Toast.makeText(
                    this,
                    "All details are valid!",
                    Toast.LENGTH_LONG
                ).show()

            } else {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }


        // Connect Clear Button

        val clearButton = findViewById<StyledButton>(
            R.id.clearButton
        )

        clearButton.setOnClickListener {

            nameInput.clearInput()

            emailInput.clearInput()

            numberInput.clearInput()

            Toast.makeText(
                this,
                "All fields cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
