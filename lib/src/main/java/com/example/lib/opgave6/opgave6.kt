open class Vehicle(
    private var brand: String,
    private var speed: Int
) {

    fun getBrand(): String {
        return brand
    }

    fun getSpeed(): Int {
        return speed
    }

    fun accelerate() {
        if (speed < 0) speed = 0
        speed += 10
        println("$brand speeds up to $speed km/h")
    }

    open fun honk() {
        println("Beep!")
    }
}

class Car(
    brand: String,
    speed: Int,
    private var fuelLevel: Int
) : Vehicle(brand, speed) {

    fun getFuelLevel(): Int {
        return fuelLevel
    }

    fun reduceFuel(amount: Int) {
        if (fuelLevel < 0) fuelLevel = 0

        if (fuelLevel >= amount) {
            fuelLevel -= amount
        } else {
            fuelLevel = 0
            println("${getBrand()} is out of fuel!")
        }
    }

    override fun honk() {
        println("${getBrand()} goes: HONK HONK!")
    }
}

class Bike(
    brand: String,
    speed: Int,
    private var bellSound: String
) : Vehicle(brand, speed) {

    fun ringBell() {
        if (bellSound.isBlank()) {
            bellSound = "Ring!"
        }
        println("${getBrand()} rings the bell: $bellSound")
    }
}


// ------------ Manager ---------------

class TrafficManager {

    private val vehicles: MutableList<Vehicle> = mutableListOf()

    fun register(vehicle: Vehicle) {
        vehicles.add(vehicle)
    }

    fun updateTraffic() {
        for (v in vehicles) {

            v.accelerate()

            if (v is Car) {
                v.reduceFuel(5)
                println("${v.getBrand()} fuel left: ${v.getFuelLevel()}")
            }

            if (v is Bike) {
                v.ringBell()
            }

            if (v.getSpeed() > 120) {
                println("${v.getBrand()} is going too fast!")
            }
        }
    }
}


// --------------- App -----------------

fun main() {
    val manager = TrafficManager()
    manager.register(Car("Toyota", 50, 80))
    manager.register(Bike("Giant", 20, "Ring ring!"))

    manager.updateTraffic()
}