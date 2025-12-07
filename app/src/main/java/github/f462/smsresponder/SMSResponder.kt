package github.f462.smsresponder

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.telephony.SmsManager
import androidx.core.app.ActivityCompat

object SmsResponder {
    fun sendAutoReply(context: Context, number: String, text: String) {

        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS)
            != PackageManager.PERMISSION_GRANTED
        ) return

        val sms = SmsManager.getDefault()
        sms.sendTextMessage(number, null, text, null, null)

        Notifier.showNotification(
            context,
            "Auto-reply sent",
            "Replied to $number"
        )
    }
}
