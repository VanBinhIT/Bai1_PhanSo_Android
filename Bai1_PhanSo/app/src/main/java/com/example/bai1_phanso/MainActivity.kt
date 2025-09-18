package com.example.bai1_phanso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppPhanSoScreen() }
    }
}

@Composable
fun AppPhanSoScreen() {
    // Nhập liệu cho sp1103
    var tu1 by remember { mutableStateOf("1") }
    var mau1 by remember { mutableStateOf("2") }

    // Nhập liệu cho sp2103
    var tu2 by remember { mutableStateOf("3") }
    var mau2 by remember { mutableStateOf("4") }

    // Kết quả spTong103
    var ketQua by remember { mutableStateOf("—") }
    var thongBao by remember { mutableStateOf<String?>(null) }

    fun taoPhanSo1(): PhanSo = PhanSo(tu1.toIntOrNull() ?: 0, (mau1.toIntOrNull() ?: 1).let { if (it == 0) 1 else it })
    fun taoPhanSo2(): PhanSo = PhanSo(tu2.toIntOrNull() ?: 0, (mau2.toIntOrNull() ?: 1).let { if (it == 0) 1 else it })

    var sp1103 by remember { mutableStateOf(PhanSo()) }
    var sp2103 by remember { mutableStateOf(PhanSo()) }
    var spTong103 by remember { mutableStateOf(PhanSo()) }

    fun capNhatTuInput() {
        try {
            sp1103 = taoPhanSo1()
            sp2103 = taoPhanSo2()
            thongBao = null
        } catch (e: Exception) {
            thongBao = e.message
        }
    }

    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Ứng dụng Phân Số (MSV ...103)", style = MaterialTheme.typography.titleLarge)

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NhapPhanSo("sp1103", tu1, { tu1 = it }, mau1, { mau1 = it })
                    NhapPhanSo("sp2103", tu2, { tu2 = it }, mau2, { mau2 = it })
                }

                if (thongBao != null) {
                    Text("Lỗi: $thongBao", color = MaterialTheme.colorScheme.error)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = {
                        try {
                            capNhatTuInput()
                            spTong103 = sp1103.cong(sp2103)
                            ketQua = "spTong103 = ${spTong103.toString()}"
                        } catch (e: Exception) { ketQua = "Lỗi: ${e.message}" }
                    }) { Text("Cộng") }

                    Button(onClick = {
                        try {
                            capNhatTuInput()
                            spTong103 = sp1103.tru(sp2103)
                            ketQua = "spTong103 = ${spTong103.toString()}"
                        } catch (e: Exception) { ketQua = "Lỗi: ${e.message}" }
                    }) { Text("Trừ") }

                    Button(onClick = {
                        try {
                            capNhatTuInput()
                            spTong103 = sp1103.nhan(sp2103)
                            ketQua = "spTong103 = ${spTong103.toString()}"
                        } catch (e: Exception) { ketQua = "Lỗi: ${e.message}" }
                    }) { Text("Nhân") }

                    Button(onClick = {
                        try {
                            capNhatTuInput()
                            spTong103 = sp1103.chia(sp2103)
                            ketQua = "spTong103 = ${spTong103.toString()}"
                        } catch (e: Exception) { ketQua = "Lỗi: ${e.message}" }
                    }) { Text("Chia") }
                }

                Divider()

                Text("Kết quả:", style = MaterialTheme.typography.titleMedium)
                Text(ketQua, style = MaterialTheme.typography.bodyLarge)

                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    capNhatTuInput()
                    val a = sp1103
                    val toiGian = a.toiGian()
                    val laTG = a.laToiGian()
                    val g = PhanSo.gcd(kotlin.math.abs(a.tuSo), kotlin.math.abs(a.mauSo))
                    ketQua = "sp1103 = $a; Tối giản? $laTG; Dạng TG: $toiGian; USCLN(tử, mẫu) = $g"
                }) { Text("Kiểm tra sp1103") }
            }
        }
    }
}

@Composable
private fun NhapPhanSo(
    label: String,
    tu: String, onTuChange: (String) -> Unit,
    mau: String, onMauChange: (String) -> Unit
) {
    Card(

        elevation = CardDefaults.cardElevation()
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(label, style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = tu, onValueChange = onTuChange,
                label = { Text("Tử số") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = mau, onValueChange = onMauChange,
                label = { Text("Mẫu số (≠ 0)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Ví dụ: 1/2")
            }
        }
    }
}
