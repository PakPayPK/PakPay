package com.example.model

enum class WalletTab(val route: String, val label: String, val headerTitle: String) {
  HOME("home", "Home", "PakPay"),
  BUY("buy", "Buy", "Buy Token"),
  ACCOUNT("account", "Account", "My Account"),
  TEAM("team", "Team", "My Team"),
  MINE("mine", "Mine", "Mine"),
}

enum class PaymentMethod(val displayName: String, val subtitle: String) {
  RAAST("Raast", "Instant SBP Payment"),
  JAZZCASH("JazzCash", "Mobile Wallet"),
  EASYPAISA("Easypaisa", "Mobile Account"),
}

data class TokenPackage(
  val id: String,
  val tokenAmount: Int,
  val tokenLabel: String,
  val priceDisplay: String,
)

data class EarningMetric(
  val id: String,
  val title: String,
  val value: String,
)

data class TeamLevelSummary(
  val level: Int,
  val title: String,
  val memberCount: Int,
  val earningDisplay: String,
)

data class InfoModalState(
  val title: String,
  val subtitle: String,
  val body: String,
  val actionLabel: String = "Close",
)

data class WalletUiState(
  val isLoggedIn: Boolean = true,
  val isRegisterMode: Boolean = false,
  val userName: String = "Demo User",
  val phoneNumber: String = "+92 300 0000000",
  val userId: String = "849201",
  val balanceDisplay: String = "Rs 0.00",
  val tokenBalanceDisplay: String = "0.00 Token",
  val referralLink: String = "https://pakpay.demo/ref/849201",
  val selectedPackageId: String = "pkg_1000",
  val selectedPaymentMethod: PaymentMethod = PaymentMethod.RAAST,
  val selectedTeamLevel: Int = 1,
  val earnings: List<EarningMetric> =
    listOf(
      EarningMetric("team_commission", "Team Commission", "Rs 0.00"),
      EarningMetric("buy_reward", "Buy Reward", "Rs 0.00"),
      EarningMetric("activity_bonus", "Activity Bonus", "Rs 0.00"),
      EarningMetric("in_sell", "In Sell", "Rs 0.00"),
      EarningMetric("commission_rate", "Commission Rate", "0.00%"),
    ),
  val tokenPackages: List<TokenPackage> =
    listOf(
      TokenPackage("pkg_100", 100, "100 Token", "Rs 100.00"),
      TokenPackage("pkg_500", 500, "500 Token", "Rs 500.00"),
      TokenPackage("pkg_1000", 1000, "1000 Token", "Rs 1,000.00"),
      TokenPackage("pkg_5000", 5000, "5000 Token", "Rs 5,000.00"),
      TokenPackage("pkg_10000", 10000, "10000 Token", "Rs 10,000.00"),
      TokenPackage("pkg_50000", 50000, "50000 Token", "Rs 50,000.00"),
    ),
  val teamLevels: List<TeamLevelSummary> =
    listOf(
      TeamLevelSummary(1, "Level 1", 0, "Rs 0.00"),
      TeamLevelSummary(2, "Level 2", 0, "Rs 0.00"),
      TeamLevelSummary(3, "Level 3", 0, "Rs 0.00"),
    ),
  val activeModal: InfoModalState? = null,
)
