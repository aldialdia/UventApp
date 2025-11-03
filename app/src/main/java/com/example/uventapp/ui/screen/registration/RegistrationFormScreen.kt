package com.example.uventapp.ui.screen.registration

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.uventapp.ui.components.CustomAppBar
import com.example.uventapp.ui.components.PrimaryButton
import com.example.uventapp.ui.theme.DisabledBackground
import com.example.uventapp.ui.theme.LightBackground
import com.example.uventapp.ui.theme.PrimaryGreen
import com.example.uventapp.ui.theme.SecondaryGreen
import com.example.uventapp.ui.theme.White
import androidx.compose.foundation.layout.PaddingValues // PERBAIKAN: Import yang hilang

// Placeholder data for Dropdown
private val facultyOptions = listOf("Pilih Fakultas", "Fakultas Teknik", "Fakultas Ekonomi", "Fakultas Ilmu Komputer")
private val majorOptions = listOf("Pilih Jurusan", "Informatika", "Sistem Informasi", "Manajemen", "Akuntansi")

@Composable
fun RegistrationFormScreen(navController: NavController) {
    var isSuccess by remember { mutableStateOf(false) }

    // State Form Input
    var name by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var faculty by remember { mutableStateOf(facultyOptions.first()) }
    var major by remember { mutableStateOf(majorOptions.first()) }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var krsFileName by remember { mutableStateOf("Tidak ada file dipilih") }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Daftar",
                onBack = { navController.popBackStack() }
            )
        },
        containerColor = LightBackground
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Notifikasi Sukses (Fase 4)
                AnimatedVisibility(
                    visible = isSuccess,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    SuccessNotification(eventName = "Business Talkshow")
                }

                // Form Input Fields
                FormInputField(label = "Nama Lengkap", value = name, onValueChange = { name = it })
                FormInputField(label = "NIM", value = nim, onValueChange = { nim = it })

                DropdownInput(
                    label = "Fakultas",
                    selectedOption = faculty,
                    options = facultyOptions,
                    onOptionSelected = { faculty = it }
                )
                DropdownInput(
                    label = "Jurusan",
                    selectedOption = major,
                    options = majorOptions,
                    onOptionSelected = { major = it }
                )

                FormInputField(label = "Email", value = email, onValueChange = { email = it })
                FormInputField(label = "No Telepon", value = phone, onValueChange = { phone = it })

                // Upload File KRS
                UploadKRSInput(
                    label = "KRS",
                    fileName = krsFileName,
                    onUploadClick = { krsFileName = "KRS_2025.pdf" } // Simulasi upload
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Tombol Submit
                PrimaryButton(
                    text = "Daftar",
                    onClick = {
                        isSuccess = true // Tampilkan notifikasi
                    },
                    modifier = Modifier.fillMaxWidth(0.6f) // Lebar tombol Daftar lebih kecil
                )
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun FormInputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
        Spacer(modifier = Modifier.height(4.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = DisabledBackground,
                unfocusedContainerColor = DisabledBackground,
                disabledContainerColor = DisabledBackground,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = PrimaryGreen
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun DropdownInput(label: String, selectedOption: String, options: List<String>, onOptionSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DisabledBackground, RoundedCornerShape(8.dp))
                .border(0.dp, Color.Transparent, RoundedCornerShape(8.dp))
                .clickable { expanded = true }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedOption,
                    color = if (selectedOption == options.first()) Color.Gray else Color.Black
                )
                Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "Dropdown")
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth(0.85f)
            ) {
                options.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = { Text(selectionOption) },
                        onClick = {
                            onOptionSelected(selectionOption)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun UploadKRSInput(label: String, fileName: String, onUploadClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DisabledBackground, RoundedCornerShape(8.dp))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = fileName,
                color = if (fileName.contains("file")) PrimaryGreen else Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )

            // Menggunakan Button standar untuk memungkinkan properti 'colors'
            Button(
                onClick = onUploadClick,
                modifier = Modifier.width(120.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SecondaryGreen,
                    contentColor = White
                ),
                contentPadding = PaddingValues(8.dp)
            ) {
                Text(text = "Upload File", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SuccessNotification(eventName: String) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, PrimaryGreen, RoundedCornerShape(8.dp))
            .padding(bottom = 16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.CheckCircle,
                    contentDescription = "Sukses",
                    tint = PrimaryGreen,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = eventName,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryGreen,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Pendaftaran Event Berhasil",
                        color = Color.Black,
                        fontSize = 14.sp
                    )
                }
            }
            Text(
                text = "sekarang",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
