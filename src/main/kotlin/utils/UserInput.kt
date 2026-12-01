package utils

import java.io.EOFException

private fun readInput(): String = readlnOrNull() ?: throw EOFException("Input closed")

fun readNextInt(prompt: String = ""): Int {
    while (true) {
        print(prompt)

        val value = readInput().trim().toIntOrNull()
        if (value != null) {
            return value
        }

        println("Please enter a valid integer.")
    }
}

fun readNextDouble(prompt: String = ""): Double {
    while (true) {
        print(prompt)

        val value = readInput().trim().toDoubleOrNull()
        if (value != null) {
            return value
        }

        println("Please enter a valid double.")
    }
}

fun readNextFloat(prompt: String = ""): Float {
    while (true) {
        print(prompt)

        val value = readInput().trim().toFloatOrNull()
        if (value != null) {
            return value
        }

        println("Please enter a valid float.")
    }
}

fun readNextLine(prompt: String = ""): String {
    print(prompt)
    return readInput()
}

fun readNextChar(prompt: String = ""): Char {
    while (true) {
        print(prompt)
        val input = readInput().trim()

        if (input.length == 1) {
            return input[0]
        }

        println("Please enter exactly one character.")
    }
}

fun readNextBoolean(prompt: String = ""): Boolean {
    while (true) {
        print(prompt)
        when (readInput().trim().lowercase()) {
            "y", "yes", "true" -> return true
            "n", "no", "false" -> return false
            else -> println("Please enter y or n.")
        }
    }
}
