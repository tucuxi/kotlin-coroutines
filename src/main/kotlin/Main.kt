import kotlinx.coroutines.*

fun main() {
    runBlocking {
        repeat(1000) {
            launch {
                println("Coroutine #$it")
                delay(2000)
            }
        }
    }
    println("Done")
}
