package github.f462.smsresponder

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

object Notifier {

    private var nextId = 1  // simple auto-increment so each notification is unique

    fun showNotification(context: Context, title: String, text: String) {

        val builder = NotificationCompat.Builder(context, NotificationHelper.getChannelId())
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        val mgr = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        mgr.notify(nextId++, builder.build())
    }
}
