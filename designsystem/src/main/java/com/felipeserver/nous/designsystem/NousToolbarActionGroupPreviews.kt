package com.felipeserver.nous.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true, name = "NousToolbarActionGroup - 1 ação")
@Composable
fun NousToolbarActionGroupOneActionPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
            ),
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - 2 ações")
@Composable
fun NousToolbarActionGroupTwoActionsPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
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
            ),
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - 3 ações")
@Composable
fun NousToolbarActionGroupThreeActionsPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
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
                    onClick = {},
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
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - 4 ações")
@Composable
fun NousToolbarActionGroupFourActionsPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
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
                    onClick = {},
                    contentDescription = "Favoritos",
                    content = { modifier, enabled ->
                        Text(
                            text = "F",
                            modifier = modifier,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                        )
                    },
                ),
                NousToolbarAction(
                    onClick = {},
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
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - escuro")
@Composable
fun NousToolbarActionGroupDarkPreview() {
    NousTheme(darkTheme = true) {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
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
                    onClick = {},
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
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - selecionado")
@Composable
fun NousToolbarActionGroupSelectedPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
                    contentDescription = "Buscar (selecionado)",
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
                    onClick = {},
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
            selectedIndex = 1,
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - desabilitado")
@Composable
fun NousToolbarActionGroupDisabledPreview() {
    NousTheme {
        NousToolbarActionGroup(
            enabled = false,
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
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
                    onClick = {},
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
            ),
        )
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - fundo escuro complexo")
@Composable
fun NousToolbarActionGroupComplexBackgroundPreview() {
    NousTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1E1E1E)),
        ) {
            NousToolbarActionGroup(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                actions = listOf(
                    NousToolbarAction(
                        onClick = {},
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
                        onClick = {},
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
                ),
            )
        }
    }
}

@Preview(showBackground = true, name = "NousToolbarActionGroup - com rótulos")
@Composable
fun NousToolbarActionGroupWithLabelsPreview() {
    NousTheme {
        NousToolbarActionGroup(
            actions = listOf(
                NousToolbarAction(
                    onClick = {},
                    contentDescription = "Início",
                    content = { modifier, enabled ->
                        Row(
                            modifier = modifier
                                .padding(horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "H",
                                modifier = Modifier.size(22.dp),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                            Text(
                                text = "Início",
                                modifier = Modifier.padding(start = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                        }
                    },
                ),
                NousToolbarAction(
                    onClick = {},
                    contentDescription = "Buscar",
                    content = { modifier, enabled ->
                        Row(
                            modifier = modifier
                                .padding(horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "S",
                                modifier = Modifier.size(22.dp),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                            Text(
                                text = "Buscar",
                                modifier = Modifier.padding(start = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Unspecified,
                            )
                        }
                    },
                ),
            ),
        )
    }
}
