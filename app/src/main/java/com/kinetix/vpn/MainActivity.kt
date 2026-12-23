package com.kinetix.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(7, 17, 38)
    private val panel = Color.rgb(16, 34, 64)
    private val blue = Color.rgb(36, 139, 255)
    private val muted = Color.rgb(164, 184, 213)
    private var selectedServer = "Automatic — not configured"
    private lateinit var content: LinearLayout
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun page(title: String, subtitle: String): LinearLayout {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(22), dp(22), dp(20))
            setBackgroundColor(bg)
        }
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = label("KINETIX VPN", 20f, Color.WHITE, true)
        top.addView(brand, LinearLayout.LayoutParams(0, dp(44), 1f))
        val menu = button("⋯", false) { showSettings() }
        top.addView(menu, LinearLayout.LayoutParams(dp(48), dp(44)))
        root.addView(top)

        root.addView(label(title, 27f, Color.WHITE, true).apply {
            setPadding(0, dp(26), 0, dp(3))
        })
        root.addView(label(subtitle, 13f, muted, false))
        return root
    }

    private fun showHome() {
        val root = page("Your connection", "A simpler way to manage your VPN.")
        val spacer = Space(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, dp(22)))

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(26), dp(18), dp(25))
            background = rounded(panel, 24)
        }
        val shield = label("⬡", 62f, blue, true).apply { gravity = Gravity.CENTER }
        hero.addView(shield, fullWrap())
        status = label("Not connected", 21f, Color.WHITE, true).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(7), 0, dp(4))
        }
        hero.addView(status, fullWrap())
        hero.addView(label(
            "VPN server setup is required before a secure connection can start.",
            13f, muted, false
        ).apply {
            gravity = Gravity.CENTER
            setPadding(dp(10), dp(5), dp(10), dp(12))
        }, fullWrap())

        val connect = button("CONNECT", true) {
            Toast.makeText(
                this,
                "Not connected: a real VPN server and secure client profile have not been configured.",
                Toast.LENGTH_LONG
            ).show()
        }
        hero.addView(connect, LinearLayout.LayoutParams(-1, dp(52)))
        root.addView(hero, LinearLayout.LayoutParams(-1, 0, 1f))

        val serverCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = rounded(panel, 18)
        }
        serverCard.addView(label("SELECTED LOCATION", 11f, muted, true))
        val serverRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        serverRow.addView(label(selectedServer, 14f, Color.WHITE, true),
            LinearLayout.LayoutParams(0, dp(42), 1f))
        serverRow.addView(button("CHANGE", false) { showServers() })
        serverCard.addView(serverRow)
        val margin = LinearLayout.LayoutParams(-1, dp(90)).apply { topMargin = dp(18) }
        root.addView(serverCard, margin)

        val nav = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(18), 0, 0)
        }
        nav.addView(button("⌂  Home", false) { showHome() }, LinearLayout.LayoutParams(0, dp(44), 1f))
        nav.addView(button("◎  Locations", false) { showServers() }, LinearLayout.LayoutParams(0, dp(44), 1f))
        nav.addView(button("⚙  Settings", false) { showSettings() }, LinearLayout.LayoutParams(0, dp(44), 1f))
        root.addView(nav)
        setContentView(root)
    }

    private fun showServers() {
        val root = page("Choose location", "Locations below are planned examples, not live servers.")
        val options = listOf(
            "🇵🇰  Pakistan" to "Not configured",
            "🇺🇸  United States" to "Not configured",
            "🇬🇧  United Kingdom" to "Not configured",
            "🇩🇪  Germany" to "Not configured"
        )
        options.forEach { (name, detail) ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(13), dp(16), dp(13))
                background = rounded(panel, 16)
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    selectedServer = "$name — not configured"
                    Toast.makeText(this@MainActivity,
                        "Selected for the UI preview. No server is available yet.",
                        Toast.LENGTH_SHORT).show()
                    showHome()
                }
            }
            item.addView(label(name, 16f, Color.WHITE, true))
            item.addView(label(detail, 12f, muted, false))
            val lp = LinearLayout.LayoutParams(-1, dp(76)).apply { topMargin = dp(12) }
            root.addView(item, lp)
        }
        root.addView(button("BACK TO HOME", true) { showHome() },
            LinearLayout.LayoutParams(-1, dp(50)).apply { topMargin = dp(24) })
        setContentView(root)
    }

    private fun showSettings() {
        val root = page("Settings", "Kinetix VPN application information.")
        val rows = listOf(
            "Application version" to "0.1.0",
            "VPN protocol plan" to "WireGuard",
            "Connection" to "Not configured",
            "Company" to "Kinetix Digital PVT LTD"
        )
        rows.forEach { (key, value) ->
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(15), dp(12), dp(15), dp(12))
                background = rounded(panel, 14)
                addView(label(key, 11f, muted, true))
                addView(label(value, 15f, Color.WHITE, true))
            }
            root.addView(box, LinearLayout.LayoutParams(-1, dp(68)).apply {
                topMargin = dp(10)
            })
        }
        root.addView(label(
            "This preview does not route traffic, hide your IP address, or provide a VPN tunnel. A real server and WireGuard client integration are still required.",
            13f, muted, false
        ).apply { setPadding(0, dp(20), 0, dp(10)) }, fullWrap())
        root.addView(button("BACK TO HOME", true) { showHome() },
            LinearLayout.LayoutParams(-1, dp(50)).apply { topMargin = dp(14) })
        setContentView(root)
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun button(value: String, primary: Boolean, action: () -> Unit) =
        Button(this).apply {
            text = value
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(if (primary) blue else Color.rgb(28, 52, 86), 12)
            setOnClickListener { action() }
        }

    private fun rounded(color: Int, radius: Int): android.graphics.drawable.GradientDrawable =
        android.graphics.drawable.GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }

    private fun fullWrap() = LinearLayout.LayoutParams(-1, -2)
    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
