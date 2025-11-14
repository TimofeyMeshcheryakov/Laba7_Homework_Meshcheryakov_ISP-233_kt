package transport

fun main() {
    println("Задание 1")
    println()
    val transports = listOf<Transport>(
        Horse("Буцефал"),
        Dragon("Дракон"),
        Boat("Морской клещ"),
        Teleport("Магический портал")
    )
    for (transport in transports) {
        println("--- ${transport.name} ---")
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
    println("демо")
    println("Один список Transport, но разное поведение:")

    transports.forEach { transport ->
        print("${transport.name}: ")
        transport.move()
    }
}