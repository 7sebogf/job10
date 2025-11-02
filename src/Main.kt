import kotlin.random.Random

fun main() {
    println("=== СИМУЛЯЦИЯ ОБЕДАЮЩИХ ФИЛОСОФОВ ===")

    print("Введите количество философов: ")
    val numPhilosophers = readLine()?.toIntOrNull() ?: 5

    if (numPhilosophers < 2) {
        println("Должно быть как минимум 2 философа!")
        return
    }

    // Создаем палочки
    val chopsticks = List(numPhilosophers) { i -> Chopstick(i + 1) }

    // Создаем философов
    val philosophers = List(numPhilosophers) { i ->
        val leftChopstick = chopsticks[i]
        val rightChopstick = chopsticks[(i + 1) % numPhilosophers]
        Philosopher(i + 1, leftChopstick, rightChopstick)
    }

    // Случайный порядок выбора палочек
    val randomOrder = philosophers.shuffled()

    println("\nПорядок выбора палочек: ${randomOrder.joinToString { it.toString() }}")
    println("\nНачинаем процесс выбора палочек...")

    // Философы по очереди пытаются взять палочки
    for (philosopher in randomOrder) {
        philosopher.tryToEat()
        val status = if (philosopher.isEating) "взял палочки" else "ждет"
        println("${philosopher} - $status")
    }

    // Выводим результаты
    println("\n=== РЕЗУЛЬТАТЫ ===")
    val eatingPhilosophers = philosophers.filter { it.isEating }
    val thinkingPhilosophers = philosophers.filter { !it.isEating }

    println("Обедают (${eatingPhilosophers.size}):")
    eatingPhilosophers.forEach { println("  $it") }

    println("\nРазмышляют (${thinkingPhilosophers.size}):")
    thinkingPhilosophers.forEach { println("  $it") }

    // Анализируем ситуацию
    println("\n=== АНАЛИЗ ===")
    when {
        eatingPhilosophers.size == numPhilosophers ->
            println("Удивительно! Все философы обедают!")
        eatingPhilosophers.isEmpty() ->
            println("Все философы размышляют - возможно, возникла взаимная блокировка!")
        eatingPhilosophers.size >= numPhilosophers / 2 ->
            println("Большинство философов могут обедать")
        else ->
            println("Меньшинство философов могут обедать")
    }

    // Освобождаем палочки
    philosophers.forEach { it.releaseChopsticks() }
}