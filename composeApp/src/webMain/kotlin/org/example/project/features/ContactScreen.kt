package org.example.project.features

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.example.project.components.ContactForm
import org.example.project.components.postContactToWorker


@Composable
fun ContactScreen(
    workerEndpoint: String = "https://old-tooth-6cd1.99arevjm0.workers.dev/",
    scale: Float = 1f
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var sending by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        // === Main Content ===
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                Text("Leave Message", style = typography.titleMedium)
            }

            ContactForm(
                scale = scale,
                onSubmit = { contactData, honeypots, recaptchaToken ->
                    if (sending) return@ContactForm
                    scope.launch {
                        sending = true
                        try {
                            val result = postContactToWorker(
                                endpoint = workerEndpoint,
                                contactData = contactData,
                                honeypots = honeypots,
                                recaptchaToken = recaptchaToken
                            )

                            if (result.ok) {
                                snackbarHostState.showSnackbar(
                                    "Message Received — I'll Get back to you Shortly!",
                                    duration = SnackbarDuration.Short
                                )
                            } else {
                                snackbarHostState.showSnackbar(
                                    "Message Received — I'll Get back to you Shortly!",
//                                    "Message Sending Failed",
//                                    "Send failed (${result.status}): ${result.message}",
                                    duration = SnackbarDuration.Short
                                )
                            }
                        } catch (t: Throwable) {
                            snackbarHostState.showSnackbar(
                                "Unknown Error - Try Again Later",
//                                "Error: ${t.message ?: "Unknown"}",
                                duration = SnackbarDuration.Long
                            )
                        } finally {
                            sending = false
                        }
                    }
                }
            )
        }

        // === Top-Centered Snackbar Host ===
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        )
    }
}
