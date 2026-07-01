package com.example.workermanagementapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.workermanagementapp.data.local.entity.Worker
import com.example.workermanagementapp.viewmodel.WorkerViewModel
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerListScreen(
    viewModel: WorkerViewModel,
    navController: NavHostController
) {

    val workers by viewModel.workers.collectAsState()

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var workerToDelete by remember {
        mutableStateOf<Worker?>(null)
    }

    var workerToEdit by remember {
        mutableStateOf<Worker?>(null)
    }

    var searchQuery by remember {
        mutableStateOf("")
    }
    val filteredWorkers = workers.filter {

        it.name.contains(
            searchQuery,
            ignoreCase = true
        )
    }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showAddDialog = true
                },
                modifier = Modifier.padding(bottom = 70.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Worker"
                )
            }
        }
    ) { padding ->

        if (workers.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No workers added")

            }
        }

        else{
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Total Workers: ${workers.size}",
                        modifier = Modifier.padding(16.dp)
                    )
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),

                    placeholder = {
                        Text("Search Worker...")
                    },

                    singleLine = true
                )

                if (filteredWorkers.isEmpty()) {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No workers found")
                    }

                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        items(
                            items = filteredWorkers,
                            key = { it.id }
                        ) { worker ->

                            WorkerItem(
                                worker = worker,
                                onDeleteClick = {
                                    workerToDelete = worker
                                },
                                onEditClick = {
                                    workerToEdit = worker
                                },
                                onViewDetails = {

                                    navController.navigate(
                                        Screen.WorkerDetails.createRoute(
                                            worker.id
                                        )
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }




        if (showAddDialog) {

            AddWorkerDialog(
                onDismiss = {
                    showAddDialog = false
                },
                onSave = { name, phone, salary ->

                    viewModel.addWorker(
                        name = name,
                        phone = phone,
                        dailySalary = salary
                    )

                    showAddDialog = false
                }
            )
        }

        workerToDelete?.let { worker ->

            DeleteWorkerDialog(
                worker = worker,
                onDismiss = {
                    workerToDelete = null
                },
                onDelete = {

                    viewModel.deleteWorker(it)

                    workerToDelete = null
                }
            )
        }

        workerToEdit?.let { worker ->

            EditWorkerDialog(
                worker = worker,

                onDismiss = {
                    workerToEdit = null
                },

                onSave = { updatedWorker ->

                    viewModel.updateWorker(updatedWorker)

                    workerToEdit = null
                }
            )
        }
    }
}

@Composable
fun WorkerItem(
    worker: Worker,
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit,
    onViewDetails: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }
    val workerColors = listOf(
        Color(0xFFE3F2FD), // Blue
        Color(0xFFE8F5E9), // Green
        Color(0xFFFFF3E0), // Orange
        Color(0xFFF3E5F5), // Purple
        Color(0xFFFFEBEE), // Red
        Color(0xFFE0F7FA), // Cyan
        Color(0xFFF1F8E9)  // Lime
    )
    val cardColor = workerColors[
        worker.name.hashCode().absoluteValue % workerColors.size
    ]


    Card(
        colors = CardDefaults.cardColors(
            containerColor = cardColor
        )
        ,modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 12.dp,
                vertical = 6.dp
            )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row {

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = worker.name.first()
                            .uppercase(),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text(
                        text = worker.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "📞 ${worker.phone}"
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "💰 ₹${worker.dailySalary}/day",
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    TextButton(
                        onClick = onViewDetails
                    ) {
                        Text("View Details")
                    }
                }
            }

            Box {

                IconButton(
                    onClick = {
                        expanded = true
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = null
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {

                    DropdownMenuItem(
                        text = {
                            Text("Edit")
                        },
                        onClick = {
                            expanded = false
                            onEditClick()
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text("Delete")
                        },
                        onClick = {
                            expanded = false
                            onDeleteClick()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AddWorkerDialog(
    onDismiss: () -> Unit,
    onSave: (
        String,
        String,
        Double
    ) -> Unit
) {

    var name by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }

    var salary by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {

            Button(
                onClick = {

                    if (
                        name.isNotBlank() &&
                        phone.isNotBlank() &&
                        salary.isNotBlank()
                    ) {

                        onSave(
                            name,
                            phone,
                            salary.toDoubleOrNull() ?: 0.0
                        )
                    }
                }
            ) {
                Text("Save")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        },

        title = {
            Text("Add Worker")
        },

        text = {

            Column {

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },
                    label = {
                        Text("Name")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text
                    )
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                    },
                    label = {
                        Text("Phone")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )

                OutlinedTextField(
                    value = salary,
                    onValueChange = {
                        salary = it
                    },
                    label = {
                        Text("Daily Salary")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    )
                )
            }
        }
    )
}

@Composable
fun DeleteWorkerDialog(
    worker: Worker,
    onDismiss: () -> Unit,
    onDelete: (Worker) -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {

            Button(
                onClick = {
                    onDelete(worker)
                }
            ) {
                Text("Delete")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        },

        title = {
            Text("Delete Worker")
        },

        text = {
            Text(
                text = "Are you sure you want to delete ${worker.name}?"
            )
        }
    )
}

@Composable
fun EditWorkerDialog(
    worker: Worker,
    onDismiss: () -> Unit,
    onSave: (Worker) -> Unit
) {

    var name by remember(worker.id) {
        mutableStateOf(worker.name)
    }

    var phone by remember(worker.id) {
        mutableStateOf(worker.phone)
    }

    var salary by remember(worker.id) {
        mutableStateOf(worker.dailySalary.toString())
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {

            Button(
                onClick = {

                    if (
                        name.isNotBlank() &&
                        phone.isNotBlank() &&
                        salary.isNotBlank()
                    ) {

                        onSave(
                            worker.copy(
                                name = name,
                                phone = phone,
                                dailySalary = salary.toDoubleOrNull() ?: 0.0
                            )
                        )
                    }
                }
            ) {
                Text("Update")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        },

        title = {
            Text("Edit Worker")
        },

        text = {

            Column {

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },
                    label = {
                        Text("Name")
                    },
                    singleLine = true
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                    },
                    label = {
                        Text("Phone")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )

                OutlinedTextField(
                    value = salary,
                    onValueChange = {
                        salary = it
                    },
                    label = {
                        Text("Daily Salary")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    )
                )
            }
        }
    )
}