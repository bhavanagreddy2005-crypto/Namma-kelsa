package com.nammakelesa

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreSettings
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class NammaKelesaApp : Application() {

    override fun onCreate() {
        super.onCreate()

        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseApp.initializeApp(this)
            Log.d("NammaKelesaApp", "Firebase initialized manually")
        } else {
            Log.d("NammaKelesaApp", "Firebase already initialized")
        }

        try {
            val settings = FirebaseFirestoreSettings.Builder()
                .setPersistenceEnabled(true)
                .setCacheSizeBytes(FirebaseFirestoreSettings.CACHE_SIZE_UNLIMITED)
                .build()
            FirebaseFirestore.getInstance().firestoreSettings = settings
            Log.d("NammaKelesaApp", "Firestore persistence enabled")
        } catch (e: Exception) {
            Log.w("NammaKelesaApp", "Firestore settings already applied", e)
        }
    }
}
