package com.example.expathousing

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TselActivity : AppCompatActivity() {

    // مثال مبدئي لبيانات مستخدمين (هتستبدله أو تربطه بالداتا بيز اللي هتبعتها)
    // المفتاح: البريد أو اسم المستخدم ، القيمة: كلمة المرور
    private val usersDatabase = mapOf(
        "maher@example.com" to "123456",
        "student@alexu.edu.eg" to "2026"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.viewtsgel)

        // غيّر الـ IDs دي لتطابق المعرفات الموجودة في ملف viewtsgel.xml عندك
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // 1. زر تسجيل الدخول
        btnLogin?.setOnClickListener {
            val emailInput = etEmail?.text?.toString()?.trim().orEmpty()
            val passwordInput = etPassword?.text?.toString()?.trim().orEmpty()

            // إزالة أي خطأ قديم قبل التحقق الجديد
            etEmail?.error = null
            etPassword?.error = null

            var isValid = true

            // التحقق من أن خانة البريد/المستخدم ليست فارغة
            if (emailInput.isEmpty()) {
                etEmail?.error = "من فضلك أدخل البريد الإلكتروني أو اسم المستخدم"
                etEmail?.requestFocus()
                isValid = false
            }

            // التحقق من أن خانة كلمة المرور ليست فارغة
            if (passwordInput.isEmpty()) {
                etPassword?.error = "من فضلك أدخل كلمة المرور"
                if (isValid) etPassword?.requestFocus()
                isValid = false
            }

            // لو في خانة فاضية، نوقف هنا ونعرض رسالة تنبيه
            if (!isValid) {
                Toast.makeText(this, "يرجى إكمال جميع الحقول المطلوبة", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // التحقق من البيانات مقابل قاعدة البيانات
            val savedPassword = usersDatabase[emailInput]
            if (savedPassword == null) {
                etEmail?.error = "هذا الحساب غير مسجل"
                etEmail?.requestFocus()
                Toast.makeText(this, "المعلومات غير صحيحة أو الحساب غير موجود", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (savedPassword != passwordInput) {
                etPassword?.error = "كلمة المرور غير صحيحة"
                etPassword?.requestFocus()
                Toast.makeText(this, "كلمة المرور غير صحيحة", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // البيانات صحيحة ومطابقة -> الانتقال للصفحة الرئيسية
            Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USER_NAME", emailInput)
            startActivity(intent)
            finish()
        }

        // 2. زر / نص إنشاء حساب جديد
        tvRegister?.setOnClickListener {
            // غيّر RegisterActivity::class.java لاسم كلاس صفحة إنشاء الحساب عندك
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}package com.example.expathousing

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TselActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.viewtsgel)

        val etRegUsername = findViewById<EditText>(R.id.etRegUsername)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etRegPassword = findViewById<EditText>(R.id.etRegPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBackToLogin = findViewById<Button>(R.id.btnBackToLogin)

        btnRegister?.setOnClickListener {
            val username = etRegUsername?.text?.toString()?.trim().orEmpty()
            val phone = etPhone?.text?.toString()?.trim().orEmpty()
            val password = etRegPassword?.text?.toString()?.trim().orEmpty()
            val confirmPassword = etConfirmPassword?.text?.toString()?.trim().orEmpty()

            etRegUsername?.error = null
            etPhone?.error = null
            etRegPassword?.error = null
            etConfirmPassword?.error = null

            if (username.isEmpty()) {
                etRegUsername?.error = "من فضلك أدخل اسم المستخدم"
                etRegUsername?.requestFocus()
                return@setOnClickListener
            }

            if (phone.length < 11) {
                etPhone?.error = "أدخل رقم هاتف صحيح مكون من 11 رقم"
                etPhone?.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                etRegPassword?.error = "كلمة المرور يجب أن تكون 6 أحرف على الأقل"
                etRegPassword?.requestFocus()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                etConfirmPassword?.error = "كلمتا المرور غير متطابقتين"
                etConfirmPassword?.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(this, "تم إنشاء الحساب بنجاح", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USER_NAME", username)
            intent.putExtra("IS_REGISTERED", true)
            startActivity(intent)
            finish()
        }

        btnBackToLogin?.setOnClickListener {
            val intent = Intent(this, MainDetailsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}