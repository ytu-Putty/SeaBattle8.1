package model

enum class ShipType(val size: Int) {
    PATROL(1), DESTROYER(2), CRUIDER(3), BATTLESIP(4);
    companion object {
        fun fromSize(size: Int): ShipType? = entries.firstOrNull {it.size == size}
    }
}