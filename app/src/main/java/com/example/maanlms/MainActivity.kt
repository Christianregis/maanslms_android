package com.example.maanlms


import android.adservices.adselection.SetAppInstallAdvertisersRequest
import android.annotation.SuppressLint
import android.graphics.Paint
import android.os.Bundle
import android.view.GestureDetector
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.maanlms.ui.theme.BackgroundScreen
import com.example.maanlms.ui.theme.CardBackground
import com.example.maanlms.ui.theme.InputText
import com.example.maanlms.ui.theme.LabelText
import com.example.maanlms.ui.theme.LinkText
import com.example.maanlms.ui.theme.MaanLMSTheme
import com.example.maanlms.ui.theme.OrangeLight
import com.example.maanlms.ui.theme.PlaceholderText
import com.example.maanlms.ui.theme.Purple40
import com.example.maanlms.ui.theme.Purple80
import com.example.maanlms.ui.theme.RedPink
import com.example.maanlms.ui.theme.TextFieldBorderActive
import com.example.maanlms.ui.theme.TextFieldBorderInactive
import com.example.maanlms.ui.theme.TitleText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaanLMSTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ){
                    composable("home") {
                        HomeScreen(navController)
                    }
                    composable("primaryPage") {
                        PrimaryPage(navController)
                    }
                    composable("secondaryPage") {
                        SecondaryPage(navController)
                    }
                    composable("threePage") {
                        ThreePage(navController)
                    }
                    composable("loginPage") {
                        LoginPage(navController)
                    }
                    composable ("signUpPage"){
                        SignUpPage(navController)
                    }
                    composable("forgotPasswordPage") {
                        ForgotPasswordPage(navController)
                    }
                    composable("phoneVerificationPage") {
                        PhoneVerificationPage(navController)
                    }
                    composable("userHomePage") {
                        UserHomePage(navController)
                    }
                    composable("allCategoriesPage") {
                        AllCategoriesPage(navController)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController,modifier : Modifier = Modifier){
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFF9A3C),
                        Color(0xFFFF5F6D)
                    )
                )
            ),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = modifier.fillMaxSize()
        ){
            Box(
                modifier = modifier
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFFF6EC),
                                Color(0xFFFFE1D6)
                            )
                        ), shape = RoundedCornerShape(100.dp)
                    )
                    .padding(35.dp)
            ){
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icons8_chapeau_de_diplome),
                        tint = Color.Unspecified,
                        contentDescription = null,
                        modifier = modifier.size(90.dp)
                    )
                    Text(
                        text = "MAANS LMS",
                        fontStyle = FontStyle.Normal,
                        fontWeight = FontWeight.Bold,
                        fontSize = 25.sp,
                        color = Color.DarkGray,
                    )
                }
            }
        }
        Box(
            modifier = modifier.align(Alignment.BottomCenter)
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = modifier.padding(bottom = 50.dp)
            ) {
                Text(
                    text = "LEARNING MANAGEMENT",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal
                )
                Text(
                    text = "Version 10.0",
                    color = Color.White,
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp
                )
                Spacer(
                    modifier = modifier.height(5.dp),
                )
                TextButton(
                    onClick = {
                        navController.navigate("primaryPage")
                    }
                ) {
                    Text(
                        text = "Continuer",
                        fontWeight = FontWeight.W500,
                        fontSize = 13.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun PrimaryPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, end = 10.dp)
            ) {
                TextButton(
                    onClick = {
                        navController.navigate("loginPage")
                    }
                ) {
                    Text(
                        text = "Skip",
                        color = Color.DarkGray,
                        fontWeight = FontWeight.W400,
                        fontSize = 15.sp,
                        fontStyle = FontStyle.Normal
                    )
                }
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFF4EE),
                            Color(0xFFFFF8F4)
                        )
                    )
                )
        ){
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier.padding(top = 80.dp).verticalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(R.drawable.icone_page1),
                    contentDescription = null,
                    modifier = modifier.padding(horizontal = 5.dp)
                )
                Spacer(
                    modifier = modifier.height(25.dp)
                )
                Text(
                    text = "Welcome to MAANS LMS",
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0XFF2E2E2E)
                )
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Text(
                    text = "Decouvrez un univers riche de connaissance et de developpement. Le meilleur outil d'apprentissage est a votre main et n'attend plus que vous",
                    modifier = modifier.padding(horizontal = 5.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6B6B6B)
                )
            }
            IconButton(
                onClick = {
                    navController.navigate("secondaryPage")
                },
                modifier = modifier
                    .padding(bottom = 45.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFF8A3D),
                                Color(0xffff4D4D)
                            )
                        ), shape = RoundedCornerShape(100.dp)
                    )
                    .align(Alignment.BottomCenter)
                    .padding(30.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.icons8_double_droite),
                    tint = Color.White,
                    contentDescription = null,
                    modifier = modifier.size(50.dp)
                )
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun SecondaryPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, end = 10.dp)
            ) {
                TextButton(
                    onClick = {
                        navController.navigate("loginPage")
                    }
                ) {
                    Text(
                        text = "Skip",
                        color = Color.DarkGray,
                        fontWeight = FontWeight.W400,
                        fontSize = 15.sp,
                        fontStyle = FontStyle.Normal
                    )
                }
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFF1EB),
                            Color(0xFFFDE6DE)
                        )
                    )
                )
        ){
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier.padding(top = 80.dp).verticalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_page2),
                    contentDescription = null,
                    modifier = modifier.padding(horizontal = 5.dp)
                )
                Spacer(
                    modifier = modifier.height(25.dp)
                )
                Text(
                    text = "Explore Your New Skill",
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0XFF2E2E2E)
                )
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Text(
                    text = "En utilisant notre application, vous avez la possibilite d'explorer de nouvelles competences et agrandrir son experience professionnelle. Allez Y !",
                    modifier = modifier.padding(horizontal = 5.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6B6B6B)
                )
            }
            IconButton(
                onClick = {
                    navController.navigate("threePage")
                },
                modifier = modifier
                    .padding(bottom = 45.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFF8A3D),
                                Color(0xffff4D4D)
                            )
                        ), shape = RoundedCornerShape(100.dp)
                    )
                    .align(Alignment.BottomCenter)
                    .padding(30.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.icons8_double_droite),
                    tint = Color.White,
                    contentDescription = null,
                    modifier = modifier.size(50.dp)
                )
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ThreePage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp, end = 10.dp)
            ) {
                TextButton(
                    onClick = {
                        navController.navigate("loginPage")
                    }
                ) {
                    Text(
                        text = "Skip",
                        color = Color.DarkGray,
                        fontWeight = FontWeight.W400,
                        fontSize = 15.sp,
                        fontStyle = FontStyle.Normal
                    )
                }
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFF3EC),
                            Color(0xFFFCEAE)
                        )
                    )
                )
        ){
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier.padding(top = 80.dp).verticalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_page3),
                    contentDescription = null,
                    modifier = modifier.padding(horizontal = 5.dp)
                )
                Spacer(
                    modifier = modifier.height(25.dp)
                )
                Text(
                    text = "Ready To Find A Course?",
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0XFF2E2E2E)
                )
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Text(
                    text = "Vous etes sur la derniere etape pour apprendre. En appuiyant sur le bouton next, vous allez vous connecter ou creer compte de commencer l'aventure.",
                    modifier = modifier.padding(horizontal = 5.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6B6B6B)
                )
            }
            IconButton(
                onClick = {
                    navController.navigate("loginPage")
                },
                modifier = modifier
                    .padding(bottom = 45.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFF8A3D),
                                Color(0xffff4D4D)
                            )
                        ), shape = RoundedCornerShape(100.dp)
                    )
                    .align(Alignment.BottomCenter)
                    .padding(30.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.icons8_double_droite),
                    tint = Color.White,
                    contentDescription = null,
                    modifier = modifier.size(50.dp)
                )
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginPage(navController: NavController, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = modifier.padding(top = 30.dp, start = 15.dp)
            ) {
                IconButton(
                    onClick = {
                        navController.navigate("home")
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = null,
                        tint = Color.DarkGray,
                    )
                }
                Text(
                    text = "Log In",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    fontStyle = FontStyle.Normal,

                )
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(color = BackgroundScreen)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .padding(top = 50.dp)
                    .fillMaxSize().verticalScroll(rememberScrollState())
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = CardDefaults.shape,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icons8_chapeau_de_diplome),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(100.dp)
                        )
                        Text(
                            text = "MAANS LMS",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Normal,
                            color = TitleText
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                        modifier = modifier.padding(15.dp)
                    ) {
                        Text(
                            text = "Email",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var email by remember { mutableStateOf("") }

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = {
                                Text(
                                    text = "Email"
                                )
                            },
                            placeholder = { Text("allison@gmail.com") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            )
                        )
                        Spacer(
                            modifier = modifier.height(10.dp)
                        )
                        Text(
                            text = "Password",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var password by remember { mutableStateOf("") }

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = {
                                Text(
                                    text = "Password"
                                )
                            },
                            placeholder = { Text(" . . . .") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            ),
                        )
                    }
                    Spacer(
                        modifier = modifier.height(5.dp),
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(15.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            var checked by remember { mutableStateOf(false) }
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { checked = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = LinkText,
                                    uncheckedColor = PlaceholderText
                                ),
                            )
                            Text(
                                text = "Keep me signed in",
                                color = LabelText,
                                fontSize = 15.sp,
                                fontStyle = FontStyle.Normal
                            )
                        }
                        TextButton(
                            onClick = {
                                navController.navigate("forgotPasswordPage")
                            }
                        ) {
                            Text(
                                text = "Forgot password ?",
                                fontWeight = FontWeight.Normal,
                                fontSize = 15.sp,
                                color = LabelText,
                            )
                        }
                    }
                    Spacer(
                        modifier = modifier.height(5.dp)
                    )
                    Button(
                        onClick = {
                            navController.navigate("userHomePage")
                        },
                        colors = ButtonDefaults.buttonColors(
                            contentColor = CardBackground,
                            containerColor = OrangeLight
                        ),
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                            .size(60.dp)
                            .padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = "Log In",
                            fontWeight = FontWeight.W500,
                            fontStyle = FontStyle.Normal,
                            fontSize = 18.sp
                        )
                    }
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                ) {
                    Box(
                        modifier = modifier
                            .width(100.dp)
                            .background(color = LabelText, shape = RoundedCornerShape(50.dp))
                            .size(5.dp)
                    )
                    Text(
                        text = "Or Login With",
                        color = LabelText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Normal
                    )
                    Box(
                        modifier = modifier
                            .width(100.dp)
                            .background(color = LabelText, shape = RoundedCornerShape(50.dp))
                            .size(5.dp)
                    )
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icons_google),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                    Spacer(
                        modifier = modifier.width(10.dp)
                    )
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.facebook),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                    Spacer(
                        modifier = modifier.width(10.dp)
                    )
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.twitter),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "You haven't an account ?",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    TextButton(
                        onClick = {
                            navController.navigate("signUpPage")
                        }
                    ) {
                        Text(
                            text = "Sign Up",
                            color = OrangeLight,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun SignUpPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = modifier.padding(top = 30.dp, start = 15.dp)
            ) {
                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = null,
                        tint = Color.DarkGray,
                    )
                }
                Text(
                    text = "Sign Up",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    fontStyle = FontStyle.Normal,
                )
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(color = BackgroundScreen)
        ){
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .padding(top = 50.dp)
                    .fillMaxSize().verticalScroll(rememberScrollState())
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = CardDefaults.shape,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icons8_chapeau_de_diplome),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(50.dp)
                        )
                        Text(
                            text = "MAANS LMS",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Normal,
                            color = TitleText
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                        modifier = modifier.padding(15.dp)
                    ) {
                        Text(
                            text = "Full Name",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var fullName by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = {fullName =it},
                            label = {Text(
                                text = "Full Name"
                            )},
                            placeholder = {Text("allison")},
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Text,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            )
                        )
                        Spacer(
                            modifier = modifier.height(10.dp)
                        )
                        Text(
                            text = "Mobile Number",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var mobilePhone by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = mobilePhone,
                            onValueChange = {mobilePhone =it},
                            label = {Text(
                                text = "Mobile Number"
                            )},
                            placeholder = {Text("1586 4585 8745")},
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            )
                        )
                        Spacer(
                            modifier = modifier.height(10.dp)
                        )
                        Text(
                            text = "Email",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var email by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = email,
                            onValueChange = {email =it},
                            label = {Text(
                                text = "Email"
                            )},
                            placeholder = {Text("allison@gmail.com")},
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            )
                        )
                        Spacer(
                            modifier = modifier.height(10.dp)
                        )
                        Text(
                            text = "Password",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var password by remember { mutableStateOf("") }

                        OutlinedTextField(
                            value = password,
                            onValueChange = {password = it},
                            label = {Text(
                                text = "Password"
                            )},
                            placeholder = {Text(" . . . .")},
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            ),
                        )
                    }
                    Spacer(
                        modifier = modifier.height(5.dp)
                    )
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(contentColor = CardBackground, containerColor = OrangeLight),
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                            .size(60.dp)
                            .padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = "Sign Up",
                            fontWeight = FontWeight.W500,
                            fontStyle = FontStyle.Normal,
                            fontSize = 18.sp
                        )
                    }
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                ) {
                    Box(
                        modifier = modifier
                            .width(100.dp)
                            .background(color = LabelText, shape = RoundedCornerShape(50.dp))
                            .size(5.dp)
                    )
                    Text(
                        text = "Or Signup With",
                        color = LabelText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Normal
                    )
                    Box(
                        modifier = modifier
                            .width(100.dp)
                            .background(color = LabelText, shape = RoundedCornerShape(50.dp))
                            .size(5.dp)
                    )
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.icons_google),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                    Spacer(
                        modifier = modifier.width(10.dp)
                    )
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.facebook),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                    Spacer(
                        modifier = modifier.width(10.dp)
                    )
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(containerColor = CardBackground),
                        modifier = modifier
                            .background(
                                color = Color.Unspecified,
                                shape = RoundedCornerShape(15.dp)
                            )
                            .size(75.dp)

                    ) {
                        Icon(
                            painter = painterResource(R.drawable.twitter),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = modifier.size(40.dp)
                        )
                    }
                }
                Spacer(
                    modifier = modifier.height(10.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "You have already an account ?",
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    )
                    TextButton(
                        onClick = {
                            navController.navigate("logInPage")
                        }
                    ) {
                        Text(
                            text = "Log In",
                            color = OrangeLight,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ForgotPasswordPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = modifier.padding(top = 30.dp, start = 15.dp)
            ) {
                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = null,
                        tint = Color.DarkGray,
                    )
                }
                Text(
                    text = "Forgot Password",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    fontStyle = FontStyle.Normal,
                )
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(color = BackgroundScreen)
                .padding(top = 80.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .padding(top = 50.dp)
                    .fillMaxSize().verticalScroll(rememberScrollState())
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = CardDefaults.shape,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                        modifier = modifier.padding(15.dp)
                    ) {
                        Text(
                            text = "Mobile Number",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        var email by remember { mutableStateOf("") }

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = {
                                Text(
                                    text = "Mobile Number"
                                )
                            },
                            placeholder = { Text("1558 4585 8745") },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone,
                            ),
                            modifier = modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = TextFieldBorderActive,
                                unfocusedBorderColor = TextFieldBorderInactive,
                            )
                        )
                        Spacer(
                            modifier = modifier.height(10.dp)
                        )
                    }
                    Button(
                        onClick = {
                            navController.navigate("phoneVerificationPage")
                        },
                        colors = ButtonDefaults.buttonColors(
                            contentColor = CardBackground,
                            containerColor = OrangeLight
                        ),
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                            .size(60.dp)
                            .padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = "Reset Password",
                            fontWeight = FontWeight.W500,
                            fontStyle = FontStyle.Normal,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun PhoneVerificationPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = modifier.padding(top = 30.dp, start = 15.dp)
            ) {
                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = null,
                        tint = Color.DarkGray,
                    )
                }
                Text(
                    text = "Forgot Password",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    fontStyle = FontStyle.Normal,
                )
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(color = BackgroundScreen)
                .padding(top = 80.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .padding(top = 50.dp)
                    .fillMaxSize().verticalScroll(rememberScrollState())
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = CardDefaults.shape,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                        modifier = modifier.padding(15.dp)
                    ) {
                        Text(
                            text = "We have sent code to your number",
                            textAlign = TextAlign.Start,
                            color = LabelText,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "(+1) 1586 4585 8745",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            fontStyle = FontStyle.Normal,
                            color = Color.LightGray,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier
                                .fillMaxWidth()
                                .padding(5.dp)
                        ) {
                            var number1 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number1,
                                onValueChange = { number1 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                )
                            )
                            var number2 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number2,
                                onValueChange = { number2 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                )
                                )
                            var number3 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number3,
                                onValueChange = { number3 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                )
                            )
                            var number4 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number4,
                                onValueChange = { number4 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                ),
                            )
                            var number5 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number5,
                                onValueChange = { number5 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                )
                            )
                            var number6 by remember { mutableStateOf("") }
                            OutlinedTextField(
                                value = number6,
                                onValueChange = { number6 = it },
                                maxLines = 1,
                                minLines = 1,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = modifier.size(50.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedBorderColor = TextFieldBorderInactive,
                                    focusedBorderColor = TextFieldBorderActive
                                )
                            )
                        }
                    }
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            contentColor = CardBackground,
                            containerColor = OrangeLight
                        ),
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                            .size(60.dp)
                            .padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = "Verify",
                            fontWeight = FontWeight.W500,
                            fontStyle = FontStyle.Normal,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UserHomePage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = {
            Box(
                modifier = modifier.fillMaxWidth().padding(10.dp).background(color = Color.White, shape = RoundedCornerShape(25.dp)).padding(top = 30.dp)
            ){
                Row(
                   verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.Center,
                        modifier = modifier.padding(top = 20.dp, start = 20.dp, bottom = 20.dp)
                    ) {
                        Text(
                            text = "Hi, Allisson",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            fontStyle = FontStyle.Normal,
                            textAlign = TextAlign.Start
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Text(
                            text = "Find a source you want to learn!",
                            fontWeight = FontWeight.W500,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            color = Color.LightGray,
                            textAlign = TextAlign.Start
                        )
                    }
                    IconButton(
                        onClick = {},
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = PlaceholderText,
                            contentColor = Purple40,
                        ),
                        modifier = modifier.background(color = PlaceholderText, shape = RoundedCornerShape(15.dp))
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.bell),
                            contentDescription = null,
                            tint = Purple40,
                            modifier = modifier.size(20.dp)

                        )
                    }
                }
            }
        },
        bottomBar = {
            Box (
                modifier = modifier
                    .fillMaxWidth()
                    .background(color = Color.White, shape = RoundedCornerShape(25.dp)),

            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                        .padding(vertical = 23.dp)
                ) {
                    IconButton(
                        onClick = {},
                        modifier = modifier.width(100.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.document),
                                contentDescription = null,
                                tint = OrangeLight,
                                modifier = modifier.size(25.dp)
                            )
                            Spacer(
                                modifier = modifier.width(5.dp)
                            )
                            Column (
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ){
                                Text(
                                    text = "Home",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontStyle = FontStyle.Normal,
                                    color = OrangeLight
                                )
                            }
                        }
                    }
                    IconButton(
                        onClick = {},
                        modifier = modifier.size(25.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.document),
                            contentDescription = null,
                            tint = LabelText,
                        )
                    }
                    IconButton(
                        onClick = {},
                        modifier = modifier.size(25.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.heart),
                            contentDescription = null,
                            tint = LabelText,
                        )
                    }
                    IconButton(
                        onClick = {},
                        modifier = modifier.size(25.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.chat),
                            contentDescription = null,
                            tint = LabelText,
                        )
                    }
                    IconButton(
                        onClick = {},
                        modifier = modifier.size(25.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.people),
                            contentDescription = null,
                            tint = LabelText,
                        )
                    }
                }
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
            modifier = modifier.padding(10.dp).verticalScroll(rememberScrollState()).padding(top = 150.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.fillMaxWidth()
            ) {
                var searchText by  remember { mutableStateOf("") }
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it},
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor =  TextFieldBorderInactive,
                        focusedBorderColor = TextFieldBorderActive,
                        unfocusedBorderColor = TextFieldBorderInactive
                    ),
                    maxLines = 1,
                    placeholder = {
                        Text(
                            text = "Search",
                            color = Color.DarkGray
                        )
                    },
                    modifier = modifier.width(310.dp),
                    suffix = {
                        IconButton(
                            onClick = {},
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = TextFieldBorderInactive,
                            ),
                            modifier = modifier.size(20.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.search),
                                contentDescription = null,
                                tint = Color.DarkGray,
                            )
                        }
                    }
                )
                Spacer(
                    modifier = modifier.width(15.dp)
                )
                IconButton(
                    onClick = {},
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = Color.White,
                        containerColor = OrangeLight
                    ),
                    modifier = modifier.size(50.dp).background(color = OrangeLight, shape = RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.settings_sliders),
                        contentDescription = null,
                        modifier = modifier.size(30.dp)
                    )
                }
            }
            Spacer(
                modifier = modifier.height(10.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.padding(horizontal = 10.dp).fillMaxWidth()
            ) {
                Text(
                    text = "Categories",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = InputText,
                )
                TextButton(
                    onClick = {
                        navController.navigate("allCategoriesPage")
                    },

                ) {
                    Text(
                        text = "See All",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.DarkGray
                    )
                }
            }
            Spacer(
                modifier = modifier.height(5.dp)
            )
            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
            ) {
                TextButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedPink,
                    ),
                    modifier = modifier.width(180.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.code),
                            contentDescription = null,
                            modifier = modifier.size(40.dp).background(color = Color.Unspecified, shape = RoundedCornerShape(20.dp))
                            )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Text(
                            text = "Development",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                        )
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                TextButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple80,
                    ),
                    modifier = modifier.width(180.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.torch),
                            contentDescription = null,
                            modifier = modifier.size(40.dp).background(color = Color.Unspecified, shape = RoundedCornerShape(20.dp))
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Text(
                            text = "Marketing",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                            color = Color.DarkGray
                        )
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                TextButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedPink,
                    ),
                    modifier = modifier.width(180.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.code),
                            contentDescription = null,
                            modifier = modifier.size(40.dp).background(color = Color.Unspecified, shape = RoundedCornerShape(20.dp))
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Text(
                            text = "Healthy",
                            fontWeight = FontWeight.Normal,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                        )
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                TextButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedPink,
                    ),
                    modifier = modifier.width(180.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.code),
                            contentDescription = null,
                            modifier = modifier.size(40.dp).background(color = Color.Unspecified, shape = RoundedCornerShape(20.dp))
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Text(
                            text = "Development",
                            fontWeight = FontWeight.Normal,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                        )
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                TextButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedPink,
                    ),
                    modifier = modifier.width(180.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = modifier.fillMaxWidth()
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.code),
                            contentDescription = null,
                            modifier = modifier.size(40.dp).background(color = Color.Unspecified, shape = RoundedCornerShape(20.dp))
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Text(
                            text = "Development",
                            fontWeight = FontWeight.Normal,
                            fontSize = 15.sp,
                            fontStyle = FontStyle.Normal,
                        )
                    }
                }
            }
            Spacer(
                modifier = modifier.height(10.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.padding(horizontal = 10.dp).fillMaxWidth()
            ) {
                Text(
                    text = "Popular Course",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = InputText,
                )
                TextButton(
                    onClick = {},

                    ) {
                    Text(
                        text = "See All",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.DarkGray
                    )
                }
            }
            Spacer(
                modifier = modifier.height(10.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 5.dp).horizontalScroll(rememberScrollState())
            ) {
                Card(
                    shape = RoundedCornerShape(10.dp),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),

                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                    ) {
                        Image(
                            painter = painterResource(R.drawable.user2),
                            contentDescription = null,
                            modifier = modifier.size(200.dp).padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Text(
                            text = "User interface Design",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Text(
                            text = "By Tarlmar Talmer",
                            fontSize = 10.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier.fillMaxWidth().padding(horizontal = 5.dp, vertical = 5.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.document),
                                    tint = OrangeLight,
                                    contentDescription = null,
                                    modifier = modifier.size(20.dp)
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "27 Tutorials",
                                    color = Color.DarkGray,
                                    fontSize = 12.sp,
                                )
                            }
//                            Text(
//                                text = "4.5",
//                                color = Color.DarkGray,
//                                fontSize = 12.sp,
//                                textAlign = TextAlign.End
//                            )
                        }
                    }
                }
                Spacer(
                        modifier = modifier.width(10.dp)
                        )
                Card(
                    shape = RoundedCornerShape(10.dp),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),

                    ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                    ) {
                        Image(
                            painter = painterResource(R.drawable.icone_page1),
                            contentDescription = null,
                            modifier = modifier.size(200.dp).padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Text(
                            text = "Digital Marketing",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Text(
                            text = "By Salma Steve",
                            fontSize = 10.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier.fillMaxWidth().padding(horizontal = 5.dp, vertical = 5.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.document),
                                    tint = OrangeLight,
                                    contentDescription = null,
                                    modifier = modifier.size(20.dp)
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "27 Tutorials",
                                    color = Color.DarkGray,
                                    fontSize = 12.sp,
                                )
                            }
//                            Text(
//                                text = "4.5",
//                                color = Color.DarkGray,
//                                fontSize = 12.sp,
//                                textAlign = TextAlign.End
//                            )
                        }
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                Card(
                    shape = RoundedCornerShape(10.dp),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),

                    ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start,
                    ) {
                        Image(
                            painter = painterResource(R.drawable.logo_page3),
                            contentDescription = null,
                            modifier = modifier.size(200.dp).padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Text(
                            text = "Android Development",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Text(
                            text = "By Emma",
                            fontSize = 10.sp,
                            color = Color.DarkGray,
                            modifier = modifier.padding(horizontal = 5.dp)
                        )
                        Spacer(
                            modifier = modifier.height(5.dp)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier.fillMaxWidth().padding(horizontal = 5.dp, vertical = 5.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.document),
                                    tint = OrangeLight,
                                    contentDescription = null,
                                    modifier = modifier.size(20.dp)
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "27 Tutorials",
                                    color = Color.DarkGray,
                                    fontSize = 12.sp,
                                )
                            }
//                            Text(
//                                text = "4.5",
//                                color = Color.DarkGray,
//                                fontSize = 12.sp,
//                                textAlign = TextAlign.End
//                            )
                        }
                    }
                }

            }
            Spacer(
                modifier = modifier.height(10.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.padding(horizontal = 10.dp).fillMaxWidth()
            ) {
                Text(
                    text = "Best Instructor",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = InputText,
                )
                TextButton(
                    onClick = {},

                    ) {
                    Text(
                        text = "See All",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.DarkGray
                    )
                }
            }
            Spacer(
                modifier = modifier.height(5.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = modifier.padding(horizontal = 10.dp).padding(bottom = 150.dp).horizontalScroll(rememberScrollState())
            ) {
                Card(
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                    modifier = modifier.size(200.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,

                    ) {
                        Image(
                            painter = painterResource(R.drawable.user3),
                            contentDescription = null,
                            modifier = modifier.height(200.dp)
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Column(
                            verticalArrangement = Arrangement.Top,
                            horizontalAlignment = Alignment.End,
                            modifier = modifier.fillMaxHeight().padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = "Albert Flores",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = "Lifestyle",
                                color = Color.LightGray,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.W500,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "20k",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Students",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "17",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Courses",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Text(
                                text = "(4.9)",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(
                    modifier.width(10.dp)
                )
                Card(
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                    modifier = modifier.size(200.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,

                        ) {
                        Image(
                            painter = painterResource(R.drawable.user1),
                            contentDescription = null,
                            modifier = modifier.height(200.dp)
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Column(
                            verticalArrangement = Arrangement.Top,
                            horizontalAlignment = Alignment.End,
                            modifier = modifier.fillMaxHeight().padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = "Albert Flores",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = "Lifestyle",
                                color = Color.LightGray,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.W500,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "20k",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Students",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "17",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Courses",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Text(
                                text = "(4.9)",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(
                    modifier = modifier.width(10.dp)
                )
                Card(
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                    modifier = modifier.size(200.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,

                        ) {
                        Image(
                            painter = painterResource(R.drawable.user3),
                            contentDescription = null,
                            modifier = modifier.height(200.dp)
                        )
                        Spacer(
                            modifier = modifier.width(5.dp)
                        )
                        Column(
                            verticalArrangement = Arrangement.Top,
                            horizontalAlignment = Alignment.End,
                            modifier = modifier.fillMaxHeight().padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = "Albert Flores",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = "Lifestyle",
                                color = Color.LightGray,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.W500,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "20k",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Students",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "17",
                                    color = Color.DarkGray,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(
                                    modifier = modifier.width(5.dp)
                                )
                                Text(
                                    text = "Courses",
                                    fontSize = 15.sp,
                                    color = Color.LightGray,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Text(
                                text = "(4.9)",
                                color = Color.DarkGray,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AllCategoriesPage(navController: NavController, modifier: Modifier = Modifier){
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = {
            Box(
                modifier = modifier.fillMaxWidth().padding(10.dp).background(color = Color.White, shape = RoundedCornerShape(25.dp)).padding(top = 30.dp)
            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = {},
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_arrow_back_24),
                            contentDescription = null,
                        )
                    }
                }
            }
        }
    ) {

    }
}
@Composable
fun HomeScreenPreview() {
    MaanLMSTheme() {
        val navController = rememberNavController()
        HomeScreen(navController)
    }
}