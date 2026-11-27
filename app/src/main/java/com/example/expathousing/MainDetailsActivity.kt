package com.example.expathousing

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainDetailsActivity : AppCompatActivity() {

    // بيانات تجريبية لقاعدة البيانات (اسم المستخدم -> كلمة المرور)
    // استبدلها أو اربطها بقاعدة البيانات الفعلية الخاصة بك
    private val usersDatabase = mapOf(
        "maher_ahmed" to "M2345#MA7",
        "maher@example.com" to "123456"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.viewmain)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoToRegister = findViewById<Button>(R.id.btnGoToRegister)

        btnLogin?.setOnClickListener {
            val username = etUsername?.text?.toString()?.trim().orEmpty()
            val password = etPassword?.text?.toString()?.trim().orEmpty()

            // إزالة أخطاء سابقة
            etUsername?.error = null
            etPassword?.error = null

            var isFormValid = true

            if (username.isEmpty()) {
                etUsername?.error = "من فضلك أدخل اسم المستخدم"
                etUsername?.requestFocus()
                isFormValid = false
            }

            if (password.isEmpty()) {
                etPassword?.error = "من فضلك أدخل كلمة المرور"
                if (isFormValid) etPassword?.requestFocus()
                isFormValid = false
            }

            if (!isFormValid) {
                Toast.makeText(this, "يرجى ملء جميع الحقول المطلوبة", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // التحقق من وجود الحساب ومطابقة كلمة المرور في قاعدة البيانات
            val savedPassword = usersDatabase[username]
            if (savedPassword == null) {
                etUsername?.error = "اسم المستخدم غير مسجل"
                etUsername?.requestFocus()
                Toast.makeText(this, "الحساب غير موجود في قاعدة البيانات", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (savedPassword != password) {
                etPassword?.error = "كلمة المرور غير صحيحة"
                etPassword?.requestFocus()
                Toast.makeText(this, "كلمة المرور خطأ، حاول مرة أخرى", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // تسجيل الدخول ناجح -> الانتقال إلى الصفحة الرئيسية (HomeActivity)
            Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USER_NAME", username)
            intent.putExtra("IS_REGISTERED", true)
            startActivity(intent)
            finish()
        }

        // زر إنشاء حساب جديد -> الانتقال إلى صفحة التسجيل (TselActivity)
        btnGoToRegister?.setOnClickListener {
            val intent = Intent(this, TselActivity::class.java)
            intent.putExtra("OPEN_REGISTER", true)
            startActivity(intent)
        }
    }
}