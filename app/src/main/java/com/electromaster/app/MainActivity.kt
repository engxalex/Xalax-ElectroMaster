package com.electromaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.sqrt

private val Navy = Color(0xFF10243A)
private val Blue = Color(0xFF176B87)
private val Pale = Color(0xFFF2F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ElectroMasterApp() }
    }
}

data class Module(val en: String, val ar: String, val detailEn: String, val detailAr: String)

private val modules = listOf(
    Module("Electrical Loads", "الأحمال الكهربائية", "Load, demand & diversity", "الأحمال ومعاملات الطلب والتنوع"),
    Module("Cable Sizing", "حساب الكابلات", "Current capacity & voltage drop", "تحمل التيار وهبوط الجهد"),
    Module("Protection & Panels", "الحماية واللوحات", "Breakers, fault level & panels", "القواطع ومستوى القصر واللوحات"),
    Module("Motors & Pumps", "المحركات والمضخات", "Motor and pump calculations", "حسابات المحركات والمضخات"),
    Module("Transformers & Generators", "المحولات والمولدات", "kVA and source sizing", "حسابات القدرات والمصادر"),
    Module("Earthing & Lightning", "التأريض والصواعق", "Grounding and protection", "التأريض والحماية"),
    Module("Lighting Design", "تصميم الإضاءة", "Lux, lumens & fixture count", "اللوكس واللومن وعدد وحدات الإنارة"),
    Module("Panel Schedule", "جدول اللوحات", "Circuits, phases & load balance", "الدوائر والفازات وتوزيع الأحمال"),
    Module("Conduits & Cable Tray", "المواسير والكابل تراي", "Fill, layout & quantity takeoff", "الإشغال والتوزيع وحصر الكميات"),
    Module("Duct Bank & Trenches", "الدكت بنك والخنادق", "Underground route quantities", "حصر مسارات البنية التحتية"),
    Module("Instrumentation & PLC", "أجهزة القياس و PLC", "I/O, signals & instrument index", "النقاط والإشارات وفهرس الأجهزة"),
    Module("SCADA", "سكادا", "Tags, alarms & architecture", "التاجات والإنذارات والمعمارية"),
    Module("BOQ & Reports", "حصر الكميات والتقارير", "Project quantities & reports", "كميات المشروعات والتقارير")
)

@Composable
fun ElectroMasterApp() {
    var isArabic by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf<Module?>(null) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = Pale)) {
        Surface(Modifier.fillMaxSize(), color = Pale) {
            if (selected == null) {
                Dashboard(isArabic, { isArabic = !isArabic }) { selected = it }
            } else {
                ModuleScreen(selected!!, isArabic) { selected = null }
            }
        }
    }
}

@Composable
fun Dashboard(ar: Boolean, toggleLanguage: () -> Unit, onSelect: (Module) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxWidth().background(Navy).padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("ELECTRO MASTER", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text(if (ar) "منصة الحسابات والتصميم الكهربائي" else "Electrical Engineering Suite",
                        color = Color(0xFFB9CADB), fontSize = 12.sp)
                }
                TextButton(onClick = toggleLanguage) {
                    Text(if (ar) "EN" else "عربي", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(18.dp))
            Text(if (ar) "مرحباً بك في أدواتك الهندسية" else "Welcome to your engineering tools",
                color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(if (ar) "IEC + Egyptian Code | Version 1.0" else "IEC + Egyptian Code | Version 1.0",
                color = Color(0xFFB9CADB), fontSize = 12.sp)
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text(if (ar) "الأقسام الهندسية" else "ENGINEERING MODULES",
                fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.weight(1f))
            Text("${modules.size} ${if (ar) "قسم" else "modules"}", color = Color.Gray, fontSize = 12.sp)
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(modules) { module ->
                Card(
                    modifier = Modifier.fillMaxWidth().height(132.dp).clickable { onSelect(module) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.fillMaxSize().padding(13.dp), verticalArrangement = Arrangement.SpaceBetween) {
                        Icon(Icons.Default.ElectricalServices, contentDescription = null, tint = Blue, modifier = Modifier.size(27.dp))
                        Column {
                            Text(if (ar) module.ar else module.en, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(if (ar) module.detailAr else module.detailEn, color = Color.Gray, fontSize = 10.sp, lineHeight = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModuleScreen(module: Module, ar: Boolean, back: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().background(Navy).padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = back) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            Text(if (ar) module.ar else module.en, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
        when (module.en) {
            "Electrical Loads" -> ThreePhaseCalculator(ar)
            "Lighting Design" -> LightingCalculator(ar)
            else -> PlaceholderModule(module, ar)
        }
    }
}

@Composable
fun ThreePhaseCalculator(ar: Boolean) {
    var power by remember { mutableStateOf("100") }
    var voltage by remember { mutableStateOf("400") }
    var pf by remember { mutableStateOf("0.9") }
    var efficiency by remember { mutableStateOf("1.0") }
    val p = power.toDoubleOrNull()
    val v = voltage.toDoubleOrNull()
    val f = pf.toDoubleOrNull()
    val e = efficiency.toDoubleOrNull()
    val valid = p != null && v != null && f != null && e != null &&
        p > 0 && v > 0 && f > 0 && f <= 1 && e > 0 && e <= 1
    val current = if (valid) (p!! * 1000.0) / (sqrt(3.0) * v!! * f!! * e!!) else null

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text(if (ar) "حساب تيار ثلاثي الأوجه" else "Three-phase current",
            fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(if (ar) "أدخل القدرة والجهد ومعامل القدرة والكفاءة." else "Enter power, voltage, power factor and efficiency.",
            color = Color.Gray, fontSize = 13.sp)
        Spacer(Modifier.height(16.dp))
        InputField(if (ar) "القدرة kW" else "Power kW", power) { power = it }
        InputField(if (ar) "جهد الخط V" else "Line voltage V", voltage) { voltage = it }
        InputField(if (ar) "معامل القدرة PF" else "Power factor PF", pf) { pf = it }
        InputField(if (ar) "الكفاءة η (للحمل/المحرك)" else "Efficiency η (load/motor)", efficiency) { efficiency = it }
        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text(if (ar) "التيار المحسوب" else "Calculated current", color = Color.Gray)
                Text(current?.let { "%.2f A".format(it) } ?: "—",
                    color = Blue, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("I = P / (√3 × V × PF × η)", fontSize = 12.sp, color = Color.Gray)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            if (ar) "تنبيه: هذه نتيجة حساب تيار مبدئية. لا تستخدمها وحدها لاختيار الكابل أو القاطع؛ يلزم التحقق من ظروف التركيب ومعايير التصميم." 
            else "Note: This is a preliminary current calculation. Do not use it alone to select a cable or breaker; installation conditions and design standards must be checked.",
            color = Color(0xFF8A4B00), fontSize = 12.sp
        )
    }
}

@Composable
fun LightingCalculator(ar: Boolean) {
    var area by remember { mutableStateOf("100") }
    var lux by remember { mutableStateOf("300") }
    var lumens by remember { mutableStateOf("4000") }
    var uf by remember { mutableStateOf("0.6") }
    var mf by remember { mutableStateOf("0.8") }
    val a = area.toDoubleOrNull()
    val l = lux.toDoubleOrNull()
    val lm = lumens.toDoubleOrNull()
    val u = uf.toDoubleOrNull()
    val m = mf.toDoubleOrNull()
    val valid = a != null && l != null && lm != null && u != null && m != null &&
        a > 0 && l > 0 && lm > 0 && u > 0 && u <= 1 && m > 0 && m <= 1
    val count = if (valid) kotlin.math.ceil((a!! * l!!) / (lm!! * u!! * m!!)).toInt() else null
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text(if (ar) "حساب عدد وحدات الإضاءة" else "Lighting fixture quantity",
            fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(if (ar) "طريقة اللومن — تقدير أولي باستخدام UF و MF." else "Lumen method — preliminary estimate using UF and MF.",
            color = Color.Gray, fontSize = 13.sp)
        Spacer(Modifier.height(16.dp))
        InputField(if (ar) "مساحة المكان m²" else "Room area m²", area) { area = it }
        InputField(if (ar) "شدة الإضاءة المطلوبة Lux" else "Required illuminance Lux", lux) { lux = it }
        InputField(if (ar) "فيض الوحدة Lumen" else "Luminaire flux Lumen", lumens) { lumens = it }
        InputField(if (ar) "معامل الاستفادة UF (0–1)" else "Utilization factor UF (0–1)", uf) { uf = it }
        InputField(if (ar) "معامل الصيانة MF (0–1)" else "Maintenance factor MF (0–1)", mf) { mf = it }
        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text(if (ar) "عدد وحدات الإنارة المقترح" else "Estimated fixture quantity", color = Color.Gray)
                Text(count?.toString() ?: "—", color = Blue, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("N = (Area × Lux) / (Lumens × UF × MF)", fontSize = 12.sp, color = Color.Gray)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            if (ar) "تنبيه: هذه طريقة تقديرية أولية ولا تغني عن تصميم الإضاءة باستخدام بيانات IES/LDT والتحقق من الانتظام والوهج والانعكاسات ومتطلبات الكود." 
            else "Note: This is a preliminary estimate, not a complete lighting design. Verify with IES/LDT photometry, uniformity, glare, reflectances and applicable code requirements.",
            color = Color(0xFF8A4B00), fontSize = 12.sp
        )
    }
}

@Composable
fun InputField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value, onValueChange = onChange, label = { Text(label) },
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

@Composable
fun PlaceholderModule(module: Module, ar: Boolean) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Icon(Icons.Default.Construction, contentDescription = null, tint = Blue, modifier = Modifier.size(42.dp))
        Text(if (ar) "وحدة ضمن خطة التنفيذ" else "Module in implementation plan",
            fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Text(if (ar) module.detailAr else module.detailEn, color = Color.Gray)
        Text(
            if (ar) "سيتم إضافة أدوات التصميم والحسابات وحصر الكميات والتقارير لهذه الوحدة في المراحل التالية. لن يتم اعتماد نتائج هندسية قبل إدخال متطلبات الكود وبيانات المشروع." 
            else "Design, calculation, quantity takeoff and reporting tools will be added in upcoming stages. Engineering outputs will not be treated as approved until project inputs and applicable code requirements are verified.",
            fontSize = 14.sp
        )
    }
}
