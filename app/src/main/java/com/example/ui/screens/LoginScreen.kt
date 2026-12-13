package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.DangerRed
import com.example.ui.theme.OnBrandYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LoginScreen(
  isRegisterMode: Boolean,
  onLogin: (String) -> Unit,
  onRegister: (String) -> Unit,
  onToggleRegisterMode: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(enabled = isRegisterMode) { onToggleRegisterMode(false) }

  var phone by remember { mutableStateOf("+92 300 0000000") }
  var password by remember { mutableStateOf("demo1234") }
  var confirmPassword by remember { mutableStateOf("demo1234") }
  var referralCode by remember { mutableStateOf("") }
  var passwordVisible by remember { mutableStateOf(false) }
  var errorText by remember { mutableStateOf<String?>(null) }

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(colors = listOf(BrandBlueSoft, PureWhite, PureWhite))
        )
        .windowInsetsPadding(WindowInsets.safeDrawing),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 460.dp)
          .fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 24.dp, vertical = 24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Image(
        painter = painterResource(id = R.drawable.ic_wallet_logo_clean),
        contentDescription = "PakPay Wallet Logo",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(72.dp).clip(RoundedCornerShape(20.dp)),
      )

      Spacer(modifier = Modifier.height(16.dp))

      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "PakPay",
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )
        Spacer(modifier = Modifier.width(8.dp))
        Box(
          modifier =
            Modifier.clip(RoundedCornerShape(50))
              .background(BrandYellow)
              .padding(horizontal = 10.dp, vertical = 3.dp)
        ) {
          Text(
            text = "DEMO",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = OnBrandYellow,
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text =
          if (isRegisterMode) "Create your demo fintech wallet account"
          else "Sign in to access your token wallet",
        style = MaterialTheme.typography.bodyMedium,
        color = TextSecondary,
      )

      Spacer(modifier = Modifier.height(24.dp))

      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Text(
            text = if (isRegisterMode) "Register" else "Login",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
          )

          OutlinedTextField(
            value = phone,
            onValueChange = {
              phone = it
              errorText = null
            },
            label = { Text("Phone Number") },
            placeholder = { Text("+92 3XX XXXXXXX") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Filled.PhoneAndroid,
                contentDescription = "Phone Number",
                tint = BrandBlue,
              )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(14.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BrandBlue,
                unfocusedBorderColor = BorderSubtle,
                focusedLabelColor = BrandBlue,
              ),
            modifier =
              Modifier.fillMaxWidth()
                .testTag(if (isRegisterMode) "register_phone_input" else "login_phone_input"),
          )

          OutlinedTextField(
            value = password,
            onValueChange = {
              password = it
              errorText = null
            },
            label = { Text("Password") },
            placeholder = { Text("Enter password") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = "Password",
                tint = BrandBlue,
              )
            },
            trailingIcon = {
              IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                  imageVector =
                    if (passwordVisible) Icons.Filled.VisibilityOff
                    else Icons.Filled.Visibility,
                  contentDescription = if (passwordVisible) "Hide password" else "Show password",
                  tint = TextMuted,
                )
              }
            },
            singleLine = true,
            visualTransformation =
              if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(14.dp),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BrandBlue,
                unfocusedBorderColor = BorderSubtle,
                focusedLabelColor = BrandBlue,
              ),
            modifier =
              Modifier.fillMaxWidth()
                .testTag(if (isRegisterMode) "register_password_input" else "login_password_input"),
          )

          if (isRegisterMode) {
            OutlinedTextField(
              value = confirmPassword,
              onValueChange = {
                confirmPassword = it
                errorText = null
              },
              label = { Text("Confirm Password") },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Filled.Lock,
                  contentDescription = "Confirm Password",
                  tint = BrandBlue,
                )
              },
              singleLine = true,
              visualTransformation =
                if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
              shape = RoundedCornerShape(14.dp),
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = BrandBlue,
                  unfocusedBorderColor = BorderSubtle,
                  focusedLabelColor = BrandBlue,
                ),
              modifier = Modifier.fillMaxWidth().testTag("register_confirm_password_input"),
            )

            OutlinedTextField(
              value = referralCode,
              onValueChange = { referralCode = it },
              label = { Text("Referral Code (Optional)") },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Filled.CardGiftcard,
                  contentDescription = "Referral Code",
                  tint = BrandBlue,
                )
              },
              singleLine = true,
              shape = RoundedCornerShape(14.dp),
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedBorderColor = BrandBlue,
                  unfocusedBorderColor = BorderSubtle,
                  focusedLabelColor = BrandBlue,
                ),
              modifier = Modifier.fillMaxWidth().testTag("register_referral_input"),
            )
          }

          if (errorText != null) {
            Text(
              text = errorText!!,
              style = MaterialTheme.typography.bodyMedium,
              color = DangerRed,
            )
          }

          Button(
            onClick = {
              if (phone.isBlank() || password.isBlank()) {
                errorText = "Please enter a phone number and password."
              } else if (isRegisterMode && password != confirmPassword) {
                errorText = "Passwords do not match."
              } else if (isRegisterMode) {
                onRegister(phone)
              } else {
                onLogin(phone)
              }
            },
            shape = RoundedCornerShape(14.dp),
            colors =
              ButtonDefaults.buttonColors(containerColor = BrandBlue, contentColor = PureWhite),
            modifier =
              Modifier.fillMaxWidth()
                .height(52.dp)
                .testTag(if (isRegisterMode) "register_submit_button" else "login_button"),
          ) {
            Text(
              text = if (isRegisterMode) "Register" else "Login",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text =
                if (isRegisterMode) "Already have an account? "
                else "Don't have an account? ",
              style = MaterialTheme.typography.bodyMedium,
              color = TextSecondary,
            )
            Text(
              text = if (isRegisterMode) "Login" else "Register",
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.Bold,
              color = BrandBlue,
              modifier =
                Modifier.clip(RoundedCornerShape(8.dp))
                  .clickable {
                    errorText = null
                    onToggleRegisterMode(!isRegisterMode)
                  }
                  .padding(horizontal = 6.dp, vertical = 6.dp)
                  .testTag(if (isRegisterMode) "back_to_login_link" else "register_link"),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Text(
        text = "Demo UI Mode • Dummy balance Rs 0.00",
        style = MaterialTheme.typography.labelSmall,
        color = TextMuted,
      )
    }
  }
}
