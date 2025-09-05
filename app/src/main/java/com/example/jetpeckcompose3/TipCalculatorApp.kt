package com.example.jetpeckcompose3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
@Preview(showSystemUi = true)
fun TipCalculator(){

    val amount= remember {
        mutableStateOf("")
    }

    val personCounter=remember {
        mutableStateOf(1)
    }

    val tipPercentage=remember {
        mutableStateOf(0f)
    }


    Column (modifier = Modifier.fillMaxWidth()){
        TotalHeader(amount =formatTwoDecimalPoints(
            getTotalHeaderAmount(amount.value,
                personCounter.value,
                tipPercentage.value))
        )
        UserInputArea(amount.value,
            amountChange = {amount.value=it },
            personCounter=personCounter.value,
            onAddOrReducePerson = {
                if (it<0){
                    if (personCounter.value != 1){
                        personCounter.value--
                    }

                }
                else{
                    personCounter.value++
                }
            },tipPercentage.value, tipPercentageChange = {
                tipPercentage.value=it
            })
    }
}

@Composable
fun TotalHeader(amount: String) {
    Surface(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp), color = Color.Cyan,
        shape= RoundedCornerShape(8.dp)
    ){
        Column (modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally){


            Text(
                text = "Total Per Person",
                style = TextStyle(color=Color.Black,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,))



            Spacer(modifier = Modifier.height(4.dp))


            Text(modifier = Modifier.padding(12.dp),
                text = "$ $amount",
                style = TextStyle(color = Color.Black,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold))
        }



    }

}





@Composable  // i will amount here and amountChange event will transfer up.
fun UserInputArea(amount: String,
                  amountChange:(String)->Unit,
                  personCounter:Int,
                  onAddOrReducePerson:(Int)-> Unit,
                  tipPercentage:Float,
                  tipPercentageChange:(Float)-> Unit){

    val keyboardController= LocalSoftwareKeyboardController.current


    Surface(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 12.dp){

        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            OutlinedTextField(value = amount, onValueChange = {amountChange.invoke(it)},
                modifier = Modifier.fillMaxWidth(),
                placeholder = {Text(text = "Enter your Amount")},

                keyboardOptions= KeyboardOptions(
                    autoCorrect = true,
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = {
                    keyboardController?.hide()
                })
            )


            if (amount.isNotEmpty()) {

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {

                    Text(text = "Split", style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.fillMaxWidth(.50f))

                    CustomButton(imageVector = Icons.Default.KeyboardArrowUp) {
                        onAddOrReducePerson.invoke(1)
                    }

                    Text(text="${personCounter}", style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(horizontal = 8.dp))

                    CustomButton(imageVector = Icons.Default.KeyboardArrowDown) {
                        onAddOrReducePerson.invoke(-1)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically){
                    Text(text="Tip",style=MaterialTheme.typography.bodyMedium)

                    Spacer(modifier = Modifier.fillMaxWidth(.70f))

                    Text(text = "$ ${formatTwoDecimalPoints(getTipAmount(amount,tipPercentage))}", style = MaterialTheme.typography.bodyMedium)

                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(text="${formatTwoDecimalPoints(tipPercentage.toString())} %", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))

                Slider(value = tipPercentage ,onValueChange={
                    tipPercentageChange.invoke(it)

                }, valueRange = 0f..100f, steps = 5,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .fillMaxWidth())
            }

        }

    }
}



@Composable
fun CustomButton(imageVector: ImageVector, onClick:()->Unit){

    Card (modifier = Modifier
        .wrapContentSize()
        .padding(12.dp)
        .clickable {
       onClick.invoke()
        }, shape = CircleShape
    ){
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .padding(4.dp)
        )
    }
}

