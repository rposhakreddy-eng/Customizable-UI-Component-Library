# Custom UI Component Library

A small, reusable library of **custom Android UI components** with
various styling options and attributes. This project promotes
understanding of **custom views and UI design principles**.

![Output](docs/output.svg)

## Problem Statement

Create a reusable library of custom UI components (e.g., a stylized
button, a custom text input field with validation) that can be easily
integrated into other Android projects. These components should be
customizable through **XML attributes** and **Kotlin code**.

## Description

Custom views are created by extending existing View classes and
composing new ones. Custom attributes are defined in XML
(`res/values/attrs.xml`) and handled in Kotlin code with
`obtainStyledAttributes`. This project emphasizes understanding how
views are drawn, how attributes are handled, and how to create
reusable UI elements.

## Components

### 1. StyledButton

A stylized button extending `AppCompatButton`, drawn with a
`GradientDrawable` background.

Custom XML attributes:

| Attribute | Format | Purpose |
|---|---|---|
| `app:buttonBackgroundColor` | color | Button background / gradient colour |
| `app:buttonTextColor` | color | Text colour |
| `app:buttonTextSize` | dimension | Text size |
| `app:buttonCornerRadius` | dimension | Corner rounding |
| `app:buttonAllCaps` | boolean | Uppercase text on/off |

```xml
<project3.poshak.project3.components.StyledButton
    android:layout_width="match_parent"
    android:layout_height="60dp"
    android:text="Submit"
    app:buttonBackgroundColor="#6366F1"
    app:buttonTextColor="#FFFFFF"
    app:buttonTextSize="17sp"
    app:buttonCornerRadius="30dp"
    app:buttonAllCaps="true"/>
```

### 2. CustomInputView

A custom text input field with label, hint, focus border and
**built-in validation**, composed as a reusable view group.

Custom XML attributes:

| Attribute | Format | Purpose |
|---|---|---|
| `app:customLabel` | string | Label above the field |
| `app:customHint` | string | Hint inside the field |
| `app:customInputType` | enum | `text` / `number` / `email` / `password` |
| `app:labelColor` | color | Label colour |
| `app:inputTextColor` | color | Entered text colour |
| `app:inputHintColor` | color | Hint colour |
| `app:inputBackgroundColor` | color | Field background colour |
| `app:inputCornerRadius` | dimension | Corner rounding |

```xml
<project3.poshak.project3.components.CustomInputView
    android:id="@+id/emailInput"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:customLabel="Email"
    app:customHint="Enter your email"
    app:customInputType="email"
    app:inputCornerRadius="16dp"/>
```

Kotlin API:

```kotlin
val email = findViewById<CustomInputView>(R.id.emailInput)
if (email.validateNotEmpty()) {
    val value = email.getText()
}
email.setErrorText("Email is required")
email.clearError()
email.clearInput()
```

## Concepts Used

- Extending existing views (`AppCompatButton`) and composing custom
  view groups (`CustomInputView`)
- Defining custom attributes with `declare-styleable` in `attrs.xml`
- Reading attributes in Kotlin with `obtainStyledAttributes` and
  recycling the `TypedArray`
- Drawing view backgrounds programmatically with `GradientDrawable`
  (gradient, corner radius, border, focus state)
- Input validation with error message display
- Reusable components that drop into any Android project layout

## Project Structure

```
app/src/main/java/project3/poshak/project3/
├── MainActivity.kt                  Demo screen using the components
└── components/
    ├── StyledButton.kt              Stylized custom button
    └── CustomInputView.kt           Input field with validation
app/src/main/res/
├── values/attrs.xml                 Custom XML attributes
├── layout/activity_main.xml         Demo layout
└── drawable/                        Component backgrounds
```

## How to Run

1. Open this folder in **Android Studio**.
2. Wait for Gradle sync to finish.
3. Connect an Android phone or start an emulator.
4. Press **Run** to see the component library demo.

## Output

![Custom UI Component Library output](docs/output.svg)
