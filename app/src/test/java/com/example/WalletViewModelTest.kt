package com.example

import com.example.model.PaymentMethod
import com.example.viewmodel.WalletViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WalletViewModelTest {

  @Test
  fun `initial demo state has Rs 0_00 and expected counts`() {
    val vm = WalletViewModel()
    val state = vm.uiState.value

    assertEquals("Rs 0.00", state.balanceDisplay)
    assertEquals(5, state.earnings.size)
    assertEquals(6, state.tokenPackages.size)
    assertEquals(3, state.teamLevels.size)
    assertTrue(state.teamLevels.all { it.memberCount == 0 })
    assertTrue(state.isLoggedIn)
  }

  @Test
  fun `package and payment method selection updates buy preview`() {
    val vm = WalletViewModel()
    vm.selectTokenPackage("pkg_5000")
    vm.selectPaymentMethod(PaymentMethod.JAZZCASH)
    vm.showBuyPreview()

    val modal = vm.uiState.value.activeModal
    assertNotNull(modal)
    assertTrue(modal!!.subtitle.contains("5000 Token"))
    assertTrue(modal.subtitle.contains("JazzCash"))
    assertTrue(modal.body.contains("Rs 5,000.00"))

    vm.dismissModal()
    assertNull(vm.uiState.value.activeModal)
  }

  @Test
  fun `logout and login transitions work cleanly`() {
    val vm = WalletViewModel()
    vm.logout()
    assertFalse(vm.uiState.value.isLoggedIn)

    vm.toggleRegisterMode(true)
    assertTrue(vm.uiState.value.isRegisterMode)

    vm.register("+92 311 9876543")
    assertTrue(vm.uiState.value.isLoggedIn)
    assertFalse(vm.uiState.value.isRegisterMode)
    assertEquals("+92 311 9876543", vm.uiState.value.phoneNumber)
  }
}
