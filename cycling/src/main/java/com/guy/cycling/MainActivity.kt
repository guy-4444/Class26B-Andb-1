package com.guy.cycling

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.guy.common.MainActivity_Base

class MainActivity : MainActivity_Base() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        updateUI( 1665)
    }


}