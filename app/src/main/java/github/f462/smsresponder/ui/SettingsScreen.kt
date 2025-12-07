package github.f462.smsresponder.ui

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.preference.PreferenceManager

@Composable
fun SettingsScreen(context: Context = androidx.compose.ui.platform.LocalContext.current) {

    val prefs = PreferenceManager.getDefaultSharedPreferences(context)

    var sender by remember { mutableStateOf(prefs.getString("sender_number", "") ?: "") }
    var expected by remember { mutableStateOf(prefs.getString("expected_text", "") ?: "") }
    var reply by remember { mutableStateOf(prefs.getString("reply_text", "") ?: "") }

    fun save() {
        prefs.edit()
            .putString("sender_number", sender)
            .putString("expected_text", expected)
            .putString("reply_text", reply)
            .apply()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = sender,
            onValueChange = { sender = it },
            label = { Text("Sender’s number to match") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = expected,
            onValueChange = { expected = it },
            label = { Text("Expected incoming SMS text") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = reply,
            onValueChange = { reply = it },
            label = { Text("Auto-reply message") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(onClick = { save() }, modifier = Modifier.fillMaxWidth()) {
            Text("Save")
        }
    }
}
