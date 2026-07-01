package com.example.workermanagementapp.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.workermanagementapp.data.local.entity.Advance
import com.example.workermanagementapp.viewmodel.AdvanceViewModel
import com.example.workermanagementapp.viewmodel.AttendanceViewModel
import com.example.workermanagementapp.viewmodel.WorkerViewModel
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun WorkerDetailsScreen(
    workerId: Int,
    workerViewModel: WorkerViewModel,
    attendanceViewModel: AttendanceViewModel,
    advanceViewModel: AdvanceViewModel
) {

    var selectedMonth by remember {
        mutableStateOf(
            YearMonth.now()
        )
    }

    val worker by workerViewModel
        .getWorkerById(workerId)
        .collectAsState(initial = null)

    val attendanceList by attendanceViewModel
        .getAttendanceByWorker(workerId)
        .collectAsState(initial = emptyList())

    val advances by advanceViewModel
        .getAdvancesByWorker(workerId)
        .collectAsState(initial = emptyList())

    var showAdvanceDialog by remember {
        mutableStateOf(false)
    }

    var advanceToDelete by remember {
        mutableStateOf<Advance?>(null)
    }

    var advanceToEdit by remember {
        mutableStateOf<Advance?>(null)
    }

    worker?.let { currentWorker ->

        val filteredAttendance =
            attendanceList.filter {

                try {

                    YearMonth.from(
                        LocalDate.parse(it.date)
                    ) == selectedMonth

                } catch (e: Exception) {
                    false
                }
            }

        val presentDays =
            filteredAttendance.count {
                it.status == "Present"
            }

        val halfDays =
            filteredAttendance.count {
                it.status == "Half Day"
            }

        val absentDays =
            filteredAttendance.count {
                it.status == "Absent"
            }


    val totalEarned =
        (presentDays * currentWorker.dailySalary) +
                (halfDays * currentWorker.dailySalary / 2)

    val filteredAdvances =
        advances.filter {

            try {

                YearMonth.from(
                    LocalDate.parse(it.date)
                ) == selectedMonth

            } catch (e: Exception) {
                false
            }
        }

    val totalGiven =
        filteredAdvances.sumOf {
            it.amount
        }

    val currentBalance =
        totalEarned - totalGiven

        val overallPresentDays =
            attendanceList.count {
                it.status == "Present"
            }

        val overallHalfDays =
            attendanceList.count {
                it.status == "Half Day"
            }

        val overallEarned =
            (overallPresentDays * currentWorker.dailySalary) +
                    (overallHalfDays * currentWorker.dailySalary / 2)

        val overallGiven =
            advances.sumOf {
                it.amount
            }

        val overallBalance =
            overallEarned - overallGiven

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                text = currentWorker.name,
                style = MaterialTheme.typography.headlineMedium
            )


            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text("📞 ${currentWorker.phone}")

            Text("💰 ₹${currentWorker.dailySalary}/day")

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            var expanded by remember {
                mutableStateOf(false)
            }

            Button(
                onClick = {
                    expanded = true
                }
            ) {
                Text(
                    "${
                        selectedMonth.month.getDisplayName(
                            TextStyle.FULL,
                            Locale.getDefault()
                        )
                    } ${selectedMonth.year}"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                repeat(24) { index ->

                    val month =
                        YearMonth.now().minusMonths(
                            index.toLong()
                        )

                    DropdownMenuItem(
                        text = {

                            Text(
                                "${
                                    month.month.getDisplayName(
                                        TextStyle.FULL,
                                        Locale.getDefault()
                                    )
                                } ${month.year}"
                            )
                        },

                        onClick = {

                            selectedMonth = month
                            expanded = false
                        }
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Attendance Summary",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text("Present Days : $presentDays")

                    Text("Half Days : $halfDays")

                    Text("Absent Days : $absentDays")
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Account Summary",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Monthly Summary",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text("Earned : ₹$totalEarned")

                    Text("Given : ₹$totalGiven")

                    Text(
                        text =
                            if (currentBalance >= 0)
                                "Balance Due : ₹$currentBalance"
                            else
                                "Extra Paid : ₹${kotlin.math.abs(currentBalance)}"
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    HorizontalDivider()

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        text = "Overall Account",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text("Total Earned : ₹$overallEarned")

                    Text("Total Given : ₹$overallGiven")

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            if (overallBalance >= 0)
                                "Overall Balance Due : ₹$overallBalance"
                            else
                                "Overall Extra Paid : ₹${kotlin.math.abs(overallBalance)}",

                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Button(
                onClick = {
                    showAdvanceDialog = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Payment")
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = "Attendance History",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

        }

        items(filteredAttendance) { attendance ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "📅 ${attendance.date}",
                        style = MaterialTheme.typography.titleSmall
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = when (attendance.status) {
                            "Present" -> "✅ Present"
                            "Half Day" -> "🟡 Half Day"
                            else -> "❌ Absent"
                        }
                    )
                }
            }
        }

        item {

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = "Payment History",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )
        }

        items(filteredAdvances) { advance ->

            var expanded by remember {
                mutableStateOf(false)
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Column {

                        Text(
                            text = "₹${advance.amount}",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(advance.reason)

                        Text(
                            text = advance.date,
                            style = MaterialTheme.typography.bodySmall
                        )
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
                                    advanceToEdit = advance
                                }
                            )

                            DropdownMenuItem(
                                text = {
                                    Text("Delete")
                                },
                                onClick = {

                                    expanded = false
                                    advanceToDelete = advance
                                }
                            )
                        }
                    }
                }
            }
        }
    }
    advanceToDelete?.let { advance ->

        AlertDialog(
            onDismissRequest = {
                advanceToDelete = null
            },

            confirmButton = {

                Button(
                    onClick = {

                        advanceViewModel.deleteAdvance(
                            advance
                        )

                        advanceToDelete = null
                    }
                ) {
                    Text("Delete")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        advanceToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            },

            title = {
                Text("Delete Advance")
            },

            text = {
                Text(
                    "Delete ₹${advance.amount} advance?"
                )
            }
        )
    }

    advanceToEdit?.let { advance ->

        EditAdvanceDialog(

            advance = advance,

            onDismiss = {
                advanceToEdit = null
            },

            onSave = { updatedAdvance ->

                advanceViewModel.updateAdvance(
                    updatedAdvance
                )

                advanceToEdit = null
            }
        )
    }

    if (showAdvanceDialog) {

        AddAdvanceDialog(

            onDismiss = {
                showAdvanceDialog = false
            },

            onSave = { amount, reason ->

                advanceViewModel.addAdvance(
                    workerId = workerId,
                    amount = amount,
                    reason = reason,
                    date = java.time.LocalDate.now().toString()
                )

                showAdvanceDialog = false
            }
        )
    }
}
}

@Composable
fun EditAdvanceDialog(
    advance: Advance,
    onDismiss: () -> Unit,
    onSave: (Advance) -> Unit
) {

    var amount by remember {
        mutableStateOf(
            advance.amount.toString()
        )
    }

    var reason by remember {
        mutableStateOf(
            advance.reason
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {

            Button(
                onClick = {

                    val updatedAmount =
                        amount.toDoubleOrNull()
                            ?: return@Button

                    onSave(
                        advance.copy(
                            amount = updatedAmount,
                            reason = reason
                        )
                    )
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
            Text("Edit Advance")
        },

        text = {

            Column {

                OutlinedTextField(
                    value = amount,
                    onValueChange = {
                        amount = it
                    },
                    label = {
                        Text("Amount")
                    }
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = {
                        reason = it
                    },
                    label = {
                        Text("Reason")
                    }
                )
            }
        }
    )
}

@Composable
fun AddAdvanceDialog(
    onDismiss: () -> Unit,
    onSave: (Double, String) -> Unit
) {

    var amount by remember {
        mutableStateOf("")
    }

    var reason by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        confirmButton = {

            Button(
                onClick = {

                    val advanceAmount =
                        amount.toDoubleOrNull()

                    if (
                        advanceAmount != null &&
                        reason.isNotBlank()
                    ) {

                        onSave(
                            advanceAmount,
                            reason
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
            Text("Add Payment")
        },

        text = {

            Column {

                OutlinedTextField(
                    value = amount,
                    onValueChange = {
                        amount = it
                    },
                    label = {
                        Text("Amount")
                    }
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                OutlinedTextField(
                    value = reason,
                    onValueChange = {
                        reason = it
                    },
                    label = {
                        Text("Reason")
                    }
                )
            }
        }
    )
}