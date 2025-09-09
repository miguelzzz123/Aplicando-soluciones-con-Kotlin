import kotlinx.coroutines.*

// Sealed class para los estados del resultado de login
sealed class ResultadoLogin {
    data class Exito(val perfil: PerfilUsuario) : ResultadoLogin()
    data class Error(val mensaje: String) : ResultadoLogin()
    object Autenticando : ResultadoLogin()
}

// Función suspend para autenticación asíncrona
suspend fun autenticarUsuario(usuario: Usuario): ResultadoLogin {
    // Simula demora de red
    delay(2000L)

    // Lógica de validación simple
    return if (usuario.nombreUsuario == "admin" && usuario.contrasena == "1234") {
        ResultadoLogin.Exito(
            PerfilUsuario(
                nombreUsuario = "Administrador",
                email = "admin@ejemplo.com"
            )
        )
    } else {
        ResultadoLogin.Error("Credenciales incorrectas")
    }
}