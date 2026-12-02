package com.leap.basicApp.util

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.leap.basicApp.componant.*
import com.leap.basicApp.feature.badge.ScreenBadge01
import com.leap.basicApp.feature.home.ScreenHome
import com.leap.basicApp.feature.notification.ScreenNotification
import com.leap.basicApp.feature.notification_permission.ScreenNotificationPermission
import com.leap.basicApp.feature.profile.ScreenProfile
import com.leap.basicApp.feature.userapi.ScreenUserApi
import kotlinx.serialization.Serializable

// ===================== ROUTE OBJECTS =====================
data object HomeScreen
data object BadgeScreen
data object MenuScreen
data object TabsScreen
data object CardsScreen
data object ChipsScreen
data object DialogScreen
data object SliderScreen
data object SwitchScreen
data object ToolbarScreen
data object CheckBoxScreen
data object ProgressScreen
data object BottomSheetScreen
data object DatePickerScreen
data object FillButtonScreen
data object IconButtonScreen
data object NavigationBarScreen
data object RadioButtonScreen
data object SingleChoiceSegmentedButtonScreen
data object SnackBarScreen
data object TextFieldScreen
data object ToolTipScreen
data object TopAppBarScreen
data object HorizontalCarouselScreen
data object NotificationPermissionScreen

data object UserApiScreen

data object NotificationScreen

@Serializable
data class UserProfile(val id: String)

// ===================== NAVIGATION =====================
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun AppNavigation() {
    val backStack = remember { mutableStateListOf<Any>(HomeScreen) }

    fun onBack(){
        backStack.removeLastOrNull()
    }
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is HomeScreen -> NavEntry(key) {
                    ScreenHome(
                        onClickItem = { route -> backStack.add(route) },
                        onClickProfile = { id -> backStack.add(UserProfile(id.toString())) }
                    )
                }

                is BadgeScreen -> NavEntry(key) {
                    ScreenBadge01(onBack = { backStack.removeLastOrNull() })
                }

                is MenuScreen -> NavEntry(key) {
                    ScreenNavigationDrawer(onBack = { backStack.removeLastOrNull() })
                }

                is TabsScreen -> NavEntry(key) {
                    ScreenTabs(onBack = { backStack.removeLastOrNull() })
                }

                is CardsScreen -> NavEntry(key) {
                    ScreenCards(onBack = { backStack.removeLastOrNull() })
                }

                is ChipsScreen -> NavEntry(key) {
                    ScreenChips(onBack = { backStack.removeLastOrNull() })
                }

                is DialogScreen -> NavEntry(key) {
                    ScreenDialog(onBack = { backStack.removeLastOrNull() })
                }

                is SliderScreen -> NavEntry(key) {
                    ScreenSlider(onBack = { backStack.removeLastOrNull() })
                }

                is SwitchScreen -> NavEntry(key) {
                    ScreenSwitch(onBack = { backStack.removeLastOrNull() })
                }

                is ToolbarScreen -> NavEntry(key) {
                    ScreenToolBar(onBack = { backStack.removeLastOrNull() })
                }

                is CheckBoxScreen -> NavEntry(key) {
                    ScreenCheckBox(onBack = { backStack.removeLastOrNull() })
                }

                is ProgressScreen -> NavEntry(key) {
                    ScreenLoadingAndProgress(onBack = { backStack.removeLastOrNull() })
                }

                is BottomSheetScreen -> NavEntry(key) {
                    ScreenBottomSheet(onBack = { backStack.removeLastOrNull() })
                }

                is DatePickerScreen -> NavEntry(key) {
                    ScreenDatePicker(onBack = { backStack.removeLastOrNull() })
                }

                is FillButtonScreen -> NavEntry(key) {
                    ScreenFillButton(onBack = { backStack.removeLastOrNull() })
                }

                is IconButtonScreen -> NavEntry(key) {
                    ScreenIconButton(onBack = { backStack.removeLastOrNull() })
                }

                is NavigationBarScreen -> NavEntry(key) {
                    ScreenNavigationBar(onBack = { backStack.removeLastOrNull() })
                }

                is RadioButtonScreen -> NavEntry(key) {
                    ScreenRadioButton(onBack = { backStack.removeLastOrNull() })
                }

                is SingleChoiceSegmentedButtonScreen -> NavEntry(key) {
                    ScreenSingleChoiceSegmentedButton(onBack = { backStack.removeLastOrNull() })
                }

                is SnackBarScreen -> NavEntry(key) {
                    ScreenSnackBar(onBack = { backStack.removeLastOrNull() })
                }

                is TextFieldScreen -> NavEntry(key) {
                    ScreenTextField(onBack = { backStack.removeLastOrNull() })
                }

                is ToolTipScreen -> NavEntry(key) {
                    ScreenToolTip(onBack = { backStack.removeLastOrNull() })
                }

                is TopAppBarScreen -> NavEntry(key) {
                    ScreenTopAppBar(onBack = { backStack.removeLastOrNull() })
                }

                is HorizontalCarouselScreen -> NavEntry(key) {
                    ScreenHorizontalMultiBrowseCarousel(onBack = { backStack.removeLastOrNull() })
                }

                is UserProfile -> NavEntry(key) {
                    ScreenProfile(
                        id = key.id,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
                is NotificationPermissionScreen-> NavEntry(key){
                    ScreenNotificationPermission (
                        onBack = { onBack() }
                    )
                }
                is UserApiScreen-> NavEntry(key){
                    ScreenUserApi(
                        onBack = { backStack.removeLastOrNull()}
                    )
                }
                is NotificationScreen-> NavEntry(key){
                    ScreenNotification(
                        onBack = { backStack.removeLastOrNull()}
                    )
                }


                else -> NavEntry(Unit) {
                    Text("Unknown Route")
                }
            }
        }
    )

    if (LoadingUtil.isLoading.value) {
        LoadingContent()
    }
}