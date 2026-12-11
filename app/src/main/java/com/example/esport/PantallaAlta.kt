package com.example.esport

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.esport.ui.theme.Equipo

@Composable
fun PantallaAlta(
    onGuardar: (String, String, String) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var nickname by rememberSaveable { mutableStateOf("") }
    var rol by rememberSaveable { mutableStateOf("") }
    var intentado by rememberSaveable { mutableStateOf(false) }

    // Si ya se intentó guardar, indica qué campo vacío hay que corregir
    fun error(campo: String, valor: String) =
        if (intentado && valor.isBlank()) "Introduce el $campo" else null

    Column(
        modifier = Modifier.fillMaxSize().background(Fondo)
            .statusBarsPadding().navigationBarsPadding().imePadding()
            .verticalScroll(rememberScrollState()).padding(20.dp)
    ) {
        Text(
            text = "NUEVO JUGADOR",
            color = com.example.esport.Equipo,
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = Equipo,
            modifier = Modifier.padding(top = 16.dp).align(Alignment.CenterHorizontally)
        )
        Divisor()
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Campo("Nombre", nombre, error = error("nombre", nombre)) { nombre = it }
            Campo("Nickname", nickname, error = error("nickname", nickname)) { nickname = it }
            Campo("Rol", rol, error = error("rol", rol)) { rol = it }
        }
        Divisor()
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onCancelar) { Text("Cancelar", color = Descripcion) }
            Button(
                onClick = {
                    intentado = true
                    if (nombre.isNotBlank() && nickname.isNotBlank() && rol.isNotBlank()) {
                        onGuardar(nombre.trim(), nickname.trim(), rol.trim())
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = com.example.esport.Equipo)
            ) { Text("Guardar") }
        }
    }
}

@Composable
fun Campo(
    etiqueta: String,
    valor: String,
    colorTexto: Color = Nombre,
    error: String? = null,
    onCambio: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = colorTexto,
            unfocusedTextColor = colorTexto,
            errorTextColor = colorTexto,
            focusedBorderColor = Separador,
            unfocusedBorderColor = Descripcion,
            errorBorderColor = Color(0xFFFF6B6B),
            focusedLabelColor = Separador,
            unfocusedLabelColor = Descripcion,
            errorLabelColor = Color(0xFFFF6B6B),
            errorSupportingTextColor = Color(0xFFFF6B6B)
        )
    )
}

@Preview(showBackground = true)
@Composable
fun PantallaAltaPreview() {
    PantallaAlta(onGuardar = { _, _, _ -> }, onCancelar = {})
}
