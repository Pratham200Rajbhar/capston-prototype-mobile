package com.example.attandance.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.components.NavigationDrawer
import com.example.attandance.ui.theme.AttandanceTheme
import kotlinx.coroutines.launch

data class FAQItem(
    val question: String,
    val answer: String,
    val isExpanded: Boolean = false
)

data class ContactOption(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpSupportScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    onNavigateToCalendar: () -> Unit = {},
    onNavigateToAnalytics: () -> Unit = {},
    onNavigateToAbout: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    var expandedFAQ by remember { mutableStateOf(-1) }
    
    val faqItems = remember {
        listOf(
            FAQItem(
                question = "How do I mark my attendance?",
                answer = "To mark your attendance, go to Today's Classes, select the class you want to mark attendance for, and follow the on-screen instructions. You'll need to capture your face and provide audio confirmation."
            ),
            FAQItem(
                question = "What if I can't mark attendance?",
                answer = "If you're having trouble marking attendance, make sure you have a stable internet connection, good lighting for face capture, and microphone permissions enabled. Contact support if the issue persists."
            ),
            FAQItem(
                question = "How can I view my attendance history?",
                answer = "You can view your attendance history by going to the Attendance History section from the main menu. You can filter by date, subject, or attendance status."
            ),
            FAQItem(
                question = "Can I export my attendance data?",
                answer = "Yes, you can export your attendance data from the Analytics screen. Look for the export/share button in the top-right corner of the Analytics page."
            ),
            FAQItem(
                question = "What should I do if my attendance is marked incorrectly?",
                answer = "If you believe your attendance was marked incorrectly, contact your instructor or the administration office immediately. They can help resolve the issue."
            ),
            FAQItem(
                question = "How do I update my profile information?",
                answer = "Go to your Profile section and tap on 'Edit Profile'. You can update your personal information, contact details, and academic information from there."
            )
        )
    }
    
    val contactOptions = remember {
        listOf(
            ContactOption(
                title = "Email Support",
                subtitle = "support@university.edu",
                icon = Icons.Default.Email,
                onClick = { /* Handle email */ }
            ),
            ContactOption(
                title = "Phone Support",
                subtitle = "+1 (555) 123-4567",
                icon = Icons.Default.Phone,
                onClick = { /* Handle phone */ }
            ),
            ContactOption(
                title = "Live Chat",
                subtitle = "Available 9 AM - 5 PM",
                icon = Icons.Default.Chat,
                onClick = { /* Handle chat */ }
            ),
            ContactOption(
                title = "Visit Office",
                subtitle = "Student Services Building",
                icon = Icons.Default.LocationOn,
                onClick = { /* Handle location */ }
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
                    onNavigateToAnalytics()
                },
                onNavigateToHelp = {
                    scope.launch { drawerState.close() }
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
                            text = "Help & Support",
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
                // Welcome Card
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
                                text = "Need Help?",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "We're here to help you with any questions or issues you might have with the Attendance App.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
                
                // Quick Actions
                item {
                    Text(
                        text = "Quick Actions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { /* Handle report bug */ },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.BugReport,
                                contentDescription = "Report Bug",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Report Bug")
                        }
                        
                        OutlinedButton(
                            onClick = { /* Handle feature request */ },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = "Feature Request",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Request Feature")
                        }
                    }
                }
                
                // FAQ Section
                item {
                    Text(
                        text = "Frequently Asked Questions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                items(faqItems.size) { index ->
                    val faq = faqItems[index]
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { 
                                        expandedFAQ = if (expandedFAQ == index) -1 else index 
                                    }
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = faq.question,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = if (expandedFAQ == index) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = if (expandedFAQ == index) "Collapse" else "Expand"
                                )
                            }
                            
                            if (expandedFAQ == index) {
                                Divider()
                                Text(
                                    text = faq.answer,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
                
                // Contact Options
                item {
                    Text(
                        text = "Contact Us",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                items(contactOptions) { contact ->
                    ContactOptionCard(contact = contact)
                }
                
                // Additional Resources
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Additional Resources",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            ResourceItem(
                                title = "User Manual",
                                description = "Complete guide to using the app",
                                onClick = { /* Handle manual */ }
                            )
                            
                            ResourceItem(
                                title = "Video Tutorials",
                                description = "Step-by-step video guides",
                                onClick = { /* Handle tutorials */ }
                            )
                            
                            ResourceItem(
                                title = "System Requirements",
                                description = "Check if your device is compatible",
                                onClick = { /* Handle requirements */ }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactOptionCard(contact: ContactOption) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = contact.onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = contact.icon,
                        contentDescription = contact.title,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = contact.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = contact.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ResourceItem(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Description,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
            )
        }
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Navigate",
            tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.6f),
            modifier = Modifier.size(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HelpSupportScreenPreview() {
    AttandanceTheme {
        HelpSupportScreen(
            onNavigateBack = { },
            onNavigateToProfile = { },
            onNavigateToHistory = { },
            onNavigateToSettings = { }
        )
    }
}
