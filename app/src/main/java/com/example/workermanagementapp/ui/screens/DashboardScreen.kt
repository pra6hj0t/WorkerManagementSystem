package com.example.workermanagementapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.workermanagementapp.viewmodel.AttendanceViewModel
import com.example.workermanagementapp.viewmodel.WorkerViewModel
import java.time.LocalDate

@Composable
fun DashboardScreen(
    workerViewModel: WorkerViewModel,
    attendanceViewModel: AttendanceViewModel
) {

    val workers by workerViewModel.workers.collectAsState()

    val today = LocalDate.now().toString()

    val todayAttendance by attendanceViewModel
        .getAttendanceByDate(today)
        .collectAsState(initial = emptyList())

    val presentCount = todayAttendance.count {
        it.status == "Present"
    }

    val halfDayCount = todayAttendance.count {
        it.status == "Half Day"
    }

    val absentCount = todayAttendance.count {
        it.status == "Absent"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "👋 Welcome",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Manage your workers easily",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.primaryContainer
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "👷 Total Workers"
                )

                Text(
                    text = workers.size.toString(),
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.secondaryContainer
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "📅 Today's Attendance"
                )

                Text(
                    text = "✅ Present : $presentCount"
                )

                Text(
                    text = "🟡 Half Day : $halfDayCount"
                )

                Text(
                    text = "❌ Absent : $absentCount"
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.tertiaryContainer
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "📋 Worker Records"
                )

                Text(
                    text = "${workers.size} Workers Registered",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}