package com.example.cvapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cvapp.ui.theme.CVAppTheme

import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CVAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD5EEF0),
                ) {
                    MakeUI()
                }
            }
        }
    }
}

@Composable
fun MakeUI() {
    Column(
        modifier = Modifier.padding(bottom = 96.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.generic_avatar),
            contentDescription = stringResource(R.string.avatar_desc),
            modifier = Modifier.size(110.dp)
        )
        Text(
            text = stringResource(R.string.full_name),
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = stringResource(R.string.job_title),
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
    }

    Column(
        modifier = Modifier.padding(bottom = 160.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ){
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center,
        ){
            // Spacers to ensure elements look like they're in the middle
            Spacer(Modifier.weight(1f))
            Image(
                painter = painterResource(R.drawable.outline_call_24),
                contentDescription = stringResource(R.string.call_icon_desc),
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            )
            Text(
                text = stringResource(R.string.phone_number),
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 4.dp).weight(4f)
            )
            Spacer(Modifier.weight(1f))
        }
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center,
        ) {
            Spacer(Modifier.weight(1f))
            Image(
                painter = painterResource(R.drawable.outline_mail_24),
                contentDescription = stringResource(R.string.email_icon_desc),
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            )
            Text(
                text = stringResource(R.string.email),
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 4.dp).weight(4f)
            )
            Spacer(Modifier.weight(1f))
        }
        Row(
            modifier = Modifier
        ){
            Spacer(Modifier.weight(1f))
            Image(
                painter = painterResource(R.drawable.outline_commit_24),
                contentDescription = stringResource(R.string.github_icon_desc),
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            )
            Text(
                text = stringResource(R.string.github),
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 4.dp).weight(4f,)
            )
            Spacer(Modifier.weight(1f))
        }
    }


}
