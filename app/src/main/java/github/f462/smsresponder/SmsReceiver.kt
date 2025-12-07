package github.f462.smsresponder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.telephony.SmsMessage
import androidx.preference.PreferenceManager

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {

        val extras: Bundle? = intent.extras
        if (extras == null) return

        val pdus = extras.get("pdus") as? Array<*> ?: return

        val prefs = PreferenceManager.getDefaultSharedPreferences(context)

        val enabled = prefs.getBoolean("enabled", true)
        if (!enabled) {
            return
        }

        val expectedSender = prefs.getString("sender_number", "")
        val expectedMsg = prefs.getString("expected_text", "")
        val replyMsg = prefs.getString("reply_text", "")

        for (pdu in pdus) {
            val sms = SmsMessage.createFromPdu(pdu as ByteArray)
            val sender = sms.originatingAddress ?: ""
            val messageBody = sms.messageBody ?: ""

            if (sender == expectedSender && messageBody.contains(expectedMsg ?: "")) {
                SmsResponder.sendAutoReply(context, sender, replyMsg ?: "")
            }
        }
    }
}
