package com.dailyreminder

import android.Manifest
import android.app.TimePickerDialog
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: Preferences
    private lateinit var msgAdapter: MessageAdapter

    private lateinit var tvTime: TextView
    private lateinit var switchEnable: Switch
    private lateinit var btnChangeTime: Button
    private lateinit var btnAddMsg: Button
    private lateinit var btnMode: Button
    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = Preferences(this)

        tvTime = findViewById(R.id.tvTime)
        switchEnable = findViewById(R.id.switchEnable)
        btnChangeTime = findViewById(R.id.btnChangeTime)
        btnAddMsg = findViewById(R.id.btnAddMsg)
        btnMode = findViewById(R.id.btnMode)
        recycler = findViewById(R.id.recyclerMessages)

        // 请求通知权限（Android 13+）
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    100
                )
            }
        }

        // 时间显示
        updateTimeDisplay()

        // 开关
        switchEnable.isChecked = prefs.isEnabled()
        switchEnable.setOnCheckedChangeListener { _, checked ->
            prefs.setEnabled(checked)
            if (checked) {
                val (h, m) = prefs.getHour() to prefs.getMinute()
                ReminderScheduler.schedule(this, h, m)
                toast("已开启，每天 ${fmt(h)}:${fmt(m)} 提醒")
            } else {
                ReminderScheduler.cancel(this)
                toast("已关闭")
            }
        }

        // 修改时间
        btnChangeTime.setOnClickListener {
            val dialog = TimePickerDialog(this, { _, h, m ->
                prefs.setTime(h, m)
                updateTimeDisplay()
                if (prefs.isEnabled()) {
                    ReminderScheduler.schedule(this, h, m)
                }
            }, prefs.getHour(), prefs.getMinute(), true)
            dialog.show()
        }

        // 文案列表
        msgAdapter = MessageAdapter(prefs.getMessages().toMutableList()) { msg ->
            // 长按删除
            AlertDialog.Builder(this)
                .setTitle("删除这条文案？")
                .setMessage(msg)
                .setPositiveButton("删除") { _, _ ->
                    prefs.removeMessage(msg)
                    refreshList()
                }
                .setNegativeButton("取消", null)
                .show()
        }
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = msgAdapter

        // 添加文案
        btnAddMsg.setOnClickListener {
            val input = EditText(this).apply { hint = "输入提醒内容" }
            AlertDialog.Builder(this)
                .setTitle("添加预设文案")
                .setView(input)
                .setPositiveButton("添加") { _, _ ->
                    val text = input.text.toString().trim()
                    if (text.isNotEmpty()) {
                        prefs.addMessage(text)
                        refreshList()
                    }
                }
                .setNegativeButton("取消", null)
                .show()
        }

        // 切换模式（随机 / 轮播）
        updateModeButton()
        btnMode.setOnClickListener {
            val modes = arrayOf("随机", "顺序轮播")
            val current = if (prefs.getMode() == "random") 0 else 1
            AlertDialog.Builder(this)
                .setTitle("选择文案模式")
                .setSingleChoiceItems(modes, current) { d, which ->
                    prefs.setMode(if (which == 0) "random" else "sequential")
                    updateModeButton()
                    d.dismiss()
                }
                .show()
        }
    }

    private fun updateTimeDisplay() {
        val h = prefs.getHour(); val m = prefs.getMinute()
        tvTime.text = "每天 ${fmt(h)}:${fmt(m)}"
    }

    private fun updateModeButton() {
        val label = if (prefs.getMode() == "random") "🎲 随机模式" else "🔁 顺序模式"
        btnMode.text = label
    }

    private fun refreshList() {
        msgAdapter.updateList(prefs.getMessages().toMutableList())
    }

    private fun fmt(n: Int) = n.toString().padStart(2, '0')

    private fun toast(s: String) =
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show()
}
