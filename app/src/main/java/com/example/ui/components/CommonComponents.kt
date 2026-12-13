package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.HeadsetMic
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.InfoModalState
import com.example.model.WalletTab
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.OnBrandYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WalletTopBar(
  title: String,
  onNotificationClick: () -> Unit,
  onSupportClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = PureWhite,
    shadowElevation = 2.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Image(
            painter = painterResource(id = R.drawable.ic_wallet_logo_clean),
            contentDescription = "PakPay Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(50))
                .background(BrandYellow)
                .padding(horizontal = 8.dp, vertical = 2.dp)
          ) {
            Text(
              text = "DEMO",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = OnBrandYellow,
              fontSize = 10.sp,
            )
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onSupportClick,
            modifier = Modifier.size(48.dp).testTag("header_support_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.HeadsetMic,
              contentDescription = "Support",
              tint = BrandBlue,
            )
          }
          IconButton(
            onClick = onNotificationClick,
            modifier = Modifier.size(48.dp).testTag("header_notifications_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Notifications,
              contentDescription = "Notifications",
              tint = BrandBlue,
            )
          }
        }
      }
      HorizontalDivider(thickness = 1.dp, color = BorderSubtle)
    }
  }
}

@Composable
fun WalletBottomBar(
  currentTab: WalletTab,
  onTabSelected: (WalletTab) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth().background(PureWhite)) {
    HorizontalDivider(thickness = 1.dp, color = BorderSubtle)
    NavigationBar(
      containerColor = PureWhite,
      contentColor = BrandBlue,
      tonalElevation = 0.dp,
      windowInsets = WindowInsets.navigationBars,
    ) {
      WalletTab.entries.forEach { tab ->
        val selected = tab == currentTab
        val icon =
          when (tab) {
            WalletTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
            WalletTab.BUY -> if (selected) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag
            WalletTab.ACCOUNT ->
              if (selected) Icons.Filled.AccountBalanceWallet
              else Icons.Outlined.AccountBalanceWallet
            WalletTab.TEAM -> if (selected) Icons.Filled.Groups else Icons.Outlined.Groups
            WalletTab.MINE -> if (selected) Icons.Filled.Person else Icons.Outlined.Person
          }

        NavigationBarItem(
          selected = selected,
          onClick = { onTabSelected(tab) },
          modifier = Modifier.testTag("nav_${tab.route}"),
          icon = {
            Icon(
              imageVector = icon,
              contentDescription = tab.label,
              modifier = Modifier.size(22.dp),
            )
          },
          label = {
            Text(
              text = tab.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
              maxLines = 1,
            )
          },
          colors =
            NavigationBarItemDefaults.colors(
              selectedIconColor = BrandBlue,
              selectedTextColor = BrandBlue,
              indicatorColor = BrandBlueLight,
              unselectedIconColor = TextMuted,
              unselectedTextColor = TextMuted,
            ),
        )
      }
    }
  }
}

@Composable
fun WalletNavigationRail(
  currentTab: WalletTab,
  onTabSelected: (WalletTab) -> Unit,
  modifier: Modifier = Modifier,
) {
  NavigationRail(
    containerColor = PureWhite,
    modifier = modifier.border(width = 1.dp, color = BorderSubtle),
  ) {
    Spacer(modifier = Modifier.height(16.dp))
    WalletTab.entries.forEach { tab ->
      val selected = tab == currentTab
      val icon =
        when (tab) {
          WalletTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
          WalletTab.BUY -> if (selected) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag
          WalletTab.ACCOUNT ->
            if (selected) Icons.Filled.AccountBalanceWallet
            else Icons.Outlined.AccountBalanceWallet
          WalletTab.TEAM -> if (selected) Icons.Filled.Groups else Icons.Outlined.Groups
          WalletTab.MINE -> if (selected) Icons.Filled.Person else Icons.Outlined.Person
        }
      NavigationRailItem(
        selected = selected,
        onClick = { onTabSelected(tab) },
        icon = { Icon(imageVector = icon, contentDescription = tab.label) },
        label = { Text(text = tab.label, style = MaterialTheme.typography.labelSmall) },
        colors =
          NavigationRailItemDefaults.colors(
            selectedIconColor = BrandBlue,
            selectedTextColor = BrandBlue,
            indicatorColor = BrandBlueLight,
            unselectedIconColor = TextMuted,
            unselectedTextColor = TextMuted,
          ),
      )
    }
  }
}

@Composable
fun RaastLogoBadge(
  modifier: Modifier = Modifier,
  compact: Boolean = true,
) {
  Row(
    modifier =
      modifier
        .clip(RoundedCornerShape(8.dp))
        .background(BrandBlueSoft)
        .border(1.dp, BrandBlueLight, RoundedCornerShape(8.dp))
        .padding(
          horizontal = if (compact) 8.dp else 10.dp,
          vertical = if (compact) 4.dp else 6.dp,
        ),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Canvas(modifier = Modifier.size(if (compact) 16.dp else 20.dp)) {
      val w = size.width
      val h = size.height
      drawRoundRect(
        color = SuccessGreen,
        topLeft = Offset(0f, h * 0.12f),
        size = Size(w * 0.62f, h * 0.24f),
        cornerRadius = CornerRadius(4f, 4f),
      )
      drawRoundRect(
        color = BrandBlue,
        topLeft = Offset(w * 0.2f, h * 0.42f),
        size = Size(w * 0.78f, h * 0.24f),
        cornerRadius = CornerRadius(4f, 4f),
      )
      drawRoundRect(
        color = BrandYellow,
        topLeft = Offset(w * 0.08f, h * 0.72f),
        size = Size(w * 0.52f, h * 0.22f),
        cornerRadius = CornerRadius(4f, 4f),
      )
    }
    Spacer(modifier = Modifier.width(6.dp))
    Text(
      text = "Raast",
      style =
        if (compact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelLarge,
      fontWeight = FontWeight.Bold,
      color = BrandBlue,
    )
  }
}

@Composable
fun DemoInfoDialog(
  modalState: InfoModalState,
  onDismiss: () -> Unit,
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = PureWhite,
    shape = RoundedCornerShape(20.dp),
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier = Modifier.size(10.dp).clip(CircleShape).background(BrandBlue)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = modalState.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )
      }
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (modalState.subtitle.isNotBlank()) {
          Text(
            text = modalState.subtitle,
            style = MaterialTheme.typography.labelLarge,
            color = BrandBlue,
          )
        }
        Text(
          text = modalState.body,
          style = MaterialTheme.typography.bodyMedium,
          color = TextSecondary,
        )
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = BrandBlue, contentColor = PureWhite),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.testTag("dialog_confirm_button"),
      ) {
        Text(text = modalState.actionLabel)
      }
    },
  )
}
