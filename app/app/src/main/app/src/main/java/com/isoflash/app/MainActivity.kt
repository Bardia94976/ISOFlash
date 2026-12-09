
package com.isoflash.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var fileName: TextView

    private val pickFile =
        registerForActivityResult(
            androidx.activity.result.contract.ActivityResultContracts.OpenDocument()
        ) { uri: Uri? ->

            if (uri != null) {
                val name = getFileName(uri)

                if (name.endsWith(".iso", true) ||
                    name.endsWith(".img", true)) {

                    fileName.text = "فایل انتخاب شده: $name"
                    status.text = "فایل با موفقیت انتخاب شد"

                } else {
                    fileName.text = "فایل نامعتبر"
                    status.text = "لطفاً فایل ISO یا IMG انتخاب کن"
                }
            }
        }

    private fun getFileName(uri: Uri): String {
        var name = "Unknown"

        contentResolver.query(
            uri,
            null,
            null,
            null,
            null
        )?.use { cursor ->

            val index = cursor.getColumnIndex(
                OpenableColumns.DISPLAY_NAME
            )

            if (cursor.moveToFirst() && index >= 0) {
                name = cursor.getString(index)
            }
        }

        return name
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(20, 24, 35))
        }

        val title = TextView(this).apply {
            text = "ISOFlash"
            textSize = 30f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "ساخت فلش بوتیبل با گوشی اندروید"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val selectButton = Button(this).apply {
            text = "انتخاب فایل ISO / IMG"

            setOnClickListener {
                pickFile.launch(arrayOf("*/*"))
            }
        }

        fileName = TextView(this).apply {
            text = "هنوز فایلی انتخاب نشده"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "آماده"
            textSize = 16f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(selectButton)
        layout.addView(fileName)
        layout.addView(status)

        setContentView(layout)
    }
}
