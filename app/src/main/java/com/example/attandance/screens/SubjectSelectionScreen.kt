package com.example.attandance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.attandance.components.NavigationDrawer
import com.example.attandance.components.SubjectCard
import com.example.attandance.ui.theme.AttandanceTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class Subject(
    val id: String,
    val name: String,
    val time: String,
    val room: String,
    val instructor: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectSelectionScreen(
    onNavigateToAttendance: (String) -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToCalendar: () -> Unit = {},
    onNavigateToAnalytics: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    // Sample data for today's subjects
    val todaySubjects = remember {
        listOf(
            Subject("1", "Mobile Application Development", "09:00 AM", "Lab 101", "Dr. Smith"),
            Subject("2", "Database Systems", "11:00 AM", "Room 205", "Prof. Johnson"),
            Subject("3", "Software Engineering", "02:00 PM", "Room 301", "Dr. Brown"),
            Subject("4", "Computer Networks", "04:00 PM", "Lab 102", "Prof. Davis")
        )
    }
    
    val currentDate = remember {
        SimpleDateFormat("EEEE, MMMM dd, yyyy", Locale.getDefault()).format(Date())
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
                    onNavigateToCalendar()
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
                        Column {
                            Text(
                                text = "Today's Classes",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = currentDate,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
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
                        IconButton(onClick = { /* Handle refresh */ }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                        }
                    }
                )
            }
        ) { paddingValues ->
        if (todaySubjects.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "No classes",
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No classes today",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Enjoy your free time!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(todaySubjects) { subject ->
                    SubjectCard(
                        subjectName = subject.name,
                        time = subject.time,
                        room = subject.room,
                        onClick = { onNavigateToAttendance(subject.id) }
                    )
                }
            }
        }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SubjectSelectionScreenPreview() {
    AttandanceTheme {
        SubjectSelectionScreen(
            onNavigateToAttendance = { },
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { }
        )
    }
}
