package com.lab04_ejer2_

import android.R
import android.icu.text.CaseMap
import android.os.Debug
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContadorComponents() {
    var ephemerealContador by remember { mutableStateOf(0) }
    var persistentContador by rememberSaveable { mutableStateOf(0) }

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
            onIncrement = {ephemerealContador++}
        )


        CounterRow(
            title = "Persistente (rememberSaveable)",
            count = persistentContador,
            onIncrement = {persistentContador++}
        )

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
    onIncrement: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    )
    {
        Text("$title $count")
        Button(onClick = onIncrement) {
            Text("+1")
        }
    }

}