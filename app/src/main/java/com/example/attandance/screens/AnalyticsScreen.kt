package com.example.attandance.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.components.NavigationDrawer
import com.example.attandance.ui.theme.AttandanceTheme
import kotlinx.coroutines.launch

data class AnalyticsCard(
    val title: String,
    val value: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color,
    val trend: String? = null
)

data class SubjectAnalytics(
    val subjectName: String,
    val attendancePercentage: Float,
    val totalClasses: Int,
    val attendedClasses: Int,
    val missedClasses: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToCalendar: () -> Unit = {},
    onNavigateToHelp: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    val analyticsData = remember {
        listOf(
            AnalyticsCard(
                title = "Overall Attendance",
                value = "85%",
                subtitle = "This semester",
                icon = Icons.Default.TrendingUp,
                color = androidx.compose.ui.graphics.Color(0xFF2196F3),
                trend = "+5% from last month"
            ),
            AnalyticsCard(
                title = "Total Classes",
                value = "42",
                subtitle = "This semester",
                icon = Icons.Default.School,
                color = androidx.compose.ui.graphics.Color(0xFF4CAF50)
            ),
            AnalyticsCard(
                title = "Present Days",
                value = "36",
                subtitle = "Out of 42",
                icon = Icons.Default.CheckCircle,
                color = androidx.compose.ui.graphics.Color(0xFF4CAF50)
            ),
            AnalyticsCard(
                title = "Absent Days",
                value = "6",
                subtitle = "This semester",
                icon = Icons.Default.Cancel,
                color = androidx.compose.ui.graphics.Color(0xFFF44336)
            )
        )
    }
    
    val subjectAnalytics = remember {
        listOf(
            SubjectAnalytics(
                subjectName = "Mobile Application Development",
                attendancePercentage = 90f,
                totalClasses = 20,
                attendedClasses = 18,
                missedClasses = 2
            ),
            SubjectAnalytics(
                subjectName = "Database Systems",
                attendancePercentage = 85f,
                totalClasses = 18,
                attendedClasses = 15,
                missedClasses = 3
            ),
            SubjectAnalytics(
                subjectName = "Software Engineering",
                attendancePercentage = 80f,
                totalClasses = 16,
                attendedClasses = 13,
                missedClasses = 3
            ),
            SubjectAnalytics(
                subjectName = "Computer Networks",
                attendancePercentage = 75f,
                totalClasses = 14,
                attendedClasses = 10,
                missedClasses = 4
            )
        )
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
                            text = "Analytics",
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
                        IconButton(onClick = { /* Handle export */ }) {
                            Icon(Icons.Default.Share, contentDescription = "Export")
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
                // Overview Cards
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(analyticsData) { data ->
                            AnalyticsCard(data = data)
                        }
                    }
                }
                
                // Attendance Chart Placeholder
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Attendance Trend",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Placeholder for chart
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.BarChart,
                                        contentDescription = "Chart",
                                        modifier = Modifier.size(48.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Attendance Chart",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "Chart visualization would go here",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
                
                // Subject-wise Analytics
                item {
                    Text(
                        text = "Subject-wise Performance",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                items(subjectAnalytics) { subject ->
                    SubjectAnalyticsCard(subject = subject)
                }
                
                // Insights
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Insights",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            InsightItem(
                                icon = Icons.Default.TrendingUp,
                                text = "Your attendance has improved by 5% this month"
                            )
                            
                            InsightItem(
                                icon = Icons.Default.Schedule,
                                text = "You have a 5-day attendance streak"
                            )
                            
                            InsightItem(
                                icon = Icons.Default.Warning,
                                text = "Computer Networks needs attention (75% attendance)"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AnalyticsCard(data: AnalyticsCard) {
    Card(
        modifier = Modifier.width(160.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = data.icon,
                    contentDescription = data.title,
                    tint = data.color,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = data.title,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = data.value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = data.color
            )
            
            Text(
                text = data.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            if (data.trend != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = data.trend,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SubjectAnalyticsCard(subject: SubjectAnalytics) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = subject.subjectName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = "${subject.attendancePercentage.toInt()}%",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        subject.attendancePercentage >= 90f -> MaterialTheme.colorScheme.secondary
                        subject.attendancePercentage >= 80f -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Progress bar
            LinearProgressIndicator(
                progress = subject.attendancePercentage / 100f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = when {
                    subject.attendancePercentage >= 90f -> MaterialTheme.colorScheme.secondary
                    subject.attendancePercentage >= 80f -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.error
                }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatItem(
                    label = "Attended",
                    value = subject.attendedClasses.toString(),
                    color = MaterialTheme.colorScheme.secondary
                )
                StatItem(
                    label = "Missed",
                    value = subject.missedClasses.toString(),
                    color = MaterialTheme.colorScheme.error
                )
                StatItem(
                    label = "Total",
                    value = subject.totalClasses.toString(),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun InsightItem(
    icon: ImageVector,
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Insight",
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AnalyticsScreenPreview() {
    AttandanceTheme {
        AnalyticsScreen(
            onNavigateBack = { },
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { }
        )
    }
}
