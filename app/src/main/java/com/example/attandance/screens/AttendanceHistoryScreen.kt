package com.example.attandance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.components.AttendanceRecord
import com.example.attandance.components.AttendanceRecordCard
import com.example.attandance.components.AttendanceStatus
import com.example.attandance.ui.theme.AttandanceTheme
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceHistoryScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    // Sample attendance records with more dates for Ganpat University
    val allAttendanceRecords = remember {
        listOf(
            // Today's records
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-20",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024001"
            ),
            AttendanceRecord(
                subjectName = "Database Management Systems",
                date = "2024-01-20",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024002"
            ),
            AttendanceRecord(
                subjectName = "Software Engineering",
                date = "2024-01-20",
                time = "02:00 PM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024003"
            ),
            AttendanceRecord(
                subjectName = "Computer Networks",
                date = "2024-01-20",
                time = "04:00 PM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024004"
            ),
            // Yesterday's records
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-19",
                time = "09:00 AM",
                status = AttendanceStatus.LATE,
                sessionId = "GU2024005"
            ),
            AttendanceRecord(
                subjectName = "Database Management Systems",
                date = "2024-01-19",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024006"
            ),
            AttendanceRecord(
                subjectName = "Software Engineering",
                date = "2024-01-19",
                time = "02:00 PM",
                status = AttendanceStatus.ABSENT,
                sessionId = "GU2024007"
            ),
            AttendanceRecord(
                subjectName = "Computer Networks",
                date = "2024-01-19",
                time = "04:00 PM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024008"
            ),
            // Previous week records
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-18",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024009"
            ),
            AttendanceRecord(
                subjectName = "Database Management Systems",
                date = "2024-01-18",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024010"
            ),
            AttendanceRecord(
                subjectName = "Software Engineering",
                date = "2024-01-18",
                time = "02:00 PM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024011"
            ),
            AttendanceRecord(
                subjectName = "Computer Networks",
                date = "2024-01-18",
                time = "04:00 PM",
                status = AttendanceStatus.LATE,
                sessionId = "GU2024012"
            ),
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-17",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024013"
            ),
            AttendanceRecord(
                subjectName = "Database Management Systems",
                date = "2024-01-17",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024014"
            ),
            AttendanceRecord(
                subjectName = "Software Engineering",
                date = "2024-01-17",
                time = "02:00 PM",
                status = AttendanceStatus.PRESENT,
                sessionId = "GU2024015"
            ),
            AttendanceRecord(
                subjectName = "Computer Networks",
                date = "2024-01-17",
                time = "04:00 PM",
                status = AttendanceStatus.ABSENT,
                sessionId = "GU2024016"
            )
        )
    }
    
    // Date selection state
    var selectedDate by remember { mutableStateOf(Date()) }
    var showDatePicker by remember { mutableStateOf(false) }
    
    // Format selected date
    val dateFormatter = SimpleDateFormat("EEEE, MMMM dd, yyyy", Locale.getDefault())
    val dateKeyFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val selectedDateKey = dateKeyFormatter.format(selectedDate)
    
    // Filter records by selected date
    val attendanceRecords = remember(selectedDateKey, allAttendanceRecords) {
        allAttendanceRecords.filter { it.date == selectedDateKey }
    }
    
    var selectedFilter by remember { mutableStateOf("All") }
    val filterOptions = listOf("All", "Present", "Absent", "Late")
    
    val filteredRecords = remember(selectedFilter, attendanceRecords) {
        if (selectedFilter == "All") {
            attendanceRecords
        } else {
            attendanceRecords.filter { 
                it.status.name.equals(selectedFilter, ignoreCase = true) 
            }
        }
    }
    
    // Date navigation functions
    fun navigateToPreviousDay() {
        val calendar = Calendar.getInstance()
        calendar.time = selectedDate
        calendar.add(Calendar.DAY_OF_MONTH, -1)
        selectedDate = calendar.time
    }
    
    fun navigateToNextDay() {
        val calendar = Calendar.getInstance()
        calendar.time = selectedDate
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        selectedDate = calendar.time
    }
    
    fun navigateToToday() {
        selectedDate = Date()
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text(
                            text = "Attendance History",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = dateFormatter.format(selectedDate),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Select Date")
                    }
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Date Navigation Controls
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { navigateToPreviousDay() },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.Default.ChevronLeft,
                            contentDescription = "Previous Day",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = dateFormatter.format(selectedDate),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(
                            onClick = { navigateToToday() },
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Text(
                                text = "Today",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    
                    IconButton(
                        onClick = { navigateToNextDay() },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.Default.ChevronRight,
                            contentDescription = "Next Day",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
            // Filter Chips
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filterOptions) { filter ->
                    FilterChip(
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) },
                        selected = selectedFilter == filter
                    )
                }
            }
            
            // Statistics Cards
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Total Classes
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = attendanceRecords.size.toString(),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Total",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                
                // Present
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = attendanceRecords.count { it.status == AttendanceStatus.PRESENT }.toString(),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "Present",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                
                // Absent
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = attendanceRecords.count { it.status == AttendanceStatus.ABSENT }.toString(),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = "Absent",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
            
            // Attendance Records List
            if (filteredRecords.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "No records",
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No attendance records found",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No classes scheduled for ${dateFormatter.format(selectedDate)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Try selecting a different date or check back later",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(filteredRecords) { record ->
                        AttendanceRecordCard(record = record)
                    }
                }
            }
        }
    }
    
    // Date Picker Dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate.time
        )
        
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            selectedDate = Date(millis)
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AttendanceHistoryScreenPreview() {
    AttandanceTheme {
        AttendanceHistoryScreen(
            onNavigateBack = { },
            onNavigateToProfile = { }
        )
    }
}
