package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.model.InfoModalState
import com.example.model.PaymentMethod
import com.example.model.WalletUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class WalletViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(WalletUiState())
  val uiState: StateFlow<WalletUiState> = _uiState.asStateFlow()

  fun selectTokenPackage(packageId: String) {
    _uiState.update { it.copy(selectedPackageId = packageId) }
  }

  fun selectPaymentMethod(method: PaymentMethod) {
    _uiState.update { it.copy(selectedPaymentMethod = method) }
  }

  fun selectTeamLevel(level: Int) {
    _uiState.update { it.copy(selectedTeamLevel = level) }
  }

  fun showBuyPreview() {
    val state = _uiState.value
    val pkg = state.tokenPackages.find { it.id == state.selectedPackageId } ?: state.tokenPackages.first()
    _uiState.update {
      it.copy(
        activeModal =
          InfoModalState(
            title = "Order Summary (Demo)",
            subtitle = "${pkg.tokenLabel} via ${state.selectedPaymentMethod.displayName}",
            body =
              "Amount: ${pkg.priceDisplay}\n" +
                "Rate: 1 PKR = 1 Token\n" +
                "Payment Channel: ${state.selectedPaymentMethod.displayName}\n\n" +
                "This is a UI demo preview. No real payment is processed and your balance remains Rs 0.00.",
            actionLabel = "Done",
          )
      )
    }
  }

  fun showInfoModal(title: String, subtitle: String, body: String) {
    _uiState.update {
      it.copy(activeModal = InfoModalState(title = title, subtitle = subtitle, body = body))
    }
  }

  fun dismissModal() {
    _uiState.update { it.copy(activeModal = null) }
  }

  fun login(phone: String) {
    val cleanPhone = phone.trim().ifEmpty { "+92 300 0000000" }
    _uiState.update {
      it.copy(
        isLoggedIn = true,
        isRegisterMode = false,
        phoneNumber = cleanPhone,
        activeModal = null,
      )
    }
  }

  fun register(phone: String) {
    val cleanPhone = phone.trim().ifEmpty { "+92 300 0000000" }
    _uiState.update {
      it.copy(
        isLoggedIn = true,
        isRegisterMode = false,
        phoneNumber = cleanPhone,
        activeModal = null,
      )
    }
  }

  fun toggleRegisterMode(isRegister: Boolean) {
    _uiState.update { it.copy(isRegisterMode = isRegister) }
  }

  fun logout() {
    _uiState.update {
      it.copy(
        isLoggedIn = false,
        isRegisterMode = false,
        activeModal = null,
      )
    }
  }
}
