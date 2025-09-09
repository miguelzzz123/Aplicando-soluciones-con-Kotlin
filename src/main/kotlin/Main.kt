import kotlinx.coroutines.*

// Función main con runBlocking
fun main() = runBlocking {
    println("=== Simulador de Autenticación con Corutinas ===\n")

    // Prueba con credenciales correctas
    println("🔐 Iniciando autenticación...")
    println("Estado: ${ResultadoLogin.Autenticando}")

    val resultado1 = autenticarUsuario(Usuario("admin", "1234"))

    when (resultado1) {
        is ResultadoLogin.Exito -> {
            // Aplicando función de ámbito let
            resultado1.perfil.let { perfil ->
                println("✅ ¡Autenticación exitosa!")
                println("👤 Usuario: ${perfil.nombreUsuario}")
                println("📧 Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> {
            println("❌ Error de autenticación: ${resultado1.mensaje}")
        }
        is ResultadoLogin.Autenticando -> {
            println("⏳ Autenticando...")
        }
    }

    println("\n" + "=".repeat(50) + "\n")

    // Prueba con credenciales incorrectas
    println("🔐 Iniciando segunda autenticación...")
    println("Estado: ${ResultadoLogin.Autenticando}")

    val resultado2 = autenticarUsuario(Usuario("usuario", "0000"))

    when (resultado2) {
        is ResultadoLogin.Exito -> {
            resultado2.perfil.let { perfil ->
                println("✅ ¡Autenticación exitosa!")
                println("👤 Usuario: ${perfil.nombreUsuario}")
                println("📧 Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> {
            println("❌ Error de autenticación: ${resultado2.mensaje}")
        }
        is ResultadoLogin.Autenticando -> {
            println("⏳ Autenticando...")
        }
    }

    println("\n🏁 Proceso de autenticación completado")
}
