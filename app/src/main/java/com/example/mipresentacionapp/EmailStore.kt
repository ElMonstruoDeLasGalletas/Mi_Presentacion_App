package com.example.mipresentacionapp

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object EmailStore {

    private const val PREFS = "emails_store"
    private const val KEY_LIST = "emails_json"

    data class Email(
        val to: String,
        val subject: String,
        val message: String,
        val date: Long = System.currentTimeMillis()
    )

    fun addEmail(context: Context, to: String, subject: String, message: String) {
        val list = getEmails(context).toMutableList()
        // Lo metemos al inicio para ver el más reciente arriba
        list.add(0, Email(to, subject, message))
        save(context, list)
    }

    fun getEmails(context: Context): List<Email> {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = sp.getString(KEY_LIST, "[]") ?: "[]"

        val arr = JSONArray(json)
        val out = mutableListOf<Email>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            out.add(
                Email(
                    to = o.getString("to"),
                    subject = o.getString("subject"),
                    message = o.getString("message"),
                    date = o.optLong("date", 0L)
                )
            )
        }
        return out
    }

    fun removeEmail(context: Context, email: Email) {
        val list = getEmails(context).toMutableList()
        list.removeAll { it.to == email.to && it.subject == email.subject && it.message == email.message }
        save(context, list)
    }


    fun clear(context: Context) {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        sp.edit().remove(KEY_LIST).apply()
    }

    private fun save(context: Context, list: List<Email>) {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val arr = JSONArray()
        list.forEach { e ->
            val o = JSONObject()
            o.put("to", e.to)
            o.put("subject", e.subject)
            o.put("message", e.message)
            o.put("date", e.date)
            arr.put(o)
        }
        sp.edit().putString(KEY_LIST, arr.toString()).apply()
    }
}
