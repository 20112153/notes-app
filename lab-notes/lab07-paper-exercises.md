# Lab 07 paper exercises

AI-assisted practice answers based on the course's five paper exercises.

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

The course duplicates exercise 4. The same solution applies.
