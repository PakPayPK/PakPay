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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Percent
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Sell
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material.icons.outlined.Tune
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.EarningMetric
import com.example.model.WalletUiState
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBlueDeep
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandBlueSoft
import com.example.ui.theme.BrandYellow
import com.example.ui.theme.OnBrandYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private data class QuickAccessItem(
  val id: String,
  val label: String,
  val icon: ImageVector,
)

@Composable
fun HomeScreen(
  uiState: WalletUiState,
  onNavigateToBuy: () -> Unit,
  onNavigateToTeam: () -> Unit,
  onShowInfo: (title: String, subtitle: String, body: String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val quickAccessItems =
    listOf(
      QuickAccessItem("data_center", "Data Center", Icons.Outlined.Analytics),
      QuickAccessItem("sell_set", "Sell Set", Icons.Outlined.Tune),
      QuickAccessItem("referral", "Referral", Icons.Outlined.Share),
      QuickAccessItem("event_center", "Event Center", Icons.Outlined.Celebration),
      QuickAccessItem("buy_history", "Buy History", Icons.Outlined.ReceiptLong),
      QuickAccessItem("sell_history", "Sell History", Icons.Outlined.History),
      QuickAccessItem("tutorial", "Tutorial", Icons.Outlined.MenuBook),
      QuickAccessItem("channel", "Channel", Icons.Outlined.Campaign),
    )

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Top Blue Gradient Card
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(22.dp))
          .background(
            Brush.linearGradient(colors = listOf(BrandBlue, BrandBlueDark, BrandBlueDeep))
          )
    ) {
      // Decorative translucent circles for depth
      Box(
        modifier =
          Modifier.size(140.dp)
            .align(Alignment.TopEnd)
            .offset(x = 36.dp, y = (-36).dp)
            .clip(CircleShape)
            .background(PureWhite.copy(alpha = 0.08f))
      )
      Box(
        modifier =
          Modifier.size(90.dp)
            .align(Alignment.BottomStart)
            .offset(x = (-24).dp, y = 24.dp)
            .clip(CircleShape)
            .background(BrandYellow.copy(alpha = 0.14f))
      )

      Row(
        modifier = Modifier.fillMaxWidth().padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "TOTAL ASSETS",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.1.sp,
            color = BrandBlueLight,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = uiState.balanceDisplay,
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold,
            color = PureWhite,
            modifier = Modifier.testTag("home_total_assets"),
          )
          Spacer(modifier = Modifier.height(6.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.SwapHoriz,
              contentDescription = null,
              tint = BrandYellow,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "0.00 Token Available",
              style = MaterialTheme.typography.bodyMedium,
              color = PureWhite.copy(alpha = 0.85f),
            )
          }
        }

        Button(
          onClick = onNavigateToBuy,
          colors =
            ButtonDefaults.buttonColors(containerColor = BrandYellow, contentColor = OnBrandYellow),
          shape = RoundedCornerShape(14.dp),
          contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
          elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
          modifier = Modifier.height(48.dp).testTag("home_buy_button"),
        ) {
          Text(
            text = "Buy",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }

    // Small rate text directly below gradient card
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(BrandBlueSoft)
          .border(1.dp, BrandBlueLight, RoundedCornerShape(12.dp))
          .padding(horizontal = 14.dp, vertical = 9.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        text = "1 PKR = 1 Token",
        style = MaterialTheme.typography.labelLarge,
        color = BrandBlue,
        fontWeight = FontWeight.SemiBold,
      )
      Text(
        text = "Instant Demo Rate",
        style = MaterialTheme.typography.labelSmall,
        color = TextMuted,
      )
    }

    // 2. TODAY'S EARNINGS Box with 5 small cards
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = PureWhite),
      border = BorderStroke(1.dp, BorderSubtle),
      elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "TODAY'S EARNINGS",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            letterSpacing = 0.6.sp,
          )
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(50))
                .background(BrandBlueSoft)
                .padding(horizontal = 10.dp, vertical = 4.dp)
          ) {
            Text(
              text = "Updated Live",
              style = MaterialTheme.typography.labelSmall,
              color = BrandBlue,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }

        val metrics = uiState.earnings
        if (metrics.size >= 5) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            EarningMetricCard(
              metric = metrics[0],
              icon = Icons.Outlined.Groups,
              modifier = Modifier.weight(1f),
            )
            EarningMetricCard(
              metric = metrics[1],
              icon = Icons.Outlined.CardGiftcard,
              modifier = Modifier.weight(1f),
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            EarningMetricCard(
              metric = metrics[2],
              icon = Icons.Outlined.TrendingUp,
              modifier = Modifier.weight(1f),
            )
            EarningMetricCard(
              metric = metrics[3],
              icon = Icons.Outlined.Sell,
              modifier = Modifier.weight(1f),
            )
          }
          EarningMetricCard(
            metric = metrics[4],
            icon = Icons.Outlined.Percent,
            isHighlight = true,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      }
    }

    // 3. Quick Access White Card with 8 icons (4x2 grid)
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = PureWhite),
      border = BorderStroke(1.dp, BorderSubtle),
      elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Text(
          text = "Quick Access",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )

        quickAccessItems.chunked(4).forEach { rowItems ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            rowItems.forEach { item ->
              QuickAccessTile(
                item = item,
                onClick = {
                  if (item.id == "referral") {
                    onNavigateToTeam()
                  } else {
                    onShowInfo(
                      item.label,
                      "Demo Feature Preview",
                      "${item.label} currently displays demo placeholder stats (Rs 0.00). Connect your account services in a live environment to view real-time records.",
                    )
                  }
                },
                modifier = Modifier.weight(1f),
              )
            }
          }
        }
      }
    }

    // 4. News Card with "APP Registration & Installation"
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
          text = "News",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
        )

        Row(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(14.dp))
              .background(BrandBlueSoft)
              .clickable {
                onShowInfo(
                  "APP Registration & Installation",
                  "Official Setup Guide",
                  "1. Register with your active mobile number and strong password.\n" +
                    "2. Keep your User ID handy for support and team referrals.\n" +
                    "3. Link Raast, JazzCash, or Easypaisa for seamless token purchases.",
                )
              }
              .padding(horizontal = 14.dp, vertical = 14.dp)
              .testTag("news_app_installation"),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Box(
            modifier =
              Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(BrandBlue),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.Campaign,
              contentDescription = "News Announcement",
              tint = PureWhite,
              modifier = Modifier.size(22.dp),
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier =
                  Modifier.clip(RoundedCornerShape(6.dp))
                    .background(BrandYellow)
                    .padding(horizontal = 6.dp, vertical = 2.dp)
              ) {
                Text(
                  text = "NEW",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = OnBrandYellow,
                  fontSize = 10.sp,
                )
              }
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Guide",
                style = MaterialTheme.typography.labelSmall,
                color = BrandBlue,
                fontWeight = FontWeight.SemiBold,
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = "APP Registration & Installation",
              style = MaterialTheme.typography.bodyLarge,
              fontWeight = FontWeight.SemiBold,
              color = TextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Open guide",
            tint = BrandBlue,
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(6.dp))
  }
}

@Composable
private fun EarningMetricCard(
  metric: EarningMetric,
  icon: ImageVector,
  modifier: Modifier = Modifier,
  isHighlight: Boolean = false,
) {
  Row(
    modifier =
      modifier
        .clip(RoundedCornerShape(14.dp))
        .background(if (isHighlight) BrandBlueSoft else SurfaceMuted)
        .border(
          width = 1.dp,
          color = if (isHighlight) BrandBlueLight else Color.Transparent,
          shape = RoundedCornerShape(14.dp),
        )
        .padding(horizontal = 12.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Box(
      modifier =
        Modifier.size(34.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(if (isHighlight) BrandBlue else PureWhite),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = metric.title,
        tint = if (isHighlight) PureWhite else BrandBlue,
        modifier = Modifier.size(18.dp),
      )
    }
    Spacer(modifier = Modifier.width(10.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = metric.title,
        style = MaterialTheme.typography.labelSmall,
        color = TextSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = metric.value,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = if (isHighlight) BrandBlue else TextPrimary,
      )
    }
  }
}

@Composable
private fun QuickAccessTile(
  item: QuickAccessItem,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick)
        .padding(vertical = 8.dp, horizontal = 2.dp)
        .testTag("quick_access_${item.id}"),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    Box(
      modifier =
        Modifier.size(48.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(BrandBlueSoft)
          .border(1.dp, BrandBlueLight, RoundedCornerShape(14.dp)),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = item.icon,
        contentDescription = item.label,
        tint = BrandBlue,
        modifier = Modifier.size(22.dp),
      )
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = item.label,
      style = MaterialTheme.typography.labelSmall,
      color = TextPrimary,
      textAlign = TextAlign.Center,
      maxLines = 2,
      lineHeight = 13.sp,
      overflow = TextOverflow.Ellipsis,
    )
  }
}
