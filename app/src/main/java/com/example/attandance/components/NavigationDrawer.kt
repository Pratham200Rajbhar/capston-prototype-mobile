package com.example.attandance.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.ui.theme.AttandanceTheme

data class DrawerItem(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@Composable
fun NavigationDrawer(
    userName: String,
    userEmail: String,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToCalendar: () -> Unit = {},
    onNavigateToAnalytics: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(
        modifier = modifier.width(280.dp)
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Attendance App",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // User Info
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.take(1).uppercase(),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = userName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = userEmail,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        
        Divider()
        
        // Navigation Items
        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(getDrawerItems(
                onNavigateToProfile = onNavigateToProfile,
                onNavigateToHistory = onNavigateToHistory,
                onNavigateToSettings = onNavigateToSettings,
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToNotifications = onNavigateToNotifications,
                onNavigateToCalendar = onNavigateToCalendar,
                onNavigateToAnalytics = onNavigateToAnalytics,
                onNavigateToHelp = onNavigateToHelp,
                onNavigateToAbout = onNavigateToAbout,
                onLogout = onLogout
            )) { item ->
                NavigationDrawerItem(
                    label = { Text(item.title) },
                    selected = false,
                    onClick = item.onClick,
                    icon = { Icon(item.icon, contentDescription = item.title) },
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }
    }
}

private fun getDrawerItems(
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToCalendar: () -> Unit,
    onNavigateToAnalytics: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onLogout: () -> Unit
): List<DrawerItem> {
    return listOf(
        DrawerItem("Dashboard", Icons.Default.Dashboard, onNavigateToDashboard),
        DrawerItem("Today's Classes", Icons.Default.School, {}),
        DrawerItem("Attendance History", Icons.Default.History, onNavigateToHistory),
        DrawerItem("Calendar", Icons.Default.CalendarMonth, onNavigateToCalendar),
        DrawerItem("Analytics", Icons.Default.Analytics, onNavigateToAnalytics),
        DrawerItem("Notifications", Icons.Default.Notifications, onNavigateToNotifications),
        DrawerItem("Profile", Icons.Default.Person, onNavigateToProfile),
        DrawerItem("Settings", Icons.Default.Settings, onNavigateToSettings),
        DrawerItem("Help & Support", Icons.Default.Help, onNavigateToHelp),
        DrawerItem("About", Icons.Default.Info, onNavigateToAbout),
        DrawerItem("Logout", Icons.Default.Logout, onLogout)
    )
}

@Preview(showBackground = true)
@Composable
fun NavigationDrawerPreview() {
    AttandanceTheme {
        NavigationDrawer(
            userName = "John Doe",
            userEmail = "john.doe@university.edu",
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { },
            onLogout = { }
        )
    }
}
