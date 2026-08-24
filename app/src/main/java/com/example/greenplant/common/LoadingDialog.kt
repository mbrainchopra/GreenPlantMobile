package com.example.greenplant.common

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.Window
import com.example.greenplant.R

class LoadingDialog(private val context: Context) {

    private var dialog: Dialog? = null

    fun show() {

        if (dialog?.isShowing == true) return

        val view = LayoutInflater.from(context)
            .inflate(R.layout.dialog_loading, null)

        dialog = Dialog(context).apply {

            requestWindowFeature(Window.FEATURE_NO_TITLE)

            setContentView(view)

            setCancelable(false)
            setCanceledOnTouchOutside(false)

            window?.apply {
                setBackgroundDrawable(
                    ColorDrawable(Color.TRANSPARENT)
                )
            }

            show()
        }
    }

    fun dismiss() {

        if (dialog?.isShowing == true) {
            dialog?.dismiss()
        }

        dialog = null
    }
}