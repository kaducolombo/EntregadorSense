package com.entregadorsense
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
class DeliveryNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val pkg = sbn.packageName ?: return
        if (!isDeliveryApp(pkg)) return
        val notif = sbn.notification
        val extras = notif.extras
        val text = extras.getCharSequence("android.text")?.toString() ?: extras.getCharSequence("android.title")?.toString()
        if (text != null) {
            Log.d("EntregadorSense", "Notificação detectada de $pkg: $text")
            // Aqui só demonstramos a detecção. O parser real deve ser adaptado
            // para extrair valor e endereços. Envie exemplos reais e eu ajusto.
        }
    }
    private fun isDeliveryApp(pkg: String): Boolean {
        val known = listOf("br.com.ifood", "com.rappi", "com.iw", "com.delivery")
        return known.any { pkg.contains(it) }
    }
}
