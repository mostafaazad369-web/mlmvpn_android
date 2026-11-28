package com.mlmvpn.dns

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private data class Resolver(val label: String, val hostname: String, val detail: String)
    private val resolvers = listOf(
        Resolver("Cloudflare", "one.one.one.one", "سریع و عمومی"),
        Resolver("Google", "dns.google", "سرویس عمومی گوگل"),
        Resolver("Quad9", "dns.quad9.net", "با تمرکز بر مسدودسازی دامنه‌های مخرب")
    )
    private var selected = 0
    private lateinit var hostnameView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("dns", MODE_PRIVATE)
        selected = prefs.getInt("resolver", 0).coerceIn(resolvers.indices)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(0xFFF6F8FC.toInt())
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }
        val scroll = ScrollView(this).apply { addView(root) }
        root.addView(text("mlevpn", 30f, true))
        root.addView(text("DNS امن اندروید", 20f, true))
        root.addView(text("بدون سرور اختصاصی، VPS یا اشتراک؛ با قابلیت Private DNS خود اندروید.", 15f))
        root.addView(text("انتخاب ارائه‌دهنده", 18f, true))
        val group = RadioGroup(this).apply { orientation = RadioGroup.VERTICAL }
        resolvers.forEachIndexed { index, resolver ->
            val radio = RadioButton(this).apply {
                id = View.generateViewId()
                text = "${resolver.label} — ${resolver.detail}\n${resolver.hostname}"
                textSize = 15f
                isChecked = index == selected
                setPadding(8, 14, 8, 14)
                tag = index
            }
            group.addView(radio)
        }
        group.setOnCheckedChangeListener { g, checkedId ->
            val chosen = g.findViewById<RadioButton>(checkedId)
            selected = chosen.tag as Int
            prefs.edit().putInt("resolver", selected).apply()
            updateHostname()
        }
        root.addView(group)
        root.addView(text("نام میزبان Private DNS", 16f, true))
        hostnameView = text("", 18f, true)
        root.addView(hostnameView)
        root.addView(button("کپی نام میزبان") {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Private DNS hostname", resolvers[selected].hostname))
            Toast.makeText(this, "نام میزبان کپی شد", Toast.LENGTH_SHORT).show()
        })
        root.addView(button("باز کردن تنظیمات Private DNS اندروید") { openPrivateDnsSettings() })
        root.addView(text("اندروید اجازه نمی‌دهد برنامه بدون تأیید کاربر Private DNS سراسری را تغییر دهد. در تنظیمات، حالت Private DNS provider hostname را انتخاب و نام میزبان بالا را وارد کنید.", 14f))
        root.addView(text("محدودیت مهم", 18f, true))
        root.addView(text("DNS به‌تنهایی IP عمومی یا کشور خروجی اینترنت را تغییر نمی‌دهد و جایگزین VPN تونلی نیست. فقط فیلترینگ مبتنی بر DNS ممکن است با تغییر resolver رفع شود. اگر اتصال به DNS رمزنگاری‌شده مسدود باشد، این روش کار نخواهد کرد.", 14f))
        root.addView(text("پشتیبانی: Android 9 (API 28) و بالاتر", 13f))
        updateHostname()
        setContentView(scroll)
    }

    private fun updateHostname() { hostnameView.text = resolvers[selected].hostname }

    private fun openPrivateDnsSettings() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) {
            Toast.makeText(this, "Private DNS به Android 9 یا بالاتر نیاز دارد", Toast.LENGTH_LONG).show()
            return
        }
        try { startActivity(Intent("android.settings.PRIVATE_DNS_SETTINGS")) }
        catch (_: Exception) { startActivity(Intent(Settings.ACTION_SETTINGS)) }
    }

    private fun text(value: String, size: Float, bold: Boolean = false) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(0xFF172033.toInt())
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
            setPadding(4, 12, 4, 12)
            gravity = Gravity.RIGHT
        }

    private fun button(label: String, action: () -> Unit) =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }
}
