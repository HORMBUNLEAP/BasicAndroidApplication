package com.leap.basicApp.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.leap.basicApp.model.ComponentModel
import com.leap.basicApp.util.BadgeScreen
import com.leap.basicApp.util.BottomSheetScreen
import com.leap.basicApp.util.CardsScreen
import com.leap.basicApp.util.CheckBoxScreen
import com.leap.basicApp.util.ChipsScreen
import com.leap.basicApp.util.DatePickerScreen
import com.leap.basicApp.util.DialogScreen
import com.leap.basicApp.util.FillButtonScreen
import com.leap.basicApp.util.HorizontalCarouselScreen
import com.leap.basicApp.util.IconButtonScreen
import com.leap.basicApp.util.MenuScreen
import com.leap.basicApp.util.NavigationBarScreen
import com.leap.basicApp.util.NotificationPermissionScreen
import com.leap.basicApp.util.NotificationScreen
import com.leap.basicApp.util.ProgressScreen
import com.leap.basicApp.util.RadioButtonScreen
import com.leap.basicApp.util.SingleChoiceSegmentedButtonScreen
import com.leap.basicApp.util.SliderScreen
import com.leap.basicApp.util.SnackBarScreen
import com.leap.basicApp.util.SwitchScreen
import com.leap.basicApp.util.TabsScreen
import com.leap.basicApp.util.TextFieldScreen
import com.leap.basicApp.util.ToolTipScreen
import com.leap.basicApp.util.ToolbarScreen
import com.leap.basicApp.util.TopAppBarScreen
import com.leap.basicApp.util.UserApiScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenHome(
    onClickItem: (Any) -> Unit = {},
    onClickProfile: (id: Int) -> Unit = {}
) {
    val components = listOf(
        ComponentModel(1, "Badge", "Click here to see badge component", BadgeScreen, iconUrl = "https://img.icons8.com/color/96/prize.png"),
        ComponentModel(2, "Menu", "This is Menu component", MenuScreen, iconUrl = "https://img.icons8.com/color/96/menu--v1.png"),
        ComponentModel(3, "Tabs", "This is Tabs component", TabsScreen, iconUrl = "https://img.icons8.com/color/96/tab.png"),
        ComponentModel(4, "Cards", "This is Cards component", CardsScreen, iconUrl = "https://img.icons8.com/color/96/bank-card-back-side.png"),
        ComponentModel(5, "Chips", "This is Chips component", ChipsScreen, iconUrl = "https://img.icons8.com/color/96/tags.png"),
        ComponentModel(6, "Dialog", "This is Dialog component", DialogScreen, iconUrl = "https://img.icons8.com/color/96/chat-message.png"),
        ComponentModel(7, "Slider", "This is Slider component", SliderScreen, iconUrl = "https://img.icons8.com/color/96/sliders.png"),
        ComponentModel(8, "Switch", "This is Switch component", SwitchScreen, iconUrl = "https://img.icons8.com/color/96/toggle-on.png"),
        ComponentModel(9, "Toolbar", "This is Toolbar component", ToolbarScreen, iconUrl = "https://img.icons8.com/color/96/maintenance.png"),
        ComponentModel(10, "CheckBox", "This is CheckBox component", CheckBoxScreen, iconUrl = "https://img.icons8.com/color/96/checked-checkbox.png"),
        ComponentModel(11, "Progress", "This is Progress component", ProgressScreen, iconUrl = "https://img.icons8.com/color/96/spinner-frame-5.png"),
        ComponentModel(12, "Bottom Sheet", "This is BottomSheet component", BottomSheetScreen, iconUrl = "https://img.icons8.com/color/96/expand-arrow.png"),
        ComponentModel(13, "Date Picker", "This is DatePicker component", DatePickerScreen, iconUrl = "https://img.icons8.com/color/96/calendar.png"),
        ComponentModel(14, "Fill Button", "This is FillButton component", FillButtonScreen, iconUrl = "https://img.icons8.com/color/96/button.png"),
        ComponentModel(15, "Icon Button", "This is IconButton component", IconButtonScreen, iconUrl = "https://img.icons8.com/color/96/star--v1.png"),
        ComponentModel(16, "Navigation Bar", "This is NavigationBar component", NavigationBarScreen, iconUrl = "https://img.icons8.com/color/96/route.png"),
        ComponentModel(17, "Radio Button", "This is RadioButton component", RadioButtonScreen, iconUrl = "https://img.icons8.com/color/96/radio-button.png"),
        ComponentModel(18, "Segmented Button", "This is SegmentedButton component", SingleChoiceSegmentedButtonScreen, iconUrl = "https://img.icons8.com/color/96/view-column.png"),
        ComponentModel(19, "SnackBar", "This is SnackBar component", SnackBarScreen, iconUrl = "https://img.icons8.com/color/96/info.png"),
        ComponentModel(20, "Text Field", "This is TextField component", TextFieldScreen, iconUrl = "https://img.icons8.com/color/96/rename.png"),
        ComponentModel(21, "Tool Tip", "This is ToolTip component", ToolTipScreen, iconUrl = "https://img.icons8.com/color/96/help.png"),
        ComponentModel(22, "Top App Bar", "This is TopAppBar component", TopAppBarScreen, iconUrl = "https://img.icons8.com/color/96/top-docking.png"),
        ComponentModel(23, "Carousel", "This is Horizontal Carousel component", HorizontalCarouselScreen, iconUrl = "https://img.icons8.com/color/96/gallery.png"),
        ComponentModel(24, "Notification Permission", "This is Notification Permission", NotificationPermissionScreen, iconUrl = "https://img.icons8.com/color/96/bell.png"),
        ComponentModel(25, "Api feature Screen", "This is basic api request feature", UserApiScreen, iconUrl = "https://img.icons8.com/color/96/no-reminders.png"),
        ComponentModel(26, "Notification", "This is Notification for Testing alert",
            NotificationScreen, iconUrl = "https://img.icons8.com/color/96/no-reminders.png"),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { onClickProfile(1) }) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Profile",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                title = {
                    Text(
                        text = "My App",
                        fontWeight = FontWeight.Medium,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF0F4FF),
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    navigationIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            items(components) { item ->
                ComponentListItem(
                    model = item,
                    onClick = { onClickItem(item.route) }
                )
                HorizontalDivider(
                    modifier = Modifier.padding(start = 72.dp),
                    color = Color(0xFFEEEEEE),
                    thickness = 0.5.dp
                )
            }
        }
    }
}

@Composable
private fun ComponentListItem(
    model: ComponentModel,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFFF5F5F5)),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = model.iconUrl,
                contentDescription = model.title,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = model.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1C1B1F)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = model.description,
                fontSize = 13.sp,
                color = Color(0xFF79747E)
            )
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Navigate",
            tint = Color(0xFFBDBDBD),
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenHomePreview() {
    ScreenHome()
}
