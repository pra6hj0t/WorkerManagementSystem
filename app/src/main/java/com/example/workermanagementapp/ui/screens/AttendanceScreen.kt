package com.example.workermanagementapp.ui.screens

import android.widget.Toast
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.workermanagementapp.data.local.entity.Worker
import com.example.workermanagementapp.viewmodel.AttendanceViewModel
import com.example.workermanagementapp.viewmodel.WorkerViewModel
import java.time.LocalDate
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceScreen(
    workerViewModel: WorkerViewModel,
    attendanceViewModel: AttendanceViewModel
) {

    val workers by workerViewModel.workers.collectAsState()

    val attendanceMap = remember {
        mutableStateMapOf<Int, String>()
    }

    val context = LocalContext.current

    val today = LocalDate.now().toString()

    val todayAttendance by attendanceViewModel
        .getAttendanceByDate(today)
        .collectAsState(initial = emptyList())

    LaunchedEffect(todayAttendance) {

        todayAttendance.forEach { attendance ->

            attendanceMap[attendance.workerId] =
                attendance.status
        }
    }

    LaunchedEffect(workers) {

        workers.forEach { worker ->

            if (!attendanceMap.containsKey(worker.id)) {

                attendanceMap[worker.id] = "Absent"
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column {
                        Text("Attendance")

                        Text(
                            text = today,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            )
        },
        modifier = Modifier.padding(bottom = 70.dp)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {

                items(
                    items = workers,
                    key = { it.id }
                ) { worker ->

                    AttendanceItem(
                        worker = worker,

                        selectedStatus =
                            attendanceMap[worker.id]
                                ?: "Absent",

                        onStatusChange = { status ->

                            attendanceMap[worker.id] =
                                status
                        }
                    )
                }
            }

            Button(
                onClick = {

                    workers.forEach { worker ->

                        attendanceViewModel.markAttendance(
                            workerId = worker.id,
                            date = today,
                            status =
                                attendanceMap[worker.id]
                                    ?: "Absent"
                        )
                    }

                    Toast.makeText(
                        context,
                        "Attendance Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text("Save All Attendance")
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceItem(
    worker: Worker,
    selectedStatus: String,
    onStatusChange: (String) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 12.dp,
                vertical = 6.dp
            ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = worker.name.first()
                            .uppercase(),
                        color = MaterialTheme.colorScheme.onPrimary,
                        style = MaterialTheme.typography.titleMedium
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

                    Text(
                        text = "₹${worker.dailySalary}/day",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                FilterChip(
                    selected = selectedStatus == "Present",
                    onClick = {
                        onStatusChange("Present")
                    },
                    label = {
                        Text("Present")
                    }
                )

                FilterChip(
                    selected = selectedStatus == "Half Day",
                    onClick = {
                        onStatusChange("Half Day")
                    },
                    label = {
                        Text("Half Day")
                    }
                )

                FilterChip(
                    selected = selectedStatus == "Absent",
                    onClick = {
                        onStatusChange("Absent")
                    },
                    label = {
                        Text("Absent")
                    }
                )
            }
        }
    }
}