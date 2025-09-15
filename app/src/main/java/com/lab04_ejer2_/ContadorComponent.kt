package com.lab04_ejer2_


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ContadorComponents() {
    var ephemerealContador by remember { mutableStateOf(0) }
    var persistentContador by rememberSaveable { mutableStateOf(0) }
    var islocked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Comparando estados",
            style = MaterialTheme.typography.titleLarge
        )

        CounterRow(
            title = "Ephemeral (remember)",
            count = ephemerealContador,
            onIncrement = {ephemerealContador++},
            enabled=!islocked

        )


        CounterRow(
            title = "Persistente (rememberSaveable)",
            count = persistentContador,
            onIncrement = {persistentContador++},
            enabled=!islocked
        )

        Button(
            onClick = {islocked = !islocked},
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge
        ) {
            Text(if (islocked) "Desbloquear" else "Bloquear")
        }

        if(islocked){
            Row {
                Text("Contador bloqueado",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyMedium
                    )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Rota la pantalla",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )

    }
}


@Composable
fun CounterRow(
    title: String,
    count: Int,
    onIncrement: () -> Unit,
    enabled: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    )
    {
        Text("$title $count")
        Button(
            onClick = onIncrement,
            enabled=enabled
        ) {
            Text("+1")
        }
    }

}