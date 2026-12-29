package com.emple.myapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.emple.myapp.ui.DashboardActivity
import com.emple.myapp.ui.LoginActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ضمان وجود عميل افتراضي أولي لتجربة الفوترة وكشف الحساب دون تعطل
        SuqyakStore.ensureSeedCustomer(context = this)

        val isLoggedIn = !Store.loggedInUser.isNullOrBlank() || !Store.currentUser.isNullOrBlank()
        val targetActivity = if (isLoggedIn) {
            DashboardActivity::class.java
        } else {
            LoginActivity::class.java
        }

        startActivity(Intent(this, targetActivity))
        finish()
    }
}
