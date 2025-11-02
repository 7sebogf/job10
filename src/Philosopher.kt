class Philosopher(val id: Int, val leftChopstick: Chopstick, val rightChopstick: Chopstick) {
    var isEating = false
    private var hasLeftChopstick = false
    private var hasRightChopstick = false

    fun tryToEat() {
        if (leftChopstick.take()) {
            hasLeftChopstick = true
            if (rightChopstick.take()) {
                hasRightChopstick = true
                isEating = true
            } else {
                leftChopstick.release()
                hasLeftChopstick = false
            }
        }
    }

    fun releaseChopsticks() {
        if (hasLeftChopstick) {
            leftChopstick.release()
            hasLeftChopstick = false
        }
        if (hasRightChopstick) {
            rightChopstick.release()
            hasRightChopstick = false
        }
        isEating = false
    }

    override fun toString(): String = "Философ $id"
}