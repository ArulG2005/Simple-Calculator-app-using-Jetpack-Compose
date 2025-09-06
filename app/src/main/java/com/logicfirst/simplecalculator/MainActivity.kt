package com.logicfirst.simplecalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import  androidx.compose.runtime.*;

import androidx.core.view.WindowCompat
import com.logicfirst.simplecalculator.ui.theme.SimpleCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var num1 by remember{
                mutableStateOf("0")
            }
            var num2 by remember{
                mutableStateOf("0")
            }

            Column {
                TextField(value =num1 ,
                    onValueChange = {
                        num1=it
                    },
                    modifier= Modifier.padding(top = 25.dp)
                )
                TextField(value = num2  , onValueChange = {
                    num2=it
                })

                Row {

                    Button(onClick = {
                        var ans=num1.toInt()+num2.toInt();
                        Toast.makeText(applicationContext,"Result is $ans",Toast.LENGTH_SHORT).show()
                    }) {
                        Text(text="Add")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(onClick = {
                        var ans=num1.toInt()-num2.toInt();
                        Toast.makeText(applicationContext,"Result is $ans",Toast.LENGTH_SHORT).show()
                    }) {
                        Text(text="Sub")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(onClick = {
                        var ans=num1.toInt()*num2.toInt();
                        Toast.makeText(applicationContext,"Result is $ans",Toast.LENGTH_SHORT).show()
                    }) {
                        Text(text="Mul")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(onClick = {
                        if(num2.toInt()==0){
                            Toast.makeText(applicationContext,"Can't divide by zero",Toast.LENGTH_SHORT).show()
                        }
                        else{
                            var ans=num1.toInt()/num2.toInt();
                            Toast.makeText(applicationContext,"Result is $ans",Toast.LENGTH_SHORT).show()
                        }

                    }) {
                        Text(text="Div")
                    }
                }
            }

        }
    }
}

