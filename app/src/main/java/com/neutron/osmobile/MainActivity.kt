package com.neutron.osmobile

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val termuxPackage = "com.termux"
    private val x11Package = "com.termux.x11"
    private val scriptDir = "/data/data/com.termux/files/home/.neutron-control"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12, 12, 16)
        window.navigationBarColor = Color.rgb(12, 12, 16)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(13, 13, 18))
        }
        fun label(value: String, size: Float, color: Int) = TextView(this).apply {
            text = value; textSize = size; setTextColor(color); gravity = Gravity.CENTER
        }
        root.addView(label("NEUTRON OS", 30f, Color.rgb(240, 35, 55)))
        root.addView(label("ANDROID DESKTOP CONTROLLER", 12f, Color.LTGRAY))
        val info = label("تحكم بسطح Debian XFCE عبر Termux و Termux:X11", 15f, Color.WHITE)
        info.setPadding(0, 22, 0, 20); root.addView(info)
        addButton(root, "تشغيل Neutron") { runTermuxScript("start.sh") }
        addButton(root, "فتح سطح المكتب (Termux:X11)") { launchPackage(x11Package) }
        addButton(root, "إعادة تشغيل سطح المكتب") { runTermuxScript("restart.sh") }
        addButton(root, "إيقاف سطح المكتب") { runTermuxScript("stop.sh") }
        addButton(root, "فحص الحالة") { runTermuxScript("status.sh") }
        addButton(root, "المتصفح / Google") { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))) }
        addButton(root, "اختيار ملف من الجهاز") {
            val i = Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type = "*/*" }
            startActivity(i)
        }
        addButton(root, "فتح Termux") { launchPackage(termuxPackage) }
        val note = label("سطح XFCE يفتح في Termux:X11 كتطبيق منفصل. يلزم تثبيت Termux وTermux:X11 وDebian مسبقاً.", 12f, Color.LTGRAY)
        note.setPadding(4, 20, 4, 0); root.addView(note)
        setContentView(root)
    }

    private fun addButton(root: LinearLayout, text: String, action: () -> Unit) {
        val b = Button(this).apply {
            this.text = text; textSize = 14f; setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(125, 22, 40)); setOnClickListener { action() }
        }
        root.addView(b, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = 7 })
    }

    private fun launchPackage(name: String) {
        val i = packageManager.getLaunchIntentForPackage(name)
        if (i == null) Toast.makeText(this, "التطبيق غير مثبت: $name", Toast.LENGTH_LONG).show() else startActivity(i)
    }

    private fun runTermuxScript(script: String) {
        val i = Intent().apply {
            setClassName(termuxPackage, "com.termux.app.RunCommandService")
            action = "com.termux.RUN_COMMAND"
            putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash")
            putExtra("com.termux.RUN_COMMAND_ARGUMENTS", arrayOf("$scriptDir/$script"))
            putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home")
            putExtra("com.termux.RUN_COMMAND_BACKGROUND", true)
        }
        try {
            startService(i)
            Toast.makeText(this, "تم إرسال الأمر إلى Termux", Toast.LENGTH_SHORT).show()
        } catch (_: Exception) {
            Toast.makeText(this, "تعذر الاتصال بـ Termux. راجع صلاحية RUN_COMMAND.", Toast.LENGTH_LONG).show()
        }
    }
}
