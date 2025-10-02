package com.ref.rrs.ui.feature.authentication.presentation.login_screen

/*
@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)

        ) {  }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewLoginScreen() {
    RRSTheme {
        LoginScreen()
    }
}*/

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Visibility
import androidx.compose.material3.icons.filled.VisibilityOff
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Replace with your project theme import if available
// import com.example.rrs.ui.theme.RrsTheme
// import com.example.rrs.ui.theme.RrsColors

// --- Brand colors (match your logo) ---
private val RrsOrange = Color(0xFFF39C12)
private val RrsOrangeDark = Color(0xFFB66B00)
private val RrsCream = Color(0xFFFFF7ED)
private val RrsText = Color(0xFF1F2933)

// --- Composable Login screen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false, // optional: let caller control theme usage
    onLogin: (identifier: String, password: String, remember: Boolean) -> Unit = { _, _, _ -> },
    onForgot: () -> Unit = {},
    onSignUp: () -> Unit = {},
    onSso: () -> Unit = {},
    onSocialClick: (provider: SocialProvider) -> Unit = {}
) {
    // Local UI state
    var identifier by remember { mutableStateOf("") } // email or phone
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }

    // simple validation: non-empty
    val loginEnabled = identifier.isNotBlank() && password.isNotBlank()

    Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF6F2EC)) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Top decorative circle
            Box(
                modifier = Modifier
                    .size(360.dp)
                    .offset(x = (-80).dp, y = (-140).dp)
                    .clip(CircleShape)
                    .background(RrsOrange)
            )

            // Content column
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(top = 120.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header / Title
                Column {
                    Text(
                        text = "Login",
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold,
                        color = RrsText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Don't have an account?",
                            color = RrsText.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "sign up",
                            color = RrsOrangeDark,
                            fontSize = 14.sp,
                            modifier = Modifier.clickable { onSignUp() }
                        )
                    }
                }

                // Inputs
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(6.dp))

                    // Identifier (email or phone)
                    OutlinedTextField(
                        value = identifier,
                        onValueChange = { identifier = it },
                        label = { Text("Email or phone") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RrsOrangeDark,
                            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            cursorColor = RrsOrangeDark,
                            focusedTextColor = RrsText,
                            unfocusedTextColor = RrsText,
                            focusedLabelColor = RrsOrangeDark
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Password field
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        singleLine = true,
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RrsOrangeDark,
                            unfocusedBorderColor = RrsOrange.copy(alpha = 0.6f),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            cursorColor = RrsOrangeDark,
                            focusedTextColor = RrsText,
                            unfocusedTextColor = RrsText,
                        ),
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                    contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                    tint = RrsOrangeDark
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        keyboardActions = KeyboardActions(onDone = {
                            if (loginEnabled) onLogin(identifier, password, rememberMe)
                        })
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Remember + Forgot row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = rememberMe,
                                onCheckedChange = { rememberMe = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color.White)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Remember me", color = RrsText.copy(alpha = 0.8f))
                        }

                        Text(
                            text = "Forgot?",
                            color = RrsOrangeDark,
                            modifier = Modifier.clickable { onForgot() }
                        )
                    }
                }

                // CTA area (bottom)
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Login button
                    Button(
                        onClick = { onLogin(identifier, password, rememberMe) },
                        enabled = loginEnabled,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (loginEnabled) RrsOrange else RrsOrange.copy(
                                alpha = 0.5f
                            )
                        )
                    ) {
                        Text(text = "Login", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // OR separator
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Divider(
                            modifier = Modifier.weight(1f),
                            thickness = 1.dp,
                            color = RrsOrange.copy(alpha = 0.12f)
                        )
                        Text(text = "  or  ", color = RrsText.copy(alpha = 0.65f))
                        Divider(
                            modifier = Modifier.weight(1f),
                            thickness = 1.dp,
                            color = RrsOrange.copy(alpha = 0.12f)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // SSO / social row
                    OutlinedButton(
                        onClick = onSso,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White),
                        border = BorderStroke(width = 2.dp, color = RrsOrange.copy(alpha = 0.25f))
                    ) {
                        Text("Login with SSO / Google", color = RrsText)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Social icons row (simple circles + initials as placeholders)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SocialCircle("") { onSocialClick(SocialProvider.Apple) }
                        Spacer(modifier = Modifier.width(18.dp))
                        SocialCircle("f") { onSocialClick(SocialProvider.Facebook) }
                        Spacer(modifier = Modifier.width(18.dp))
                        SocialCircle("G") { onSocialClick(SocialProvider.Google) }
                        Spacer(modifier = Modifier.width(18.dp))
                        SocialCircle("t") { onSocialClick(SocialProvider.Twitter) }
                    }
                }
            }
        }
    }
}

@Composable
private fun SocialCircle(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(Color.White)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = RrsOrangeDark, fontWeight = FontWeight.Bold)
    }
}

enum class SocialProvider { Apple, Facebook, Google, Twitter }

// ---------------- Preview ----------------
@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun LoginScreenPreview() {
    // If you have RrsTheme, wrap with it:
    // RrsTheme { LoginScreen(onLogin = {a,b,c->}) }
    LoginScreen(
        onLogin = { _, _, _ -> },
        onForgot = {},
        onSignUp = {},
        onSso = {},
        onSocialClick = {})
}