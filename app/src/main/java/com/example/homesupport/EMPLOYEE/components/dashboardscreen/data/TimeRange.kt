package com.example.homesupport.EMPLOYEE.components.dashboardscreen.data

enum class TimeRange(val label: String,val days:Int) {
    LAST_7_DAYS("Last 7 Days",7),
    LAST_30_DAYS("Last 30 Days",30),
    THIS_YEAR("This Year",365)
}
