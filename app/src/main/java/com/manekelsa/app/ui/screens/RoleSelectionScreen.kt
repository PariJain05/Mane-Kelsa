package com.manekelsa.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.manekelsa.app.R
import com.manekelsa.app.data.model.Role

@Composable
fun RoleSelectionScreen(
    onRoleSelected: (Role) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = R.string.select_role),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = { onRoleSelected(Role.WORKER) },
            modifier = Modifier.fillMaxWidth().height(80.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text(
                text = stringResource(id = R.string.role_worker),
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onRoleSelected(Role.EMPLOYER) },
            modifier = Modifier.fillMaxWidth().height(80.dp)
        ) {
            Text(
                text = stringResource(id = R.string.role_employer),
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
