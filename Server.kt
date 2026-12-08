package com.example.network_runner

import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.ServerSocket
import kotlin.concurrent.thread

// Data class to store logs
data class ChatLog(val sender: String, val message: String)

fun main() {
    val port = 8080
    println("Starting Guardian Network Server on port $port...")

    // Simulated database
    val chatLogs = mutableListOf(
        ChatLog("Mom", "Are you safe?"),
        ChatLog("Unknown", "Call me back."),
        ChatLog("School", "Reminder: Homework due.")
    )
    var isDangerDetected = false

    try {
        // Create the server socket
        val serverSocket = ServerSocket(port)
        println("Server is running. Waiting for client connections...")

        // Infinite loop to keep the server running
        while (true) {
            // Accept a client connection
            val clientSocket = serverSocket.accept()
            println("Client connected from: ${clientSocket.inetAddress.hostAddress}")

            // Handle each client in a new thread so the server doesn't freeze
            thread {
                try {
                    val reader = BufferedReader(InputStreamReader(clientSocket.getInputStream()))
                    val writer = PrintWriter(clientSocket.getOutputStream(), true)

                    // Send a welcome message to the client
                    writer.println("Welcome to Guardian Server.")

                    var request: String?

                    // Read requests from the client
                    while (true) {
                        request = reader.readLine() ?: break

                        // Fulfill Requirement: Support 3 different kinds of requests
                        when (request.trim().uppercase()) {
                            "STATUS" -> {
                                if (isDangerDetected) {
                                    writer.println("STATUS: DANGER DETECTED!")
                                } else {
                                    writer.println("STATUS: Child is Safe.")
                                }
                            }
                            "ALERT" -> {
                                isDangerDetected = true
                                writer.println("ALERT TRIGGERED: Signal sent to parent.")
                            }
                            "LOGS" -> {
                                val logsString = chatLogs.joinToString(separator = " | ") { "${it.sender}: ${it.message}" }
                                writer.println("RECENT CHATS: $logsString")
                            }
                            "EXIT" -> {
                                writer.println("Goodbye.")
                                break
                            }
                            else -> {
                                writer.println("ERROR: Unknown request.")
                            }
                        }
                    }
                } catch (e: Exception) {
                    println("Client disconnected or error: ${e.message}")
                } finally {
                    clientSocket.close()
                }
            }
        }
    } catch (e: Exception) {
        println("Server error: ${e.message}")
    }
}