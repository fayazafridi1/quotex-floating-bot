package com.example.floatingboard

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager

class FloatingBoardService : Service() {

        private var windowManager: WindowManager? = null
            private var floatingView: View? = null

                override fun onBind(intent: Intent?): IBinder? {
                            return null
                }

                    override fun onCreate() {
                                super.onCreate()
                                        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

                                                floatingView = LayoutInflater.from(this).inflate(R.layout.floating_board, null)

                                                        val params = WindowManager.LayoutParams(
                                                                        WindowManager.LayoutParams.WRAP_CONTENT,
                                                                                    WindowManager.LayoutParams.WRAP_CONTENT,
                                                                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                                                                                                                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                                                                                                                            else
                                                                                                                                            WindowManager.LayoutParams.TYPE_PHONE,
                                                                                                                                                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                                                                                                                                                                    PixelFormat.TRANSLUCENT
                                                        )
                                                                params.gravity = Gravity.TOP or Gravity.START
                                                                        params.x = 0
                                                                                params.y = 100

                                                                                        windowManager?.addView(floatingView, params)

                                                                                                floatingView?.setOnTouchListener(object : View.OnTouchListener {
                                                                                                                private var lastX = 0
                                                                                                                            private var lastY = 0
                                                                                                                                        override fun onTouch(v: View?, event: MotionEvent?): Boolean {
                                                                                                                                                            when (event?.action) {
                                                                                                                                                                                    MotionEvent.ACTION_DOWN -> {
                                                                                                                                                                                                                lastX = event.rawX.toInt()
                                                                                                                                                                                                                                        lastY = event.rawY.toInt()
                                                                                                                                                                                    }
                                                                                                                                                                                                        MotionEvent.ACTION_MOVE -> {
                                                                                                                                                                                                                                    val dx = event.rawX.toInt() - lastX
                                                                                                                                                                                                                                                            val dy = event.rawY.toInt() - lastY
                                                                                                                                                                                                                                                                                    params.x += dx
                                                                                                                                                                                                                                                                                                            params.y += dy
                                                                                                                                                                                                                                                                                                                                    windowManager?.updateViewLayout(floatingView, params)
                                                                                                                                                                                                                                                                                                                                                            lastX = event.rawX.toInt()
                                                                                                                                                                                                                                                                                                                                                                                    lastY = event.rawY.toInt()
                                                                                                                                                                                                        }
                                                                                                                                                            }
                                                                                                                                                                            return true
                                                                                                                                        }
                                                                                                })
                    }

                        override fun onDestroy() {
                                    super.onDestroy()
                                            floatingView?.let { windowManager?.removeView(it) }
                        }
}
                                                                                                                                                                                    }
                                                                                                                                                            }
                                                                                                                                        }
                                                                                                }
                                                        )
                }
}