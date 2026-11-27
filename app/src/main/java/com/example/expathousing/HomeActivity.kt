package com.example.expathousing

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private data class ApartmentItem(
        val card: LinearLayout?,
        val titleView: TextView?,
        val locationView: TextView?,
        val isAvailable: Boolean,
        val favButton: TextView?,
        var isFavorite: Boolean = false
    )

    // مثال مبدئي لقاعدة بيانات المستخدمين المسجلين
    private val registeredUsers = setOf(
        "maher_ahmed",
        "maher@example.com",
        "student@alexu.edu.eg"
    )

    private val apartments = mutableListOf<ApartmentItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.viewhome)

        val userEmail = intent.getStringExtra("USER_EMAIL")?.trim().orEmpty()
        val userName = intent.getStringExtra("USER_NAME")?.trim().orEmpty()
        val isRegisteredFromIntent = intent.getBooleanExtra("IS_REGISTERED", false)

        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        if (userName.isNotEmpty()) {
            tvUserName?.text = userName
        } else if (userEmail.isNotEmpty()) {
            tvUserName?.text = userEmail
        }

        val isUserInDatabase = isRegisteredFromIntent ||
            (userEmail.isNotEmpty() && registeredUsers.contains(userEmail)) ||
            (userName.isNotEmpty() && registeredUsers.contains(userName))

        if (!isUserInDatabase) {
            showMustRegisterDialog()
        }

        setupApartments()
        setupFilters()
        setupBottomNavigation()
    }

    private fun showMustRegisterDialog() {
        AlertDialog.Builder(this)
            .setTitle("تنبيه: الحساب غير مسجل")
            .setMessage("بياناتك غير مسجلة في قاعدة البيانات. من فضلك قم بإنشاء حساب أولاً للاستفادة من المميزات.")
            .setCancelable(false)
            .setPositiveButton("إنشاء حساب") { _, _ ->
                val intent = Intent(this, TselActivity::class.java)
                intent.putExtra("OPEN_REGISTER", true)
                startActivity(intent)
                finish()
            }
            .setNegativeButton("العودة للتسجيل") { _, _ ->
                val intent = Intent(this, MainDetailsActivity::class.java)
                startActivity(intent)
                finish()
            }
            .show()
    }

    private fun setupApartments() {
        val items = listOf(
            ApartmentItem(
                card = findViewById(R.id.cardApartment1),
                titleView = findViewById(R.id.tvTitle1),
                locationView = findViewById(R.id.tvLocation1),
                isAvailable = true,
                favButton = findViewById(R.id.btnFavorite1)
            ),
            ApartmentItem(
                card = findViewById(R.id.cardApartment2),
                titleView = findViewById(R.id.tvTitle2),
                locationView = findViewById(R.id.tvLocation2),
                isAvailable = true,
                favButton = findViewById(R.id.btnFavorite2)
            ),
            ApartmentItem(
                card = findViewById(R.id.cardApartment3),
                titleView = findViewById(R.id.tvTitle3),
                locationView = findViewById(R.id.tvLocation3),
                isAvailable = false,
                favButton = findViewById(R.id.btnFavorite3)
            ),
            ApartmentItem(
                card = findViewById(R.id.cardApartment4),
                titleView = findViewById(R.id.tvTitle4),
                locationView = findViewById(R.id.tvLocation4),
                isAvailable = true,
                favButton = findViewById(R.id.btnFavorite4)
            ),
            ApartmentItem(
                card = findViewById(R.id.cardApartment5),
                titleView = findViewById(R.id.tvTitle5),
                locationView = findViewById(R.id.tvLocation5),
                isAvailable = false,
                favButton = findViewById(R.id.btnFavorite5)
            ),
            ApartmentItem(
                card = findViewById(R.id.cardApartment6),
                titleView = findViewById(R.id.tvTitle6),
                locationView = findViewById(R.id.tvLocation6),
                isAvailable = true,
                favButton = findViewById(R.id.btnFavorite6)
            )
        )

        apartments.clear()
        apartments.addAll(items)

        for (item in apartments) {
            item.favButton?.setOnClickListener {
                item.isFavorite = !item.isFavorite
                if (item.isFavorite) {
                    item.favButton.text = "❤️"
                    Toast.makeText(this, "تمت الإضافة إلى المفضلة", Toast.LENGTH_SHORT).show()
                } else {
                    item.favButton.text = "🤍"
                    Toast.makeText(this, "تمت الإزالة من المفضلة", Toast.LENGTH_SHORT).show()
                }
            }

            item.card?.setOnClickListener {
                val title = item.titleView?.text?.toString().orEmpty()
                val location = item.locationView?.text?.toString().orEmpty()
                val statusText = if (item.isAvailable) "متاحة للحجز الآن" else "غير متاحة حالياً"

                AlertDialog.Builder(this)
                    .setTitle(title)
                    .setMessage("الموقع: $location\nالحالة: $statusText")
                    .setPositiveButton("إغلاق", null)
                    .show()
            }
        }
    }

    private fun setupFilters() {
        val tabAll = findViewById<TextView>(R.id.tabAll)
        val tabAvailable = findViewById<TextView>(R.id.tabAvailable)
        val tabUnavailable = findViewById<TextView>(R.id.tabUnavailable)

        fun styleTabs(activeTab: TextView?) {
            val allTabs = listOf(tabAll, tabAvailable, tabUnavailable)
            for (tab in allTabs) {
                tab?.setBackgroundColor(Color.parseColor("#397D83"))
                tab?.setTextColor(Color.WHITE)
            }
            activeTab?.setBackgroundColor(Color.WHITE)
            activeTab?.setTextColor(Color.parseColor("#244C66"))
        }

        tabAll?.setOnClickListener {
            styleTabs(tabAll)
            for (item in apartments) {
                item.card?.visibility = View.VISIBLE
            }
        }

        tabAvailable?.setOnClickListener {
            styleTabs(tabAvailable)
            for (item in apartments) {
                item.card?.visibility = if (item.isAvailable) View.VISIBLE else View.GONE
            }
        }

        tabUnavailable?.setOnClickListener {
            styleTabs(tabUnavailable)
            for (item in apartments) {
                item.card?.visibility = if (!item.isAvailable) View.VISIBLE else View.GONE
            }
        }
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome)?.setOnClickListener {
            findViewById<TextView>(R.id.tabAll)?.performClick()
        }

        findViewById<LinearLayout>(R.id.navFavorites)?.setOnClickListener {
            for (item in apartments) {
                item.card?.visibility = if (item.isFavorite) View.VISIBLE else View.GONE
            }
            Toast.makeText(this, "عرض المفضلة", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.navAddApartment)?.setOnClickListener {
            Toast.makeText(this, "صفحة إضافة شقة قيد التجهيز", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.navChats)?.setOnClickListener {
            Toast.makeText(this, "صفحة الدردشات قيد التجهيز", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.navProfile)?.setOnClickListener {
            val intent = Intent(this, TselActivity::class.java)
            startActivity(intent)
        }
    }
}
