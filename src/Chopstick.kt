class Chopstick(val id: Int) {
    private var isTaken = false

    @Synchronized
    fun take(): Boolean {
        if (!isTaken) {
            isTaken = true
            return true
        }
        return false
    }

    @Synchronized
    fun release() {
        isTaken = false
    }
}