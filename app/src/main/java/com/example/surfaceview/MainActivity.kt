package com.example.surfaceview

import android.content.Context
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.SurfaceView
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player.REPEAT_MODE_ONE
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val rootView = findViewById<ConstraintLayout>(R.id.main)
//        turnLayout(90, rootView)

        val surfaceView = findViewById<PlayerView>(R.id.surface)
        val player =
            ExoPlayer.Builder(this)
                .build()
                .apply {
                    repeatMode = REPEAT_MODE_ONE
                    addMediaItem(MediaItem.fromUri("https://cdn-dev.flickerwall.com/files/ORGRsf5rAXcSupnJwxsQ229O/files/_hvlh_U71azUrvIn_W8N9_karthika_sarees.mp4"))
                    playWhenReady = true
                    prepare()
                }
        surfaceView.player = player
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun Context.turnLayout(paramInt: Int, rootLayout: View) {
        // Get display dimensions
        val displayMetrics = resources.displayMetrics
        val screenWidth = displayMetrics.widthPixels
        val screenHeight = displayMetrics.heightPixels

        //         Get status bar and navigation bar heights

        // Adjust for edge-to-edge
        val adjustedHeight = screenHeight

        // Apply rotation
        when (paramInt) {
            0 -> rootLayout.rotation = 0f
            90 -> rootLayout.rotation = 90f
            180 -> rootLayout.rotation = 180f
            270 -> rootLayout.rotation = 270f
            else -> return
        }

        // Adjust layout params
        val layoutParams = rootLayout.layoutParams
        if (paramInt == 180 || paramInt == 0) {
            layoutParams.height = adjustedHeight
            layoutParams.width = screenWidth
            rootLayout.translationX = rootLayout.width / 2f
            rootLayout.translationY = rootLayout.height / 2f
        } else {
            rootLayout.rotation = paramInt * 1f
            layoutParams.height = screenWidth
            layoutParams.width = adjustedHeight
            rootLayout.translationX = ((screenWidth - adjustedHeight) / 2).toFloat()
            rootLayout.translationY = ((adjustedHeight - screenWidth) / 2).toFloat()
        }

        rootLayout.requestLayout()
    }
}