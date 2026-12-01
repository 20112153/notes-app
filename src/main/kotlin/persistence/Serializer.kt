package persistence

/** Common interface for storing and reading application data. */
interface Serializer {
    fun write(obj: Any?)

    fun <T> read(classType: Class<T>): T
}
