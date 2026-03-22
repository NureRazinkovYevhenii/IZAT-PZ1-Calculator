package com.example.calculator

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Assert.assertTrue // Додано для перевірки
import org.junit.Before // Додано для методу очищення
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Before
    fun clearLogcat() {
        Runtime.getRuntime().exec("logcat -c")
    }

    private fun assertLogcatContains(expectedMessage: String) {
        Thread.sleep(300)

        val process = Runtime.getRuntime().exec("logcat -d")
        val logOutput = process.inputStream.bufferedReader().use { it.readText() }

        assertTrue(
            "Logcat МАЄ містити повідомлення: '$expectedMessage'",
            logOutput.contains(expectedMessage)
        )
    }

    @Test
    fun addNumbers_ShowsCorrectResult() {
        onView(withId(R.id.inputA)).perform(typeText("2"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(typeText("3"), closeSoftKeyboard())

        onView(withId(R.id.btnAdd)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText("5")))

        assertLogcatContains("Add operation: 2 + 3 = 5")
    }

    @Test
    fun subtractNumbers_ShowsCorrectResult() {
        onView(withId(R.id.inputA)).perform(replaceText("5"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText("2"), closeSoftKeyboard())

        onView(withId(R.id.btnSub)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText("3")))

        assertLogcatContains("Subtract operation: 5 - 2 = 3")
    }

    @Test
    fun multiplyNumbers_ShowsCorrectResult() {
        onView(withId(R.id.inputA)).perform(replaceText("4"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText("3"), closeSoftKeyboard())

        onView(withId(R.id.btnMul)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText("12")))

        assertLogcatContains("Multiply operation: 4 * 3 = 12")
    }

    @Test
    fun divideNumbers_ShowsCorrectResult() {
        onView(withId(R.id.inputA)).perform(replaceText("10"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText("2"), closeSoftKeyboard())

        onView(withId(R.id.btnDiv)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText("5")))

        assertLogcatContains("Divide operation: 10 / 2 = 5")
    }

    @Test
    fun divideByZero_ShowsError() {
        onView(withId(R.id.inputA)).perform(replaceText("10"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText("0"), closeSoftKeyboard())

        onView(withId(R.id.btnDiv)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText("Error")))
    }
}