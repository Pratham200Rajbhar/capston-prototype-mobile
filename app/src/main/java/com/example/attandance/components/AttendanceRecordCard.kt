package com.example.attandance.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.attandance.ui.theme.AttandanceTheme

data class AttendanceRecord(
    val subjectName: String,
    val date: String,
    val time: String,
    val status: AttendanceStatus,
    val sessionId: String
)

enum class AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE
}

@Composable
fun AttendanceRecordCard(
    record: AttendanceRecord,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Status Icon
            Icon(
                imageVector = getStatusIcon(record.status),
                contentDescription = record.status.name,
                tint = getStatusColor(record.status),
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = record.subjectName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Date",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${record.date} at ${record.time}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            // Status Badge
            Surface(
                color = getStatusColor(record.status).copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = record.status.name,
                    style = MaterialTheme.typography.labelMedium,
                    color = getStatusColor(record.status),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun getStatusIcon(status: AttendanceStatus): ImageVector {
    return when (status) {
        AttendanceStatus.PRESENT -> Icons.Default.CheckCircle
        AttendanceStatus.ABSENT -> Icons.Default.Warning
        AttendanceStatus.LATE -> Icons.Default.Schedule
    }
}

@Composable
private fun getStatusColor(status: AttendanceStatus): Color {
    return when (status) {
        AttendanceStatus.PRESENT -> MaterialTheme.colorScheme.primary
        AttendanceStatus.ABSENT -> MaterialTheme.colorScheme.error
        AttendanceStatus.LATE -> MaterialTheme.colorScheme.tertiary
    }
}

@Preview(showBackground = true)
@Composable
fun AttendanceRecordCardPreview() {
    AttandanceTheme {
        AttendanceRecordCard(
            record = AttendanceRecord(
                subjectName = "Mobile Application Development",
                date = "2024-01-15",
                time = "09:00 AM",
                status = AttendanceStatus.PRESENT,
                sessionId = "SES001"
            )
        )
    }
}
