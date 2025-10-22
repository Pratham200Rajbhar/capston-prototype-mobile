package com.example.attandance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.components.NavigationDrawer
import com.example.attandance.ui.theme.AttandanceTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class Notification(
    val id: String,
    val title: String,
    val message: String,
    val time: String,
    val type: NotificationType,
    val isRead: Boolean = false
)

enum class NotificationType {
    ATTENDANCE_REMINDER,
    CLASS_STARTING,
    ATTENDANCE_MARKED,
    SYSTEM_UPDATE,
    GENERAL
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToCalendar: () -> Unit = {},
    onNavigateToAnalytics: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    var notifications by remember {
        mutableStateOf(
            listOf(
                Notification(
                    id = "1",
                    title = "Class Starting Soon",
                    message = "Mobile Application Development class starts in 15 minutes",
                    time = "08:45 AM",
                    type = NotificationType.CLASS_STARTING,
                    isRead = false
                ),
                Notification(
                    id = "2",
                    title = "Attendance Marked",
                    message = "Your attendance for Database Systems has been recorded",
                    time = "11:30 AM",
                    type = NotificationType.ATTENDANCE_MARKED,
                    isRead = true
                ),
                Notification(
                    id = "3",
                    title = "Reminder",
                    message = "Don't forget to mark attendance for Software Engineering",
                    time = "01:45 PM",
                    type = NotificationType.ATTENDANCE_REMINDER,
                    isRead = false
                ),
                Notification(
                    id = "4",
                    title = "System Update",
                    message = "App has been updated with new features",
                    time = "Yesterday",
                    type = NotificationType.SYSTEM_UPDATE,
                    isRead = true
                ),
                Notification(
                    id = "5",
                    title = "Welcome!",
                    message = "Welcome to the Attendance App. Start marking your attendance today!",
                    time = "2 days ago",
                    type = NotificationType.GENERAL,
                    isRead = true
                )
            )
        )
    }
    
    val unreadCount = remember(notifications) {
        notifications.count { !it.isRead }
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
                        Text(
                            text = "Notifications",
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
                        if (unreadCount > 0) {
                            Badge(
                                modifier = Modifier.padding(end = 8.dp)
                            ) {
                                Text(
                                    text = unreadCount.toString(),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                        IconButton(onClick = { /* Mark all as read */ }) {
                            Icon(Icons.Default.DoneAll, contentDescription = "Mark all as read")
                        }
                    }
                )
            }
        ) { paddingValues ->
            if (notifications.isEmpty()) {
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
                            imageVector = Icons.Default.NotificationsOff,
                            contentDescription = "No notifications",
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No notifications",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "You're all caught up!",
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
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(notifications) { notification ->
                        NotificationCard(
                            notification = notification,
                            onMarkAsRead = {
                                notifications = notifications.map { 
                                    if (it.id == notification.id) it.copy(isRead = true) else it 
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NotificationCard(
    notification: Notification,
    onMarkAsRead: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (notification.isRead) 1.dp else 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (notification.isRead) 
                MaterialTheme.colorScheme.surface 
            else 
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
        ),
        onClick = {
            if (!notification.isRead) {
                onMarkAsRead()
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Notification Icon
            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                color = getNotificationColor(notification.type).copy(alpha = 0.1f)
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = getNotificationIcon(notification.type),
                        contentDescription = notification.type.name,
                        tint = getNotificationColor(notification.type),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Notification Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = notification.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (notification.isRead) FontWeight.Normal else FontWeight.Bold
                    )
                    
                    if (!notification.isRead) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            modifier = Modifier.size(8.dp),
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary
                        ) {}
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = notification.message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = notification.time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
private fun getNotificationIcon(type: NotificationType): ImageVector {
    return when (type) {
        NotificationType.ATTENDANCE_REMINDER -> Icons.Default.Schedule
        NotificationType.CLASS_STARTING -> Icons.Default.School
        NotificationType.ATTENDANCE_MARKED -> Icons.Default.CheckCircle
        NotificationType.SYSTEM_UPDATE -> Icons.Default.Update
        NotificationType.GENERAL -> Icons.Default.Info
    }
}

@Composable
private fun getNotificationColor(type: NotificationType): Color {
    return when (type) {
        NotificationType.ATTENDANCE_REMINDER -> MaterialTheme.colorScheme.tertiary
        NotificationType.CLASS_STARTING -> MaterialTheme.colorScheme.primary
        NotificationType.ATTENDANCE_MARKED -> MaterialTheme.colorScheme.secondary
        NotificationType.SYSTEM_UPDATE -> MaterialTheme.colorScheme.primary
        NotificationType.GENERAL -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenPreview() {
    AttandanceTheme {
        NotificationsScreen(
            onNavigateBack = { },
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { }
        )
    }
}
