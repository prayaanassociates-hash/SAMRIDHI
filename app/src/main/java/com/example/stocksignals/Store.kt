package com.example.stocksignals

import android.content.Context

data class Position(val t: String, val entry: Double, val shares: Double)

class Store(ctx: Context) {
    private val sp = ctx.getSharedPreferences("stock_signals", Context.MODE_PRIVATE)
    private fun dbl(k: String, d: Double) = sp.getString(k, null)?.toDoubleOrNull() ?: d

    var watchlist: List<String>
        get() = sp.getString("wl", "RELIANCE.NS,TCS.NS,INFY.NS")!!.split(",").filter { it.isNotBlank() }
        set(v) { sp.edit().putString("wl", v.joinToString(",")).apply() }

    var positions: List<Position>
        get() = sp.getString("pos", "")!!.split(";").filter { it.isNotBlank() }.mapNotNull { s ->
            val a = s.split("|")
            val e = a.getOrNull(1)?.toDoubleOrNull(); val q = a.getOrNull(2)?.toDoubleOrNull()
            if (a.size == 3 && e != null && q != null) Position(a[0], e, q) else null
        }
        set(v) { sp.edit().putString("pos", v.joinToString(";") { "${it.t}|${it.entry}|${it.shares}" }).apply() }

    var capital: Double
        get() = dbl("cap", 100000.0)
        set(v) { sp.edit().putString("cap", v.toString()).apply() }
    var riskPct: Double
        get() = dbl("risk", 1.0)
        set(v) { sp.edit().putString("risk", v.toString()).apply() }
    /** Cost per side as a fraction (0.001 = 0.1%). */
    var cost: Double
        get() = dbl("cost", 0.001)
        set(v) { sp.edit().putString("cost", v.toString()).apply() }
    var apiKey: String
        get() = sp.getString("akey", "") ?: ""
        set(v) { sp.edit().putString("akey", v.trim()).apply() }
    var model: String
        get() = sp.getString("model", "claude-sonnet-5-5") ?: "claude-sonnet-5-5"
        set(v) { sp.edit().putString("model", v.trim().ifEmpty { "claude-sonnet-5-5" }).apply() }
    var alerts: Boolean
        get() = sp.getBoolean("alerts", false)
        set(v) { sp.edit().putBoolean("alerts", v).apply() }

    fun params() = Params(
        runCatching { Horizon.valueOf(sp.getString("hz", "MONTH")!!) }.getOrDefault(Horizon.MONTH),
        sp.getInt("th", 2), dbl("sm", 2.0)
    )
    fun saveParams(p: Params) {
        sp.edit().putString("hz", p.hz.name).putInt("th", p.threshold).putString("sm", p.stopMult.toString()).apply()
    }

    fun lastAction(k: String) = sp.getString("la_$k", "") ?: ""
    fun setLastAction(k: String, v: String) { sp.edit().putString("la_$k", v).apply() }
}
