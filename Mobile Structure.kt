// Typewriter function for animation with outline
fun typeWriter(text: String, delay: Long = 50) {
    val width = text.length + 4
    val borderDelay = delay / 2

    // Print top border
    print("+")
    for (i in 1 until width - 1) {
        print("-")
        Thread.sleep(borderDelay)
    }
    print("+")
    println()

    // Print text with sides
    print("| ")
    for (char in text) {
        print(char)
        Thread.sleep(delay)
    }
    print(" |")
    println()

    // Print bottom border
    print("+")
    for (i in 1 until width - 1) {
        print("-")
        Thread.sleep(borderDelay)
    }
    print("+")
    println()
}

fun main() {
    val mobile1 = Mobile(
        "POVA 2", 6, "Snapdragon 8 Gen 4", 8, 256, 5000, "Grey", 4999.0,
        120, 200.0, "4G", 2021, "Yes", true, true, true, 108,
        "Full HD", true, "Yes", "Yes", true, "Yes"
    )

    // Animated display
    typeWriter("Showing Mobile Model...")
    mobile1.model()
    Thread.sleep(500)

    typeWriter("Showing Display Info...")
    mobile1.display()
    Thread.sleep(500)

    typeWriter("Showing Functions...")
    mobile1.functions()
    Thread.sleep(500)

    typeWriter("Showing Communication Functions...")
    mobile1.communicationFunctions()
    Thread.sleep(500)

    typeWriter("Showing Properties...")
    mobile1.properties()
}

class Mobile(
    val name: String, val display: Int, val processor: String, var ram: Int, val storage: Int, val battery: Int,
    var colour: String, var price: Double, var camera: Int, var weight: Double, var network: String, val releaseYear: Int,
    val inDisplayFinger: String, val gyroscope: Boolean, var callFunction: Boolean, val videoCall: Boolean,
    val frontCameraPixels: Int, val recordingQuality: String, val fingerprintSensor: Boolean, val faceUnlock: String,
    val fastCharging: String, val wirelessCharging: Boolean, val waterResistance: String
) {
    fun display() {
        println("Display: $display inch")
        println("Screen 4K: $inDisplayFinger")
    }

    fun model() {
        println("Name: $name")
        println("Colour: $colour")
        println("Weight: $weight g")
    }

    fun functions() {
        println("Processor: $processor")
        println("RAM: $ram GB")
        println("Storage: $storage GB")
        println("Battery: $battery mAh")
        println("Gyroscope: $gyroscope")
        println("Camera: $camera MP")
        println("Recording Quality: $recordingQuality")
        println("Fingerprint Sensor: $fingerprintSensor")
        println("Face Unlock: $faceUnlock")
        println("Fast Charging: $fastCharging")
        println("Wireless Charging: $wirelessCharging")
    }

    fun communicationFunctions() {
        println("Call Function: $callFunction")
        println("Video Call: $videoCall")
        println("Network: $network")
    }

    fun properties() {
        println("Price: $price")
        println("Release Year: $releaseYear")
    }
}