package com.nammakelesa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.auth.FirebaseAuth
import com.nammakelesa.navigation.NammaKelesaNavGraph
import com.nammakelesa.ui.theme.NammaKelesaTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NammaKelesaTheme {
                NammaKelesaNavGraph(isLoggedIn = auth.currentUser != null)
            }
        }
    }
}
