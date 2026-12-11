package com.routiny.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF17324A)
private val Teal = Color(0xFF4D817B)
private val Gold = Color(0xFFD9B46C)
private val Page = Color(0xFFF4F6F8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RoutinyRoot() }
    }
}

private enum class Tab(val label: String) {
    WORSHIP("عبادة"), GROWTH("تطوير ولياقة"), ROUTINE("روتيني"), TIMER("تايمر"), TESTS("اختبار")
}

@Composable
private fun RoutinyRoot() {
    var selected by remember { mutableStateOf(Tab.ROUTINE) }
    var showAdd by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<String>()) }

    MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal, tertiary = Gold, background = Page)) {
        Scaffold(
            containerColor = Page,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    Tab.entries.forEach { tab ->
                        val icon = when (tab) {
                            Tab.WORSHIP -> Icons.Default.AutoAwesome
                            Tab.GROWTH -> Icons.Default.FitnessCenter
                            Tab.ROUTINE -> Icons.Default.TaskAlt
                            Tab.TIMER -> Icons.Default.Timer
                            Tab.TESTS -> Icons.Default.Quiz
                        }
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = { Icon(icon, contentDescription = tab.label) },
                            label = { Text(tab.label, fontSize = 10.sp, maxLines = 1) }
                        )
                    }
                }
            },
            floatingActionButton = {
                if (selected == Tab.ROUTINE) {
                    FloatingActionButton(onClick = { showAdd = true }, containerColor = Navy, contentColor = Color.White) {
                        Icon(Icons.Default.Add, contentDescription = "إضافة مهمة")
                    }
                }
            }
        ) { insets ->
            Column(Modifier.fillMaxSize().padding(insets).padding(horizontal = 18.dp)) {
                Spacer(Modifier.height(18.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // الرمز مجرد شكل هندسي؛ لا يحتوي على اسم التطبيق أو حروفه.
                    Box(Modifier.size(46.dp).background(Navy, RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Gold, modifier = Modifier.size(25.dp))
                    }
                    Spacer(Modifier.width(11.dp))
                    Column(Modifier.weight(1f)) {
                        Text("روتيني", color = Navy, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        Text("نظّم يومك، وواصل تقدّمك", color = Color.Gray, fontSize = 12.sp)
                    }
                    IconButton(onClick = {}) { Icon(Icons.Default.NotificationsNone, contentDescription = "الإشعارات") }
                    IconButton(onClick = {}) { Icon(Icons.Default.Settings, contentDescription = "الإعدادات") }
                }
                Spacer(Modifier.height(20.dp))
                when (selected) {
                    Tab.ROUTINE -> {
                        Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(23.dp)) {
                            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                                Text("ابدأ يومك بخطوة", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                                Text("كل إنجاز صغير يقرّبك من هدفك", color = Color(0xFFDCE6EC), fontSize = 13.sp)
                                Spacer(Modifier.height(17.dp))
                                LinearProgressIndicator(progress = { 0f }, modifier = Modifier.fillMaxWidth(), color = Gold, trackColor = Color(0xFF536A7B))
                            }
                        }
                        Spacer(Modifier.height(18.dp))
                        Text("مهام اليوم", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        if (tasks.isEmpty()) {
                            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                                Column(Modifier.fillMaxWidth().padding(25.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(Icons.Default.EventNote, contentDescription = null, tint = Teal, modifier = Modifier.size(34.dp))
                                    Spacer(Modifier.height(8.dp))
                                    Text("لسه مفيش مهام", color = Navy, fontWeight = FontWeight.SemiBold)
                                    Text("اضغط + لإضافة أول مهمة ليومك", color = Color.Gray, fontSize = 12.sp)
                                }
                            }
                        } else {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                                items(tasks.size) { index ->
                                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                                        Row(Modifier.fillMaxWidth().padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.RadioButtonUnchecked, contentDescription = null, tint = Teal)
                                            Spacer(Modifier.width(10.dp))
                                            Text(tasks[index], Modifier.weight(1f), color = Navy)
                                            IconButton(onClick = { tasks = tasks.toMutableList().also { it.removeAt(index) } }) {
                                                Icon(Icons.Default.DeleteOutline, contentDescription = "حذف")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else -> {
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.fillMaxWidth().padding(25.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(selected.label, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(7.dp))
                                Text("سيتم بناء تفاصيل هذا القسم ضمن مراحل التطوير.", color = Color.Gray, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }
        if (showAdd) {
            AlertDialog(
                onDismissRequest = { showAdd = false },
                title = { Text("إضافة مهمة") },
                text = { OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("اسم المهمة") }, singleLine = true) },
                confirmButton = {
                    TextButton(onClick = {
                        if (title.isNotBlank()) tasks = tasks + title.trim()
                        title = ""
                        showAdd = false
                    }) { Text("حفظ") }
                },
                dismissButton = { TextButton(onClick = { showAdd = false }) { Text("إلغاء") } }
            )
        }
    }
}
