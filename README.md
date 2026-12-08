# Overview

This software is a Client-Server networking application written in Kotlin. It acts as the backend server for the "Guardian" child safety ecosystem. As a software engineer, I am building this to learn how mobile apps communicate with backend servers over a network using TCP sockets.

To use the software, you must run the Server program first, which will listen for connections on port 8080. Then, you run the Client program, which connects to the server, sends various requests (like asking for the child's status, triggering a danger alert, or viewing recent chat logs), and displays the server's responses in the console.

My purpose for writing this software is to understand socket programming, how to handle concurrent connections using threads, and how to define custom communication protocols between two pieces of software.

[Software Demo Video](https://youtu.be/6po0Lxt0nOo)

# Network Communication

*   **Architecture:** I used the Client-Server model. The server listens for connections, and the client initiates the requests.
*   **Protocol & Port:** I used TCP (Transmission Control Protocol) and the server listens on port 8080.
*   **Message Format:** The messages sent between the client and server are plain text strings. The client sends specific command keywords (`STATUS`, `ALERT`, `LOGS`, `EXIT`), and the server parses these commands and returns formatted text responses (e.g., "STATUS: Child is Safe").

# Development Environment

*   **Tools:** Android Studio (used for the Kotlin/JVM environment)
*   **Language:** Kotlin
*   **Libraries:** I used standard Java networking libraries built into the JDK: `java.net.ServerSocket`, `java.net.Socket`, `java.io.BufferedReader`, `java.io.PrintWriter`, and `kotlin.concurrent.thread` for handling multiple clients.

# Useful Websites

*   [Kotlin Documentation: Networking](https://kotlinlang.org/docs/network.html)
*   [Baeldung: Kotlin TCP Sockets](https://www.baeldung.com/kotlin/sockets)
*   [GeeksForGeeks: Socket Programming in Java](https://www.geeksforgeeks.org/socket-programming-in-java/)

# Future Work

*   Add a Graphical User Interface (GUI) using Compose Desktop instead of running in the console.
*   Implement a database (like SQLite) to permanently store the chat logs instead of storing them temporarily in memory.
*   Add encryption (like SSL/TLS) so the network traffic between the parent's app and the server cannot be intercepted.
