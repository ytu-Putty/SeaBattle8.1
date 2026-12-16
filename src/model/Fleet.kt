package model

class Fleet {
    private val ships = mutableMapOf<Int, Ship>()
    private var nextId = 1
    fun findById(id: Int): Ship? = ships[id]
    fun aliveShipsCount(): Int = ships.values.count { !it.isSunk }
    fun findAt(cell: Cell): Ship? = ships.values.firstOrNull { cell in it.occupiedCells() }
    fun bowDirection(cell: Cell): Direction? = findAt(cell)?.let { ship ->
        if (ship.position == cell && !ship.isSunk) ship.direction else null
    }

    fun hasShips(): Boolean = ships.values.any { !it.isSunk }

    fun canPlace(ship: Ship): Boolean = ship.occupiedCells().all { cell ->
        cell.isInside() && findAt(cell) == null &&
                neighborsIncludingDiagonals(cell).none { findAt(it) != null }
    }
    fun place(type: ShipType, start: Cell, direction: Direction): Boolean {
        val ship = Ship(nextId, type, start, direction)
        if (!canPlace(ship)) return false
        ships[nextId] = ship
        nextId++
        return true
    }
    fun reset() {
        ships.clear()
        nextId = 1
    }

}
fun testFleet() {
    val fleet = Fleet()

    println("Пустой флот, живых кораблей: ${fleet.aliveShipsCount()}") // 0
    println("Поиск несуществующего ID 1: ${fleet.findById(1)}")       // null

    fleet.place(ShipType.PATROL, Cell(0, 0), Direction.UP) // или твой тип однопалубного корабля
    println("После добавления, живых: ${fleet.aliveShipsCount()}")     // 1

    val ship = fleet.findById(1)
    println("Найден корабль ID 1, здоровье: ${ship?.health}")         // 1

    ship?.receiveHit(Cell(0, 0))
    println("После потопления, живых: ${fleet.aliveShipsCount()}")     // 0
}