sealed class Screen(
    val route: String,
    val title: String
) {

    object Dashboard : Screen(
        "dashboard",
        "Home"
    )

    object Workers : Screen(
        "workers",
        "Workers"
    )

    object Attendance : Screen(
        "attendance",
        "Attendance"
    )

    object WorkerDetails : Screen(
        "worker_details/{workerId}",
        "Worker Details"
    ) {

        fun createRoute(
            workerId: Int
        ) = "worker_details/$workerId"
    }
}