package com.manekelsa.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.manekelsa.app.R
import com.manekelsa.app.data.model.AvailabilityStatus

@Composable
fun WorkerHomeScreen(
    availabilityStatus: AvailabilityStatus,
    onToggleAvailability: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = R.string.available_today),
            style = MaterialTheme.typography.titleLarge
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        val isAvailable = availabilityStatus == AvailabilityStatus.AVAILABLE
        
        Switch(
            checked = isAvailable,
            onCheckedChange = onToggleAvailability,
            modifier = Modifier.size(100.dp) // Large toggle as requested
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = if (isAvailable) "You are VISIBLE to employers" else "You are OFFLINE",
            fontSize = 18.sp,
            color = if (isAvailable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
    }
}
