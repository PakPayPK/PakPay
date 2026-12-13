package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.PaymentMethod
import com.example.model.TokenPackage
import com.example.model.WalletUiState
import com.example.ui.components.RaastLogoBadge
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.OnBrandYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun BuyScreen(
  uiState: WalletUiState,
  onSelectPackage: (String) -> Unit,
  onSelectPaymentMethod: (PaymentMethod) -> Unit,
  onConfirmBuy: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Balance Card
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(20.dp))
          .background(Brush.linearGradient(colors = listOf(BrandBlue, BrandBlueDark)))
          .padding(18.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text(
            text = "Current Balance",
            style = MaterialTheme.typography.labelMedium,
            color = BrandBlueLight,
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = uiState.balanceDisplay,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = PureWhite,
            modifier = Modifier.testTag("buy_balance_value"),
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "${uiState.tokenBalanceDisplay} • 1 PKR = 1 Token",
            style = MaterialTheme.typography.bodyMedium,
            color = PureWhite.copy(alpha = 0.85f),
          )
        }
        Box(
          modifier =
            Modifier.size(46.dp)
              .clip(CircleShape)
              .background(PureWhite.copy(alpha = 0.16f)),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.AccountBalanceWallet,
            contentDescription = "Wallet Balance",
            tint = BrandYellow,
            modifier = Modifier.size(24.dp),
          )
        }
      }
    }

    // 2. 6 Token Packages in 2x3 Grid
    Text(
      text = "Select Token Package",
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = TextPrimary,
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      uiState.tokenPackages.chunked(2).forEach { rowPackages ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          rowPackages.forEach { pkg ->
            TokenPackageCard(
              pkg = pkg,
              isSelected = pkg.id == uiState.selectedPackageId,
              onSelect = { onSelectPackage(pkg.id) },
              onBuyNow = {
                onSelectPackage(pkg.id)
                onConfirmBuy()
              },
              modifier = Modifier.weight(1f),
            )
          }
        }
      }
    }

    // 3. Payment Method Selection: Raast, JazzCash, Easypaisa
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = PureWhite),
      border = BorderStroke(1.dp, BorderSubtle),
      elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = "Payment Method",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )

        PaymentMethod.entries.forEach { method ->
          PaymentMethodRow(
            method = method,
            isSelected = method == uiState.selectedPaymentMethod,
            onClick = { onSelectPaymentMethod(method) },
          )
        }
      }
    }

    // 4. Confirm Buy Big Blue Button
    Button(
      onClick = onConfirmBuy,
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(containerColor = BrandBlue, contentColor = PureWhite),
      modifier = Modifier.fillMaxWidth().height(54.dp).testTag("confirm_buy_button"),
    ) {
      Text(
        text = "Confirm Buy",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }

    Spacer(modifier = Modifier.height(6.dp))
  }
}

@Composable
private fun TokenPackageCard(
  pkg: TokenPackage,
  isSelected: Boolean,
  onSelect: () -> Unit,
  onBuyNow: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier =
      modifier
        .clip(RoundedCornerShape(18.dp))
        .clickable(onClick = onSelect)
        .testTag("token_package_${pkg.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = if (isSelected) BrandBlueSoft else PureWhite),
    border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) BrandBlue else BorderSubtle),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 3.dp else 1.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.size(32.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(if (isSelected) BrandBlue else BrandBlueSoft),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.CurrencyExchange,
            contentDescription = null,
            tint = if (isSelected) PureWhite else BrandBlue,
            modifier = Modifier.size(18.dp),
          )
        }
        if (isSelected) {
          Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = "Selected",
            tint = BrandBlue,
            modifier = Modifier.size(20.dp),
          )
        }
      }

      Column {
        Text(
          text = pkg.tokenLabel,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = pkg.priceDisplay,
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.SemiBold,
          color = BrandBlue,
        )
      }

      Button(
        onClick = onBuyNow,
        shape = RoundedCornerShape(12.dp),
        colors =
          ButtonDefaults.buttonColors(containerColor = BrandYellow, contentColor = OnBrandYellow),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxWidth().height(42.dp).testTag("buy_now_${pkg.id}"),
      ) {
        Text(
          text = "Buy Now",
          style = MaterialTheme.typography.labelLarge,
          fontWeight = FontWeight.Bold,
        )
      }
    }
  }
}

@Composable
private fun PaymentMethodRow(
  method: PaymentMethod,
  isSelected: Boolean,
  onClick: () -> Unit,
) {
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .background(if (isSelected) BrandBlueSoft else PureWhite)
        .border(
          width = if (isSelected) 1.5.dp else 1.dp,
          color = if (isSelected) BrandBlue else BorderSubtle,
          shape = RoundedCornerShape(14.dp),
        )
        .clickable(onClick = onClick)
        .padding(horizontal = 14.dp, vertical = 12.dp)
        .testTag("payment_method_${method.name.lowercase()}"),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
      when (method) {
        PaymentMethod.RAAST -> {
          RaastLogoBadge(compact = false)
        }
        PaymentMethod.JAZZCASH -> {
          Box(
            modifier =
              Modifier.size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(BrandYellow.copy(alpha = 0.25f)),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Outlined.PhoneAndroid,
              contentDescription = "JazzCash",
              tint = OnBrandYellow,
              modifier = Modifier.size(20.dp),
            )
          }
        }
        PaymentMethod.EASYPAISA -> {
          Box(
            modifier =
              Modifier.size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SuccessGreenSoft),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Outlined.AccountBalance,
              contentDescription = "Easypaisa",
              tint = SuccessGreen,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column {
        Text(
          text = method.displayName,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.SemiBold,
          color = TextPrimary,
        )
        Text(
          text = method.subtitle,
          style = MaterialTheme.typography.labelSmall,
          color = TextSecondary,
        )
      }
    }

    Icon(
      imageVector =
        if (isSelected) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
      contentDescription = if (isSelected) "Selected" else "Not selected",
      tint = if (isSelected) BrandBlue else TextMuted,
      modifier = Modifier.size(22.dp),
    )
  }
}
