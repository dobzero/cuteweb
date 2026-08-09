import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket

suspend fun main() {
    withContext(Dispatchers.IO) {
        try {
            val serverSocket= Socket()
            // open a socket connection with port 8080, we don't have privileged to use systems port like 80.(http)
            serverSocket.bind(InetSocketAddress("127.0.0.1", 8080))
            serverSocket.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}