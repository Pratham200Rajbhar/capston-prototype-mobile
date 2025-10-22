package com.example.attandance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceHistoryScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    // Sample attendance records
    val attendanceRecords = remember {
        listOf(
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-15",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "SES001"
            ),
            AttendanceRecord(
                subjectName = "Database Systems",
                date = "2024-01-15",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "SES002"
            ),
            AttendanceRecord(
                subjectName = "Software Engineering",
                date = "2024-01-15",
                time = "02:00 PM",
                status = AttendanceStatus.LATE,
                sessionId = "SES003"
            ),
            AttendanceRecord(
                subjectName = "Computer Networks",
                date = "2024-01-14",
                time = "04:00 PM",
                status = AttendanceStatus.ABSENT,
                sessionId = "SES004"
            ),
            AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-14",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "SES005"
            ),
            AttendanceRecord(
                subjectName = "Database Systems",
                date = "2024-01-14",
                time = "11:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "SES006"
            )
        )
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
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = "Attendance History",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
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
                            text = "Try changing the filter or check back later",
                            style = MaterialTheme.typography.bodyMedium,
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
