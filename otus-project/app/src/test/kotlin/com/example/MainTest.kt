package com.example

import org.example.getGreeting
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class MainTest {

    @Test
    fun testGetGreeting() {
        val expected = "Hello, World!"
        val actual = getGreeting()
        Assertions.assertEquals(expected, actual)
    }
}