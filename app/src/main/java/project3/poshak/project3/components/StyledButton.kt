
package project3.poshak.project3.components

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import project3.poshak.project3.R

class StyledButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.buttonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {

    init {
        val typedArray = context.obtainStyledAttributes(
            attrs, R.styleable.StyledButton, defStyleAttr, 0
        )

        val bgColor = typedArray.getColor(
            R.styleable.StyledButton_buttonBackgroundColor,
            Color.rgb(124, 58, 237)
        )

        val textColorValue = typedArray.getColor(
            R.styleable.StyledButton_buttonTextColor,
            Color.WHITE
        )

        val textSizeValue = typedArray.getDimension(
            R.styleable.StyledButton_buttonTextSize,
            16f * resources.displayMetrics.scaledDensity
        )

        val cornerRadius = typedArray.getDimension(
            R.styleable.StyledButton_buttonCornerRadius,
            17f * resources.displayMetrics.density
        )

        val allCapsValue = typedArray.getBoolean(
            R.styleable.StyledButton_buttonAllCaps,
            false
        )

        typedArray.recycle()

        val density = resources.displayMetrics.density

        val gradient = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            intArrayOf(lightenColor(bgColor, 0.18f), bgColor)
        )

        gradient.cornerRadius = cornerRadius

        gradient.setStroke(
            (1 * density).toInt(),
            Color.argb(55, 255, 255, 255)
        )

        background = RippleDrawable(
            ColorStateList.valueOf(
                Color.argb(65, 255, 255, 255)
            ),
            gradient,
            null
        )

        setTextColor(textColorValue)

        textSize = textSizeValue /
                resources.displayMetrics.scaledDensity

        isAllCaps = allCapsValue

        typeface = android.graphics.Typeface.create(
            "sans-serif-medium",
            android.graphics.Typeface.NORMAL
        )

        gravity = android.view.Gravity.CENTER

        setPadding(
            (20 * density).toInt(),
            (16 * density).toInt(),
            (20 * density).toInt(),
            (16 * density).toInt()
        )

        minHeight = (56 * density).toInt()

        elevation = 0f
        stateListAnimator = null
        includeFontPadding = false
    }

    private fun lightenColor(
        color: Int,
        amount: Float
    ): Int {
        val red = Color.red(color)
        val green = Color.green(color)
        val blue = Color.blue(color)

        return Color.rgb(
            (red + (255 - red) * amount).toInt(),
            (green + (255 - green) * amount).toInt(),
            (blue + (255 - blue) * amount).toInt()
        )
    }
}
