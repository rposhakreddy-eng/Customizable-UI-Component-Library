
package project3.poshak.project3.components

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.text.InputType
import android.util.AttributeSet
import android.view.Gravity
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import project3.poshak.project3.R

class CustomInputView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val labelView = TextView(context)
    val inputField = EditText(context)
    private val errorView = TextView(context)

    private var normalBackgroundColor =
        Color.rgb(26, 36, 64)

    private var normalBorderColor =
        Color.rgb(69, 79, 118)

    private var focusedBorderColor =
        Color.rgb(167, 139, 250)

    private var cornerRadius = 15f

    init {
        orientation = VERTICAL

        val density = resources.displayMetrics.density

        val typedArray = context.obtainStyledAttributes(
            attrs,
            R.styleable.CustomInputView,
            defStyleAttr,
            0
        )

        val label = typedArray.getString(
            R.styleable.CustomInputView_customLabel
        ) ?: "Enter Details"

        val hint = typedArray.getString(
            R.styleable.CustomInputView_customHint
        ) ?: "Enter Here"

        val inputTypeValue = typedArray.getInt(
            R.styleable.CustomInputView_customInputType,
            0
        )

        val labelColor = typedArray.getColor(
            R.styleable.CustomInputView_labelColor,
            Color.WHITE
        )

        val textColor = typedArray.getColor(
            R.styleable.CustomInputView_inputTextColor,
            Color.WHITE
        )

        val hintColor = typedArray.getColor(
            R.styleable.CustomInputView_inputHintColor,
            Color.LTGRAY
        )

        normalBackgroundColor = typedArray.getColor(
            R.styleable.CustomInputView_inputBackgroundColor,
            normalBackgroundColor
        )

        cornerRadius = typedArray.getDimension(
            R.styleable.CustomInputView_inputCornerRadius,
            15f * density
        )

        typedArray.recycle()

        labelView.text = label
        labelView.textSize = 12f
        labelView.setTextColor(labelColor)

        labelView.typeface =
            android.graphics.Typeface.create(
                "sans-serif-medium",
                android.graphics.Typeface.NORMAL
            )

        labelView.letterSpacing = 0.04f

        addView(
            labelView,
            LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        inputField.hint = hint
        inputField.textSize = 15f
        inputField.setTextColor(textColor)
        inputField.setHintTextColor(hintColor)

        inputField.inputType = when (inputTypeValue) {
            1 -> InputType.TYPE_CLASS_NUMBER
            2 -> InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            3 -> InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_PASSWORD
            else -> InputType.TYPE_CLASS_TEXT
        }

        inputField.setSingleLine(true)
        inputField.gravity = Gravity.CENTER_VERTICAL
        inputField.background = createInputBackground(false)

        inputField.typeface =
            android.graphics.Typeface.create(
                "sans-serif",
                android.graphics.Typeface.NORMAL
            )

        inputField.setPadding(
            (17 * density).toInt(),
            (14 * density).toInt(),
            (17 * density).toInt(),
            (14 * density).toInt()
        )

        inputField.minHeight = (54 * density).toInt()

        val inputParams = LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        inputParams.topMargin = (9 * density).toInt()

        addView(inputField, inputParams)

        errorView.textSize = 11f
        errorView.setTextColor(Color.rgb(251, 113, 133))
        errorView.visibility = GONE

        val errorParams = LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        errorParams.topMargin = (5 * density).toInt()

        addView(errorView, errorParams)

        inputField.setOnFocusChangeListener { _, hasFocus ->
            inputField.background =
                createInputBackground(hasFocus)
        }
    }

    private fun createInputBackground(
        focused: Boolean
    ): GradientDrawable {

        val density = resources.displayMetrics.density

        val shape = GradientDrawable()

        shape.setColor(normalBackgroundColor)
        shape.cornerRadius = cornerRadius

        shape.setStroke(
            (if (focused) 2 * density else density).toInt(),
            if (focused) focusedBorderColor
            else normalBorderColor
        )

        return shape
    }

    fun getText(): String =
        inputField.text.toString().trim()

    fun setErrorText(message: String) {
        errorView.text = message
        errorView.visibility = VISIBLE
    }

    fun clearError() {
        errorView.visibility = GONE
    }

    fun validateNotEmpty(): Boolean {
        return if (getText().isEmpty()) {
            setErrorText("This field is required")
            false
        } else {
            clearError()
            true
        }
    }

    fun clearInput() {
        inputField.text.clear()
        clearError()
    }
}
