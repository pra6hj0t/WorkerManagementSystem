package com.example.workermanagementapp.ui.screens


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.workermanagementapp.navigation.BottomNavItem
import com.example.workermanagementapp.viewmodel.AdvanceViewModel
import com.example.workermanagementapp.viewmodel.AttendanceViewModel
import com.example.workermanagementapp.viewmodel.WorkerViewModel

@Composable
fun MainScreen(
    workerViewModel: WorkerViewModel,
    attendanceViewModel: AttendanceViewModel,
    advanceViewModel: AdvanceViewModel
) {

    val navController = rememberNavController()

    val items = listOf(

        BottomNavItem(
            route = Screen.Dashboard.route,
            title = "Home",
            icon = Icons.Default.Home
        ),

        BottomNavItem(
            route = Screen.Workers.route,
            title = "Workers",
            icon = Icons.Default.People
        ),

        BottomNavItem(
            route = Screen.Attendance.route,
            title = "Attendance",
            icon = Icons.Default.DateRange
        )
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                val currentRoute =
                    navController.currentBackStackEntry
                        ?.destination
                        ?.route

                items.forEach { item ->

                    NavigationBarItem(

                        selected =
                            currentRoute == item.route,

                        onClick = {

                            navController.navigate(
                                item.route
                            )
                        },

                        icon = {

                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },

                        label = {
                            Text(item.title)
                        }
                    )
                }
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route
        ) {

            composable(
                Screen.Dashboard.route
            ) {

                DashboardScreen(
                    workerViewModel = workerViewModel,
                    attendanceViewModel = attendanceViewModel
                )
            }

            composable(
                Screen.Workers.route
            ) {

                WorkerListScreen(
                    viewModel = workerViewModel,
                    navController = navController
                )
            }

            composable(
                Screen.Attendance.route
            ) {

                AttendanceScreen(
                    workerViewModel = workerViewModel,
                    attendanceViewModel = attendanceViewModel
                )
            }

            composable(
                route = Screen.WorkerDetails.route
            ) {

                val workerId =
                    it.arguments
                        ?.getString("workerId")
                        ?.toIntOrNull()
                        ?: return@composable

                WorkerDetailsScreen(
                    workerId = workerId,
                    workerViewModel = workerViewModel,
                    attendanceViewModel = attendanceViewModel,
                    advanceViewModel = advanceViewModel

                )
            }
        }
    }
}