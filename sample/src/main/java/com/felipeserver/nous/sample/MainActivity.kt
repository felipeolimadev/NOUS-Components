package com.felipeserver.nous.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.felipeserver.nous.designsystem.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var gallery by rememberSaveable { mutableStateOf(false) }
            BackHandler(enabled = gallery) { gallery = false }
            if (gallery) GlassGallery() else FloatingNavigationExample(onShowGlassGallery = { gallery = true })
        }
    }
}

@Composable fun Demo() {
    var dark by remember { mutableStateOf(false) }; var reduced by remember { mutableStateOf(false) }; var expanded by remember { mutableStateOf(false) }; var selected by remember { mutableIntStateOf(0) }; var toolbarSelected by remember { mutableIntStateOf(-1) }
    NousTheme(dark) { CompositionLocalProvider(LocalReduceTransparency provides reduced) {
        Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("NOUS Components", style = MaterialTheme.typography.headlineMedium)
            NousToolbarActionGroup(
                enabled = !reduced,
                actions = listOf(
                    NousToolbarAction(
                        onClick = { toolbarSelected = 0 },
                        contentDescription = "Início",
                        content = { modifier, enabled ->
                            Text(
                                text = "H",
                                modifier = modifier,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                        },
                    ),
                    NousToolbarAction(
                        onClick = { toolbarSelected = 1 },
                        contentDescription = "Buscar",
                        content = { modifier, enabled ->
                            Text(
                                text = "S",
                                modifier = modifier,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                        },
                    ),
                    NousToolbarAction(
                        onClick = { toolbarSelected = 2 },
                        contentDescription = "Configurar",
                        content = { modifier, enabled ->
                            Text(
                                text = "C",
                                modifier = modifier,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                        },
                    ),
                ),
                selectedIndex = toolbarSelected,
            )
            Text("Índice selecionado: $toolbarSelected", style = MaterialTheme.typography.bodySmall)
            NousCard { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Configurações", style = MaterialTheme.typography.titleLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NousOptionSurface(selected == 0, { selected = 0 }, Modifier.weight(1f)) { Text("Padrão", Modifier.padding(12.dp)) }
                    NousOptionSurface(selected == 1, { selected = 1 }, Modifier.weight(1f), compact = true) { Text("Compacta", Modifier.padding(12.dp)) }
                }
                Row { Text("Tema escuro", Modifier.weight(1f)); Switch(dark, { dark = it }) }
                Row { Text("Reduzir transparência", Modifier.weight(1f)); Switch(reduced, { reduced = it }) }
            } }
            Box { NousPrimaryButton({ expanded = true }) { Text("Abrir menu") }; NousDropdownMenu(expanded, { expanded = false }) {
                DropdownMenuItem(text = { Text("Primeira opção") }, onClick = { selected = 0; expanded = false })
                DropdownMenuItem(text = { Text("Segunda opção") }, onClick = { selected = 1; expanded = false })
            } }
        }
    } }
}
@Preview @Composable fun LightPreview() { Demo() }
@Preview @Composable fun DarkPreview() { NousTheme(true) { Demo() } }
