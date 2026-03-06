package com.example.aula1

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.log


class MainActivity : AppCompatActivity() {

    private val TAG="INFOTESTE"

    /* 1. onCreat é quando a Activity é criada*/
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.i(TAG, "onCreate")
    }
    /* 2. Activity está visivel ao usuario*/
    override fun onStart() {
        super.onStart()
        Log.i(TAG, "onStart")
    }

    /* 3. Activity está pronta para uso*/
    override fun onResume() {
        super.onResume()
        Log.i(TAG, "onResume")
    }

    /*Saindo da Ativity*/
    override fun onPause() {
        super.onPause()
        Log.i(TAG, "onPause")
    }

    /*Activity está invisivel*/
    override fun onStop() {
        super.onStop()
        Log.i(TAG, "onStop")
    }

    /*Fechando Activity*/
    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "onDestroy")
    }

}