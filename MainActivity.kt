package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)
                                setContent {
                                                    var text by remember { mutableStateOf("Floating Bot Ready") }
                                                                Column(
                                                                                        modifier = Modifier.fillMaxSize().padding(20.dp),
                                                                                                        verticalArrangement = Arrangement.Center,
                                                                                                                        horizontalAlignment = Alignment.CenterHorizontally
                                                                ) {
                                                                                        Text(text = text, fontSize = 24.sp)
                                                                                                        Button(onClick = { text = "Bot Started!" }) {
                                                                                                                                    Text("Start Bot")
                                                                                                        }
                                                                }
                                }
            }
}
                                                                                                        }
                                                                }
                                                                )
                                }
            }
}