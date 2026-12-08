package com.example.network_runner

import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.Socket

fun main() {
    val serverAddress = "127.0.0.1"
    val port = 8080

    println("Connecting to Guardian Server at $serverAddress:$port...")

    try {
        // Connect to the server
        val socket = Socket(serverAddress, port)
        val reader = BufferedReader(InputStreamReader(socket.getInputStream()))
        val writer = PrintWriter(socket.getOutputStream(), true)

        // Read the welcome message from the server
        println("Server says: ${reader.readLine()}")
        println("---------------------------------")

        // 1. Send a STATUS request
        println("Client sending: STATUS")
        writer.println("STATUS")
        println("Server response: ${reader.readLine()}")
        Thread.sleep(1000)

        // 2. Send an ALERT request
        println("\nClient sending: ALERT")
        writer.println("ALERT")
        println("Server response: ${reader.readLine()}")
        Thread.sleep(1000)

        // 3. Send a STATUS request again to see the change
        println("\nClient sending: STATUS")
        writer.println("STATUS")
        println("Server response: ${reader.readLine()}")
        Thread.sleep(1000)

        // 4. Send a LOGS request
        println("\nClient sending: LOGS")
        writer.println("LOGS")
        println("Server response: ${reader.readLine()}")

        // 5. Send EXIT request
        println("\nClient sending: EXIT")
        writer.println("EXIT")
        println("Server response: ${reader.readLine()}")

        socket.close()
    } catch (e: Exception) {
        println("Client error: Could not connect to server. Is the server running?")
    }
}