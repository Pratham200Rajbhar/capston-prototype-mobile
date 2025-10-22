package com.example.attandance.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.components.NavigationDrawer
import com.example.attandance.ui.theme.AttandanceTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class CalendarDay(
    val date: Int,
    val isCurrentMonth: Boolean,
    val isToday: Boolean,
    val hasAttendance: Boolean,
    val attendanceStatus: AttendanceStatus? = null
)

enum class AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToAnalytics: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    var selectedDate by remember { mutableStateOf(Date()) }
    var currentMonth by remember { mutableStateOf(Calendar.getInstance()) }
    
    val calendar = remember(currentMonth) {
        generateCalendarDays(currentMonth)
    }
    
    val selectedDateEvents = remember(selectedDate) {
        getEventsForDate(selectedDate)
    }
    
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawer(
                userName = "John Doe",
                userEmail = "john.doe@university.edu",
                onNavigateToProfile = {
                    scope.launch { drawerState.close() }
                    onNavigateToProfile()
                },
                onNavigateToHistory = {
                    scope.launch { drawerState.close() }
                    onNavigateToHistory()
                },
                onNavigateToSettings = {
                    scope.launch { drawerState.close() }
                    onNavigateToSettings()
                },
                onNavigateToDashboard = {
                    scope.launch { drawerState.close() }
                    onNavigateToDashboard()
                },
                onNavigateToNotifications = {
                    scope.launch { drawerState.close() }
                    onNavigateToNotifications()
                },
                onNavigateToCalendar = {
                    scope.launch { drawerState.close() }
                },
                onNavigateToAnalytics = {
                    scope.launch { drawerState.close() }
                    onNavigateToAnalytics()
                },
                onNavigateToHelp = {
                    scope.launch { drawerState.close() }
                    onNavigateToHelp()
                },
                onNavigateToAbout = {
                    scope.launch { drawerState.close() }
                    onNavigateToAbout()
                },
                onLogout = {
                    scope.launch { drawerState.close() }
                    onLogout()
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { 
                        Text(
                            text = "Calendar",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Handle today */ }) {
                            Icon(Icons.Default.Today, contentDescription = "Today")
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Month Navigation
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                currentMonth.add(Calendar.MONTH, -1)
                            }
                        ) {
                            Icon(Icons.Default.ChevronLeft, contentDescription = "Previous month")
                        }
                        
                        Text(
                            text = SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(currentMonth.time),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        
                        IconButton(
                            onClick = {
                                currentMonth.add(Calendar.MONTH, 1)
                            }
                        ) {
                            Icon(Icons.Default.ChevronRight, contentDescription = "Next month")
                        }
                    }
                }
                
                // Calendar Grid
                item {
                    CalendarGrid(
                        calendar = calendar,
                        selectedDate = selectedDate,
                        onDateClick = { date ->
                            selectedDate = date
                        }
                    )
                }
                
                // Selected Date Events
                item {
                    Text(
                        text = "Events for ${SimpleDateFormat("EEEE, MMMM dd", Locale.getDefault()).format(selectedDate)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                items(selectedDateEvents) { event ->
                    EventCard(event = event)
                }
            }
        }
    }
}

@Composable
private fun CalendarGrid(
    calendar: List<CalendarDay>,
    selectedDate: Date,
    onDateClick: (Date) -> Unit
) {
    val dayNames = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Day names header
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            dayNames.forEach { dayName ->
                Text(
                    text = dayName,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 8.dp)
                )
            }
        }
        
        // Calendar days
        calendar.chunked(7).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                week.forEach { day ->
                    CalendarDay(
                        day = day,
                        isSelected = false, // You can implement date selection logic
                        onClick = { /* Handle day click */ }
                    )
                }
            }
        }
    }
}

@Composable
private fun CalendarDay(
    day: CalendarDay,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        day.isToday -> MaterialTheme.colorScheme.primary
        isSelected -> MaterialTheme.colorScheme.primaryContainer
        !day.isCurrentMonth -> MaterialTheme.colorScheme.surfaceVariant
        else -> Color.Transparent
    }
    
    val textColor = when {
        day.isToday -> MaterialTheme.colorScheme.onPrimary
        isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
        !day.isCurrentMonth -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        else -> MaterialTheme.colorScheme.onSurface
    }
    
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = day.date.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = textColor,
                fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Normal
            )
            
            if (day.hasAttendance) {
                Spacer(modifier = Modifier.height(2.dp))
                Surface(
                    modifier = Modifier.size(6.dp),
                    shape = CircleShape,
                    color = when (day.attendanceStatus) {
                        AttendanceStatus.PRESENT -> MaterialTheme.colorScheme.secondary
                        AttendanceStatus.ABSENT -> MaterialTheme.colorScheme.error
                        AttendanceStatus.LATE -> MaterialTheme.colorScheme.tertiary
                        null -> MaterialTheme.colorScheme.outline
                    }
                ) {}
            }
        }
    }
}

@Composable
private fun EventCard(event: CalendarEvent) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                color = event.color.copy(alpha = 0.1f)
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = event.icon,
                        contentDescription = event.title,
                        tint = event.color,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = event.time,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = event.location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            if (event.hasAttendance) {
                Surface(
                    color = when (event.attendanceStatus) {
                        AttendanceStatus.PRESENT -> MaterialTheme.colorScheme.secondaryContainer
                        AttendanceStatus.ABSENT -> MaterialTheme.colorScheme.errorContainer
                        AttendanceStatus.LATE -> MaterialTheme.colorScheme.tertiaryContainer
                        null -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = event.attendanceStatus?.name ?: "Unknown",
                        style = MaterialTheme.typography.labelSmall,
                        color = when (event.attendanceStatus) {
                            AttendanceStatus.PRESENT -> MaterialTheme.colorScheme.onSecondaryContainer
                            AttendanceStatus.ABSENT -> MaterialTheme.colorScheme.onErrorContainer
                            AttendanceStatus.LATE -> MaterialTheme.colorScheme.onTertiaryContainer
                            null -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

// Helper functions
private fun generateCalendarDays(calendar: Calendar): List<CalendarDay> {
    val days = mutableListOf<CalendarDay>()
    val today = Calendar.getInstance()
    
    // Set to first day of month
    calendar.set(Calendar.DAY_OF_MONTH, 1)
    val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
    
    // Add empty days for previous month
    repeat(firstDayOfWeek - 1) {
        days.add(CalendarDay(
            date = 0,
            isCurrentMonth = false,
            isToday = false,
            hasAttendance = false
        ))
    }
    
    // Add days of current month
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    repeat(daysInMonth) { day ->
        val isToday = calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                calendar.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
                day + 1 == today.get(Calendar.DAY_OF_MONTH)
        
        days.add(CalendarDay(
            date = day + 1,
            isCurrentMonth = true,
            isToday = isToday,
            hasAttendance = (day + 1) % 3 == 0, // Sample data
            attendanceStatus = if ((day + 1) % 3 == 0) {
                when ((day + 1) % 4) {
                    0 -> AttendanceStatus.ABSENT
                    1 -> AttendanceStatus.LATE
                    else -> AttendanceStatus.PRESENT
                }
            } else null
        ))
    }
    
    return days
}

private fun getEventsForDate(date: Date): List<CalendarEvent> {
    // Sample events
    return listOf(
        CalendarEvent(
            title = "Mobile Application Development",
            time = "09:00 AM - 10:30 AM",
            location = "Lab 101",
            icon = Icons.Default.School,
            color = androidx.compose.ui.graphics.Color(0xFF2196F3),
            hasAttendance = true,
            attendanceStatus = AttendanceStatus.PRESENT
        ),
        CalendarEvent(
            title = "Database Systems",
            time = "11:00 AM - 12:30 PM",
            location = "Room 205",
            icon = Icons.Default.School,
            color = androidx.compose.ui.graphics.Color(0xFF4CAF50),
            hasAttendance = true,
            attendanceStatus = AttendanceStatus.LATE
        )
    )
}

data class CalendarEvent(
    val title: String,
    val time: String,
    val location: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color,
    val hasAttendance: Boolean,
    val attendanceStatus: AttendanceStatus?
)

@Preview(showBackground = true)
@Composable
fun CalendarScreenPreview() {
    AttandanceTheme {
        CalendarScreen(
            onNavigateBack = { },
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { }
        )
    }
}
