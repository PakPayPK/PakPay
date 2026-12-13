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
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.LockReset
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.ui.components.RaastLogoBadge
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private data class AccountMenuItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val icon: ImageVector,
  val modalBody: String,
)

@Composable
fun AccountScreen(
  uiState: WalletUiState,
  onShowInfo: (title: String, subtitle: String, body: String) -> Unit,
  onShowSnackbar: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val clipboardManager = LocalClipboardManager.current

  val menuItems =
    listOf(
      AccountMenuItem(
        id = "my_orders",
        title = "My Orders",
        subtitle = "View token purchase & sell orders",
        icon = Icons.Outlined.ReceiptLong,
        modalBody = "You have 0 active orders. Demo order balance is Rs 0.00.",
      ),
      AccountMenuItem(
        id = "transaction_history",
        title = "Transaction History",
        subtitle = "Deposits, withdrawals & rewards",
        icon = Icons.Outlined.SwapVert,
        modalBody = "No transactions recorded yet in this demo wallet (Total: Rs 0.00).",
      ),
      AccountMenuItem(
        id = "bank_details",
        title = "Bank Details",
        subtitle = "Linked Raast IBAN & mobile accounts",
        icon = Icons.Outlined.AccountBalance,
        modalBody = "Raast ID / IBAN: Not linked yet (Demo).\nAdd a bank or mobile wallet in production.",
      ),
      AccountMenuItem(
        id = "change_password",
        title = "Change Password",
        subtitle = "Update login & transaction PIN",
        icon = Icons.Outlined.LockReset,
        modalBody = "Demo security settings: Password updates are disabled in UI demo mode.",
      ),
    )

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Account Header Card with Profile Circle, User ID, Balance Rs 0.00, Small Raast Logo
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(22.dp))
          .background(Brush.linearGradient(colors = listOf(BrandBlue, BrandBlueDark)))
          .padding(20.dp)
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
              painter = painterResource(id = R.drawable.img_profile_avatar_1797154186269),
              contentDescription = "User Profile Circle",
              contentScale = ContentScale.Crop,
              modifier =
                Modifier.size(56.dp)
                  .clip(CircleShape)
                  .border(2.dp, BrandYellow, CircleShape),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Text(
                text = uiState.userName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = PureWhite,
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "User ID: ${uiState.userId}",
                  style = MaterialTheme.typography.bodyMedium,
                  color = BrandBlueLight,
                  modifier = Modifier.testTag("account_user_id"),
                )
                IconButton(
                  onClick = {
                    clipboardManager.setText(AnnotatedString(uiState.userId))
                    onShowSnackbar("User ID ${uiState.userId} copied")
                  },
                  modifier = Modifier.size(32.dp),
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

          RaastLogoBadge(compact = true)
        }

        HorizontalDivider(color = PureWhite.copy(alpha = 0.16f))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Bottom,
        ) {
          Column {
            Text(
              text = "Total Balance",
              style = MaterialTheme.typography.labelMedium,
              color = BrandBlueLight,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = uiState.balanceDisplay,
              style = MaterialTheme.typography.displayLarge,
              fontWeight = FontWeight.Bold,
              color = PureWhite,
              modifier = Modifier.testTag("account_total_balance"),
            )
          }

          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(10.dp))
                .background(PureWhite.copy(alpha = 0.14f))
                .padding(horizontal = 10.dp, vertical = 6.dp)
          ) {
            Text(
              text = "Verified Demo",
              style = MaterialTheme.typography.labelSmall,
              color = BrandYellow,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }
      }
    }

    // 2. Deposit & Withdraw Buttons
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Button(
        onClick = {
          onShowInfo(
            "Deposit Funds",
            "Raast / JazzCash / Easypaisa",
            "Minimum deposit: Rs 100.00\nDemo Balance: Rs 0.00\n\nSelect Raast instant transfer to top up your wallet in live mode.",
          )
        },
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = BrandBlue, contentColor = PureWhite),
        modifier = Modifier.weight(1f).height(52.dp).testTag("account_deposit_button"),
      ) {
        Icon(
          imageVector = Icons.Filled.ArrowDownward,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Deposit",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      }

      OutlinedButton(
        onClick = {
          onShowInfo(
            "Withdraw Funds",
            "Instant Raast Payout",
            "Available to withdraw: Rs 0.00\n\nLink your bank IBAN in Bank Details before submitting a withdrawal request.",
          )
        },
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, BrandBlue),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = PureWhite, contentColor = BrandBlue),
        modifier = Modifier.weight(1f).height(52.dp).testTag("account_withdraw_button"),
      ) {
        Icon(
          imageVector = Icons.Filled.ArrowUpward,
          contentDescription = null,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Withdraw",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      }
    }

    // 3. Menu List: My Orders, Transaction History, Bank Details, Change Password
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = PureWhite),
      border = BorderStroke(1.dp, BorderSubtle),
      elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
      Column(modifier = Modifier.fillMaxWidth()) {
        menuItems.forEachIndexed { index, item ->
          AccountMenuRow(
            item = item,
            onClick = { onShowInfo(item.title, item.subtitle, item.modalBody) },
          )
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

    Spacer(modifier = Modifier.height(6.dp))
  }
}

@Composable
private fun AccountMenuRow(
  item: AccountMenuItem,
  onClick: () -> Unit,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .testTag("account_menu_${item.id}"),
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
}
