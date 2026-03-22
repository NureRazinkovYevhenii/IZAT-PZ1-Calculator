package com.example.calculator

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.CoreMatchers.containsString
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HistoryLifecycleTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private val PREFS_NAME = "CalculatorPrefs"

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    @After
    fun tearDown() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    @Test
    fun historyIsSaved_And_SurvivesActivityRecreation() {
        onView(withId(R.id.inputA)).perform(replaceText("8"), closeSoftKeyboard())
        onView(withId(R.id.inputB)).perform(replaceText("2"), closeSoftKeyboard())
        onView(withId(R.id.btnMul)).perform(click())

        onView(withId(R.id.tvHistory))
            .check(matches(withText(containsString("8 * 2 = 16"))))

        activityRule.scenario.recreate()

        onView(withId(R.id.tvHistory))
            .check(matches(withText(containsString("8 * 2 = 16"))))
    }
}