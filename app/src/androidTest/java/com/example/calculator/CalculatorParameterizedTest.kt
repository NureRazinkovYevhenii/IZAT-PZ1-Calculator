package com.example.calculator

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class CalculatorParameterizedTest(
    private val a: String,
    private val b: String,
    private val expected: String
) {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "Test: {0} + {1} = {2}")
        fun data(): Collection<Array<String>> {
            return listOf(
                arrayOf("1", "1", "2"),
                arrayOf("2", "3", "5"),
                arrayOf("10", "5", "15"),
                arrayOf("0", "7", "7"),
                arrayOf("-5", "5", "0")
            )
        }
    }

    @Test
    fun addParameterizedTest() {
        onView(withId(R.id.inputA)).perform(replaceText(a), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText(b), closeSoftKeyboard())

        onView(withId(R.id.btnAdd)).perform(click())

        onView(withId(R.id.tvResult)).check(matches(withText(expected)))
    }
}