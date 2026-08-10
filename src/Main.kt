import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.ServerSocket
import java.net.Socket

class HandleClientConnection(socket: Socket?) {
    private var defaultHtmlSize=0
    private var htmlResponseBody: String = """
    <!DOCTYPE html>
    <html>
    <head><title>Kotlin Server</title></head>
    <body>
        <h1>Hello World</h1>
        <p>CuteWeb brings you a great day!</p>
    </body>
    </html>
    """.trimIndent()

    init {
        defaultHtmlSize= htmlResponseBody.toByteArray().size

        val input = socket?.inputStream
        val output = socket?.outputStream

        readAllLines(InputStreamReader(input!!))


        val clientPrinter = PrintWriter(output!!, true)
        clientPrinter.print("HTTP/1.1 200 OK\r\nContent-Type: text/html; charset=UTF-8\r\nContent-Length: ${defaultHtmlSize}\r\nConnection: close\r\n")

        clientPrinter.print("\r\n")
        clientPrinter.print(htmlResponseBody)
        clientPrinter.flush()
    }

    private fun readAllLines(input: InputStreamReader) {
        val bufferedReader= BufferedReader(input)
        var finalLine: String=bufferedReader.readLine()
        while (finalLine.isNotBlank()) {
            finalLine = bufferedReader.readLine()
        }

    }

}

suspend fun main() {
    withContext(Dispatchers.IO) {
        try {
            // open a socket connection with port 8080, we don't have privileged to use systems port like 80.(http)
            val serverSocket= ServerSocket(8080)
            while (true) {
                val clientSocket = serverSocket.accept()
                launch {
                    HandleClientConnection(clientSocket)
                }
            }
        } catch (except: Exception) {
            except.printStackTrace()
        }
    }
}