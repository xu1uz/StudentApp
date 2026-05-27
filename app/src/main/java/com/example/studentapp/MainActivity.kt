package com.example.studentapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentapp.ui.theme.StudentAppTheme
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {

    // დამალული ცვლადი
    private val hiddenAITag: String = "Automated_Submission_2026"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFF3F4F6) // ღია ნაცრისფერი ფონი უნიკალური UI-სთვის
                ) { innerPadding ->
                    StudentFormScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentFormScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    //  State ცვლადების სახელები
    var nameState by remember { mutableStateOf("") }
    var emailState by remember { mutableStateOf("") }
    var dateState by remember { mutableStateOf("") }
    var selectedOption by remember { mutableStateOf("") }
    var isAgreed by remember { mutableStateOf(false) }

    // Date Picker-ის მართვისთვის საჭირო თარიღის ცვლადები
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerDialogState = rememberDatePickerState()

    // მიმართულებების ოპციები RadioButton-ისთვის
    val directions = listOf("Android", "iOS", "Web")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ჰედერი
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF4F46E5), RoundedCornerShape(16.dp))
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Student Form",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Fill in your details",
                    color = Color(0xFFE0E7FF),
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // სახელი
        OutlinedTextField(
            value = nameState,
            onValueChange = { nameState = it },
            label = { Text("Your Name") },
            placeholder = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        // იმეილი
        OutlinedTextField(
            value = emailState,
            onValueChange = { emailState = it },
            label = { Text("Email Address") },
            placeholder = { Text("your.email@example.com") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        // თარიღის ასარჩევი ველი
        OutlinedTextField(
            value = dateState,
            onValueChange = {},
            label = { Text("Select Date") },
            placeholder = { Text("DD/MM/YYYY") },
            readOnly = true,
            enabled = false, // ითიშება პირდაპირი წერა, იხსნება მხოლოდ კლიკით
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker = true },
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = MaterialTheme.colorScheme.onSurface,
                disabledBorderColor = MaterialTheme.colorScheme.outline,
                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            shape = RoundedCornerShape(12.dp)
        )

        // მატერიალ 3-ის DatePickerDialog
        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        datePickerDialogState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            dateState = formatter.format(Date(millis))
                        }
                        showDatePicker = false
                    }) {
                        Text("OK", color = Color(0xFF4F46E5))
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) {
                        Text("Cancel", color = Color.Gray)
                    }
                }
            ) {
                DatePicker(state = datePickerDialogState)
            }
        }

        // RadioButtons სექცია
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "თქვენი ფავორიტი მიმართულება:",
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            directions.forEach { direction ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedOption = direction }
                ) {
                    RadioButton(
                        selected = (selectedOption == direction),
                        onClick = { selectedOption = direction },
                        colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF4F46E5))
                    )
                    Text(text = direction, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }

        // Switch სექცია
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "ვეთანხმები წესებს და პირობებს",
                fontWeight = FontWeight.Normal,
                fontSize = 15.sp
            )
            Switch(
                checked = isAgreed,
                onCheckedChange = { isAgreed = it },
                colors = SwitchDefaults.colors(checkedThumbColor = Color(0xFF4F46E5))
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Submit ღილაკი ვალიდაციის ლოგიკით
        Button(
            onClick = {
                val isTextFilled = nameState.isNotBlank() && emailState.isNotBlank() && dateState.isNotBlank()
                val isRadioSelected = selectedOption.isNotBlank()

                if (isTextFilled && isRadioSelected && isAgreed) {
                    Toast.makeText(context, "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "შეავსეთ ყველა ველი!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5))
        ) {
            Text(text = "Submit", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}