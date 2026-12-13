package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.WalletUiState
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.DangerRed
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private data class MineMenuItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val icon: ImageVector,
)

@Composable
fun MineScreen(
  uiState: WalletUiState,
  onNavigateToAccount: () -> Unit,
  onShowInfo: (title: String, subtitle: String, body: String) -> Unit,
  onShowSnackbar: (String) -> Unit,
  onLogout: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val clipboardManager = LocalClipboardManager.current

  val menuItems =
    listOf(
      MineMenuItem("my_profile", "My Profile", "Personal info & verification", Icons.Outlined.PersonOutline),
      MineMenuItem("my_wallet", "My Wallet", "Balance Rs 0.00 • Manage funds", Icons.Outlined.AccountBalanceWallet),
      MineMenuItem("security", "Security", "Password, 2FA & device lock", Icons.Outlined.VerifiedUser),
      MineMenuItem("help_center", "Help Center", "FAQs & customer support", Icons.Outlined.HelpOutline),
      MineMenuItem("about_us", "About Us", "PakPay Demo Wallet v1.0", Icons.Outlined.Info),
    )

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Profile Header Card (Photo, Name, Phone Number, User ID)
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(22.dp))
          .background(Brush.linearGradient(colors = listOf(BrandBlue, BrandBlueDark)))
          .padding(20.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_profile_avatar_1797154186269),
          contentDescription = "Profile Photo",
          contentScale = ContentScale.Crop,
          modifier =
            Modifier.size(72.dp)
              .clip(CircleShape)
              .border(2.5.dp, BrandYellow, CircleShape),
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = uiState.userName,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = PureWhite,
            modifier = Modifier.testTag("mine_user_name"),
          )
          Text(
            text = uiState.phoneNumber,
            style = MaterialTheme.typography.bodyMedium,
            color = PureWhite.copy(alpha = 0.9f),
            modifier = Modifier.testTag("mine_phone_number"),
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier =
                Modifier.clip(RoundedCornerShape(8.dp))
                  .background(PureWhite.copy(alpha = 0.16f))
                  .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
              Text(
                text = "User ID: ${uiState.userId}",
                style = MaterialTheme.typography.labelSmall,
                color = BrandBlueLight,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.testTag("mine_user_id"),
              )
            }
            IconButton(
              onClick = {
                clipboardManager.setText(AnnotatedString(uiState.userId))
                onShowSnackbar("User ID ${uiState.userId} copied")
              },
              modifier = Modifier.size(34.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.ContentCopy,
                contentDescription = "Copy User ID",
                tint = BrandYellow,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }
      }
    }

    // 2. Menu List: My Profile, My Wallet, Security, Help Center, About Us
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = PureWhite),
      border = BorderStroke(1.dp, BorderSubtle),
      elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        menuItems.forEachIndexed { index, item ->
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clickable {
                  when (item.id) {
                    "my_wallet" -> onNavigateToAccount()
                    "my_profile" ->
                      onShowInfo(
                        "My Profile",
                        uiState.userName,
                        "Name: ${uiState.userName}\nPhone: ${uiState.phoneNumber}\nUser ID: ${uiState.userId}\nStatus: Demo Account",
                      )
                    "security" ->
                      onShowInfo(
                        "Security",
                        "Account Protection",
                        "Login Phone: ${uiState.phoneNumber}\nPassword Protection: Enabled\nTwo-Factor Auth: Available in live version",
                      )
                    "help_center" ->
                      onShowInfo(
                        "Help Center",
                        "24/7 Demo Support",
                        "Need help with token packages, Raast transfers, or referrals?\nCheck our APP Registration & Installation guide on the Home page.",
                      )
                    "about_us" ->
                      onShowInfo(
                        "About Us",
                        "PakPay Fintech Wallet",
                        "PakPay is a modern mobile token wallet UI showcase supporting Raast, JazzCash, and Easypaisa channels.\n\nVersion 1.0.0 (Demo UI)",
                      )
                  }
                }
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .testTag("mine_menu_${item.id}"),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(42.dp).clip(RoundedCornerShape(12.dp)).background(BrandBlueSoft),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = BrandBlue,
                modifier = Modifier.size(22.dp),
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
              )
              Text(
                text = item.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
              contentDescription = "Open ${item.title}",
              tint = BrandBlue,
            )
          }

          if (index < menuItems.lastIndex) {
            HorizontalDivider(
              modifier = Modifier.padding(horizontal = 16.dp),
              thickness = 1.dp,
              color = BorderSubtle,
            )
          }
        }
      }
    }

    // 3. Logout Button in Red
    Button(
      onClick = onLogout,
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(containerColor = DangerRed, contentColor = PureWhite),
      modifier = Modifier.fillMaxWidth().height(54.dp).testTag("mine_logout_button"),
    ) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.Logout,
        contentDescription = "Logout",
        modifier = Modifier.size(20.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = "Logout",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }

    Spacer(modifier = Modifier.height(6.dp))
  }
}
