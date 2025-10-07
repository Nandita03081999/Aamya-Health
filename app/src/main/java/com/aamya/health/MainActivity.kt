package com.aamya.health

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DoctorHomeScreen()
                }
            }
        }
    }
}

@Composable
fun DoctorHomeScreen() {
    Scaffold(
        topBar = { TopHeader() },
        bottomBar = { BottomBarWithCenterFab() },
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F6FA))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item { SearchAndDateSection() }
            item { ScheduleCard() }
            item { CategoryChipsRow() }
            item { UpcomingHeader() }
            items(3) { index ->
                UpcomingScheduleCard(sampleSchedules[index])
            }
            item { Spacer(modifier = Modifier.height(90.dp)) }
        }
    }
}

@Composable
fun BottomBarWithCenterFab() {
    Box(
        Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color.White)
    ) {
        Row(
            Modifier
                .align(Alignment.Center)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Home, contentDescription = "Home", tint = Color(0xFFFFD24D))
            Icon(Icons.Default.Email, contentDescription = "Messages", tint = Color.Gray)

            // Center FAB
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF111111)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
            }

            Icon(Icons.Default.DateRange, contentDescription = "Calendar", tint = Color.Gray)
            Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.Gray)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopHeader(){
    TopAppBar(
        title = {},
        navigationIcon = {
// profile avatar
            Box(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFECEFF1)),
                contentAlignment = Alignment.Center
            ) {
                Text("NS", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications")
            }
            Spacer(modifier = Modifier.width(6.dp))
        },
//        colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = Color.Transparent),
        colors = TopAppBarDefaults.mediumTopAppBarColors(containerColor = Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
    )
}

@Composable
fun SearchAndDateSection(){
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Search by doctor's name") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )
    }
}

@Composable
fun ScheduleCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Dates row
            val dates = listOf("15", "16", "17", "18", "19", "20", "21")
            val days = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
            val scroll = rememberScrollState()
            Row(
                modifier = Modifier.horizontalScroll(scroll),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (i in dates.indices) {
                    val isSelected = i == 3
                    DateChip(day = days[i], date = dates[i], selected = isSelected)
                }
            }

            // Doctors carousel
            val doctors = sampleDoctors
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                items(doctors.size) { idx ->
                    DoctorCard(doctor = doctors[idx])
                }
            }
        }
    }
}

@Composable
fun DateChip(
    day: String,
    date: String,
    selected: Boolean,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (selected) Color(0xFFFFD24D) else Color(0xFFFCF8F9)
    val textColor = if (selected) Color.Black else Color.Gray

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .width(50.dp)
            .height(90.dp)
            .clip(RoundedCornerShape(20.dp)) // Rounded corners, not circular
            .background(backgroundColor)
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = day,
            fontSize = 12.sp,
            color = textColor
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFFEFF3FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = date,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }

    }
}


@Composable
fun DoctorCard(doctor: Doctor) {
    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .width(140.dp)
            .height(120.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Top Row: Initials and Rating
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Initials (Avatar)
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE6F7FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(doctor.initials, fontWeight = FontWeight.Bold)
                }

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD24D),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = doctor.rating.toString(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }
            }

            // Name
            Text(
                text = doctor.name,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            // Speciality
            Text(
                text = doctor.speciality,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

sealed class IconType {
    data class Drawable(@DrawableRes val resId: Int) : IconType()
    data class Vector(val imageVector: ImageVector) : IconType()
}

// Step 2️⃣ - your chip list (can mix drawable + vector safely)
@Composable
fun CategoryChipsRow() {
    val chips = listOf(
        "Hospital" to IconType.Drawable(R.drawable.hospital_building_4821512),
        "Consultant" to IconType.Drawable(R.drawable.consulting_17868047),
        "Admit" to IconType.Vector(Icons.Default.Face)
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        chips.forEach { (label, iconType) ->
            CustomCategoryChip(label = label, iconType = iconType)
        }
    }
}

// Step 3️⃣ - your reusable composable chip
@Composable
fun CustomCategoryChip(
    label: String,
    iconType: IconType,
    backgroundColor: Color = Color.White,
    iconBackgroundColor: Color = Color(0xFFEFF3FF),
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        color = backgroundColor,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 0.dp,
        modifier = Modifier
            .height(46.dp)
            .wrapContentWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Round icon box
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(iconBackgroundColor),
                contentAlignment = Alignment.Center
            ) {
                when (iconType) {
                    is IconType.Drawable -> Icon(
                        painter = painterResource(id = iconType.resId),
                        contentDescription = null,
                        tint = Color.Unspecified, // keeps original SVG colors
                        modifier = Modifier.size(16.dp)
                    )
                    is IconType.Vector -> Icon(
                        imageVector = iconType.imageVector,
                        contentDescription = null,
                        tint = Color(0xFF5E6CE4),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Text(
                text = label,
                fontSize = 14.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun UpcomingHeader() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text("Upcoming Schedule", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("See All", color = Color.Gray)
    }
}

@Composable
fun UpcomingScheduleCard(
    schedule: Schedule,
    @DrawableRes callIconRes: Int = R.drawable.icons8_message_40,
    @DrawableRes messageIconRes: Int = R.drawable.hospital_building_4821512,
    onCallClick: () -> Unit = {},
    onMessageClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // 🔹 First Row: initials + name + specialization + icons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Doctor initials
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE6F7FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = schedule.initials,
                        color = Color(0xFF2196F3),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Doctor name + specialization
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = schedule.doctorName,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E1E1E)
                    )
                    Text(
                        text = schedule.speciality,
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                // Call + Message Icons
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(onClick = onCallClick, modifier = Modifier.size(32.dp)) {
                        Icon(
                            painter = painterResource(id = callIconRes),
                            contentDescription = "Call",
                            tint = Color(0xFF5E6CE4),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onMessageClick, modifier = Modifier.size(32.dp)) {
                        Icon(
                            painter = painterResource(id = messageIconRes),
                            contentDescription = "Message",
                            tint = Color(0xFF5E6CE4),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔹 Second Row: time range capsule
            Surface(
                color = Color(0xFFF6F7F8),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = schedule.timeRange,
                    fontSize = 13.sp,
                    color = Color(0xFF1E1E1E),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

data class Doctor(val name: String, val speciality: String, val rating: Double) {
    val initials: String
        get() = name.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("")
}


data class Schedule(val doctorName: String, val speciality: String, val timeRange: String) {
    val initials: String
        get() = doctorName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("")
}


val sampleDoctors = listOf(
    Doctor("Ralph Edward", "Dentist Specialist", 4.8),
    Doctor("Bessie Cooper", "Surgery Specialist", 4.6),
    Doctor("Annette Black", "Urology Specialist", 4.2)
)


val sampleSchedules = listOf(
    Schedule("Dr. Lailas Russell", "Dermatologist Specialist", "20 September - 12:30 - 10:30 PM"),
    Schedule("Dr. Cries Jacks", "Cardiologist Specialist", "22 September - 10:00 - 11:30 AM"),
    Schedule("Dr. John Doe", "Nephrologist", "24 September - 02:30 - 03:30 PM")
)

@Preview(showBackground = true)
@Composable
fun PreviewDoctorHome() {
    MaterialTheme {
        DoctorHomeScreen()
    }
}