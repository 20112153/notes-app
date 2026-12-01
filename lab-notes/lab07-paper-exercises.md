# Lab 07 paper exercises

Answers to the five lambda exercises from Lab 07, worked through with AI assistance.

## 1 - Delete without a lambda

    fun deleteNote(id: Int): Boolean {
        var deleted = false
        val iterator = notes.iterator()
        while (iterator.hasNext()) {
            if (iterator.next().id == id) {
                iterator.remove()
                deleted = true
            }
        }
        return deleted
    }

## 2 - Count positive numbers

    fun countPositive(numbers: List<Int>): Int {
        var count = 0
        for (number in numbers) {
            if (number > 0) count++
        }
        return count
    }

## 3 - Filter short words

    fun getShortWords(words: List<String>): List<String> {
        val result = mutableListOf<String>()
        for (word in words) {
            if (word.length <= 4) result.add(word)
        }
        return result
    }

## 4 - Even numbers greater than 10

    fun getNumbers(numbers: List<Int>): List<Int> =
        numbers.filter { it % 2 == 0 && it > 10 }

## 5 - Same condition

This is the same question as exercise 4, so the answer is the same.
