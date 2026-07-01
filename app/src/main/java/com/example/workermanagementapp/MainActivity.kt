package com.example.workermanagementapp


import com.example.workermanagementapp.data.repository.AdvanceRepository
import com.example.workermanagementapp.viewmodel.AdvanceViewModel
import com.example.workermanagementapp.viewmodel.AdvanceViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.workermanagementapp.data.local.database.DatabaseProvider
import com.example.workermanagementapp.data.repository.AttendanceRepository
import com.example.workermanagementapp.data.repository.WorkerRepository
import com.example.workermanagementapp.ui.screens.AttendanceScreen
import com.example.workermanagementapp.ui.screens.DashboardScreen
import com.example.workermanagementapp.ui.screens.MainScreen
import com.example.workermanagementapp.ui.screens.WorkerListScreen
import com.example.workermanagementapp.ui.theme.WorkerManagementAppTheme
import com.example.workermanagementapp.viewmodel.AttendanceViewModel
import com.example.workermanagementapp.viewmodel.AttendanceViewModelFactory
import com.example.workermanagementapp.viewmodel.WorkerViewModel
import com.example.workermanagementapp.viewmodel.WorkerViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var workerViewModel: WorkerViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = DatabaseProvider.getDatabase(this)

        val repository = WorkerRepository(
            database.workerDao()
        )

        val attendanceRepository = AttendanceRepository(
            database.attendanceDao()
        )

        val advanceRepository = AdvanceRepository(
            database.advanceDao()
        )

        workerViewModel = ViewModelProvider(
            this,
            WorkerViewModelFactory(repository)
        )[WorkerViewModel::class.java]

        val attendanceViewModel: AttendanceViewModel = ViewModelProvider(
            this,
            AttendanceViewModelFactory(attendanceRepository)
        )[AttendanceViewModel::class.java]

        val advanceViewModel: AdvanceViewModel =
            ViewModelProvider(
                this,
                AdvanceViewModelFactory(
                    advanceRepository
                )
            )[AdvanceViewModel::class.java]

        setContent {
//            WorkerManagementAppTheme {
//                WorkerListScreen(workerViewModel)
//            }

//            AttendanceScreen(
//                workerViewModel = workerViewModel,
//                attendanceViewModel = attendanceViewModel
////            )
//            DashboardScreen(
//                workerViewModel = workerViewModel
//            )
            MainScreen(
                workerViewModel = workerViewModel,
                attendanceViewModel = attendanceViewModel,
                advanceViewModel = advanceViewModel
            )
        }
    }
}

