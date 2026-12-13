package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.WalletTab
import com.example.ui.components.DemoInfoDialog
import com.example.ui.components.WalletBottomBar
import com.example.ui.components.WalletNavigationRail
import com.example.ui.components.WalletTopBar
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.BuyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MineScreen
import com.example.ui.screens.TeamScreen
import com.example.ui.theme.AppBackground
import com.example.ui.theme.PakPayTheme
import com.example.viewmodel.WalletViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      PakPayTheme {
        PakPayApp()
      }
    }
  }
}

@Composable
fun PakPayApp(walletViewModel: WalletViewModel = viewModel()) {
  val uiState by walletViewModel.uiState.collectAsStateWithLifecycle()
  val snackbarHostState = remember { SnackbarHostState() }
  val coroutineScope = rememberCoroutineScope()

  val showSnackbar: (String) -> Unit = { message ->
    coroutineScope.launch {
      snackbarHostState.currentSnackbarData?.dismiss()
      snackbarHostState.showSnackbar(message)
    }
  }

  Crossfade(targetState = uiState.isLoggedIn, label = "auth_transition") { loggedIn ->
    if (!loggedIn) {
      LoginScreen(
        isRegisterMode = uiState.isRegisterMode,
        onLogin = { phone -> walletViewModel.login(phone) },
        onRegister = { phone -> walletViewModel.register(phone) },
        onToggleRegisterMode = { walletViewModel.toggleRegisterMode(it) },
      )
    } else {
      WalletMainShell(
        uiState = uiState,
        walletViewModel = walletViewModel,
        snackbarHostState = snackbarHostState,
        onShowSnackbar = showSnackbar,
      )
    }
  }

  uiState.activeModal?.let { modalState ->
    DemoInfoDialog(
      modalState = modalState,
      onDismiss = { walletViewModel.dismissModal() },
    )
  }
}

@Composable
private fun WalletMainShell(
  uiState: com.example.model.WalletUiState,
  walletViewModel: WalletViewModel,
  snackbarHostState: SnackbarHostState,
  onShowSnackbar: (String) -> Unit,
) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route ?: WalletTab.HOME.route
  val currentTab = WalletTab.entries.find { it.route == currentRoute } ?: WalletTab.HOME

  val navigateToTab: (WalletTab) -> Unit = { tab ->
    navController.navigate(tab.route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize().background(AppBackground)) {
    val isExpanded = maxWidth >= 840.dp

    Row(modifier = Modifier.fillMaxSize()) {
      if (isExpanded) {
        WalletNavigationRail(
          currentTab = currentTab,
          onTabSelected = navigateToTab,
        )
      }

      Scaffold(
        modifier = Modifier.weight(1f).fillMaxSize(),
        containerColor = AppBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
          WalletTopBar(
            title = currentTab.headerTitle,
            onNotificationClick = {
              walletViewModel.showInfoModal(
                title = "Notifications",
                subtitle = "Inbox (Demo)",
                body = "No unread alerts. Welcome to the PakPay Fintech Wallet Demo!",
              )
            },
            onSupportClick = {
              walletViewModel.showInfoModal(
                title = "Customer Support",
                subtitle = "Demo Help Desk",
                body = "Support hours: 24/7\nUser ID: ${uiState.userId}\nAll wallet balances are set to Rs 0.00 in this UI demo.",
              )
            },
          )
        },
        bottomBar = {
          if (!isExpanded) {
            WalletBottomBar(
              currentTab = currentTab,
              onTabSelected = navigateToTab,
            )
          }
        },
      ) { innerPadding ->
        Box(
          modifier = Modifier.fillMaxSize().padding(innerPadding),
          contentAlignment = Alignment.TopCenter,
        ) {
          NavHost(
            navController = navController,
            startDestination = WalletTab.HOME.route,
            modifier = Modifier.widthIn(max = 600.dp).fillMaxSize(),
          ) {
            composable(WalletTab.HOME.route) {
              HomeScreen(
                uiState = uiState,
                onNavigateToBuy = { navigateToTab(WalletTab.BUY) },
                onNavigateToTeam = { navigateToTab(WalletTab.TEAM) },
                onShowInfo = { title, subtitle, body ->
                  walletViewModel.showInfoModal(title, subtitle, body)
                },
              )
            }
            composable(WalletTab.BUY.route) {
              BuyScreen(
                uiState = uiState,
                onSelectPackage = { walletViewModel.selectTokenPackage(it) },
                onSelectPaymentMethod = { walletViewModel.selectPaymentMethod(it) },
                onConfirmBuy = { walletViewModel.showBuyPreview() },
              )
            }
            composable(WalletTab.ACCOUNT.route) {
              AccountScreen(
                uiState = uiState,
                onShowInfo = { title, subtitle, body ->
                  walletViewModel.showInfoModal(title, subtitle, body)
                },
                onShowSnackbar = onShowSnackbar,
              )
            }
            composable(WalletTab.TEAM.route) {
              TeamScreen(
                uiState = uiState,
                onSelectLevel = { walletViewModel.selectTeamLevel(it) },
                onShowSnackbar = onShowSnackbar,
              )
            }
            composable(WalletTab.MINE.route) {
              MineScreen(
                uiState = uiState,
                onNavigateToAccount = { navigateToTab(WalletTab.ACCOUNT) },
                onShowInfo = { title, subtitle, body ->
                  walletViewModel.showInfoModal(title, subtitle, body)
                },
                onShowSnackbar = onShowSnackbar,
                onLogout = { walletViewModel.logout() },
              )
            }
          }
        }
      }
    }
  }
}
