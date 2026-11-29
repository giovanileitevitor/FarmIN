package br.farmin.ui.screens.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.farmin.ui.theme.DividerColor
import br.farmin.ui.theme.FarmGreen
import br.farmin.ui.theme.LightGreen
import br.farmin.ui.theme.PageBackground
import br.farmin.ui.theme.TextPrimary
import br.farmin.ui.theme.TextSecondary

@Composable
fun HomeScreen() {
    Scaffold(
        containerColor = PageBackground,
        topBar = { HomeTopBar(modifier = Modifier.statusBarsPadding()) }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            ProductionSummary()
            Spacer(Modifier.height(20.dp))
            TelemetrySection()
            Spacer(Modifier.height(20.dp))
            PlantationSection()
            Spacer(Modifier.height(20.dp))
            RecentActivitySection()
        }
    }
}

@Composable
private fun HomeTopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().height(42.dp).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.LocalFlorist,
            contentDescription = null,
            tint = FarmGreen,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text("FarmIN", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        Spacer(Modifier.weight(1f))
        HeaderAction(Icons.Filled.Settings, "Configurações")
        HeaderAction(Icons.Filled.Notifications, "Notificações")
        Surface(color = FarmGreen, shape = CircleShape, modifier = Modifier.size(30.dp)) {
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Perfil",
                tint = Color.White,
                modifier = Modifier.padding(4.dp)
            )
        }
    }
}

@Composable
private fun HeaderAction(icon: androidx.compose.ui.graphics.vector.ImageVector, description: String) {
    Icon(
        icon,
        contentDescription = description,
        tint = TextPrimary,
        modifier = Modifier.padding(horizontal = 8.dp).size(18.dp)
    )
}

@Composable
private fun ProductionSummary() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Text(
                "UNIDADE DE PRODUÇÃO",
                fontSize = 9.sp,
                letterSpacing = 0.6.sp,
                color = TextSecondary
            )
            Spacer(Modifier.height(3.dp))
            Text(
                "Estufa Alpha - Morangos",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            Spacer(Modifier.height(7.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusPill("Online (Conectada via MQTT)", LightGreen, FarmGreen, Icons.Filled.CheckCircle)
            }
            Spacer(Modifier.height(5.dp))
            Text("◷ Atualizado há 1 min", fontSize = 10.sp, color = TextSecondary)
        }
    }
}

@Composable
private fun TelemetrySection() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("⌁", color = FarmGreen, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(5.dp))
            Text(
                "Telemetria em Tempo Real",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Text("3 Ativos", fontSize = 10.sp, color = FarmGreen)
        }
        Spacer(Modifier.height(8.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TelemetryMetric(
                    Icons.Filled.WbSunny,
                    "Temperatura",
                    "24.8",
                    "°C",
                    "Ideal",
                    Modifier.weight(1f)
                )
                MetricDivider()
                TelemetryMetric(
                    Icons.Filled.WaterDrop,
                    "Umidade",
                    "78",
                    "%",
                    "Ótimo",
                    Modifier.weight(1f)
                )
                MetricDivider()
                TelemetryMetric(
                    Icons.Filled.Bolt,
                    "Condutividade",
                    "1.8",
                    "mS/cm",
                    "Balanceada",
                    Modifier.weight(1f)
                )
            }
            Box(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
                Spacer(Modifier.fillMaxWidth().height(1.dp).background(DividerColor))
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF0F7FA))
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Filled.ShowChart, null, tint = FarmGreen, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(7.dp))
                Text(
                    "Histórico dos Parâmetros",
                    fontSize = 11.sp,
                    color = FarmGreen,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = FarmGreen, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.height(2.dp))
        }
    }
}

@Composable
private fun TelemetryMetric(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    unit: String,
    status: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 3.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(color = Color(0xFFEAF4F8), shape = RoundedCornerShape(6.dp)) {
            Icon(icon, null, tint = FarmGreen, modifier = Modifier.padding(6.dp).size(15.dp))
        }
        Spacer(Modifier.height(5.dp))
        Text(title, fontSize = 9.sp, color = TextSecondary, maxLines = 1)
        Row(verticalAlignment = Alignment.Bottom) {
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Spacer(Modifier.width(2.dp))
            Text(unit, fontSize = 9.sp, color = TextSecondary, modifier = Modifier.padding(bottom = 2.dp))
        }
        Surface(color = LightGreen, shape = CircleShape) {
            Text(
                status,
                color = FarmGreen,
                fontSize = 8.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
            )
        }
    }
}

@Composable
private fun MetricDivider() {
    Spacer(Modifier.width(1.dp).height(58.dp).background(DividerColor))
}

@Composable
private fun PlantationSection() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.CameraAlt, null, tint = FarmGreen, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(5.dp))
            Text(
                "Registro Visual da Plantação",
                fontSize = 14.sp,
                lineHeight = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Text(
                "Visão\nComputacional",
                fontSize = 8.sp,
                lineHeight = 10.sp,
                color = TextSecondary
            )
        }
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(146.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            GreenhouseIllustration(Modifier.fillMaxSize())
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ImageLabel("▣  Câmera da Estufa 01")
                ImageLabel("Calha Hidropônica")
            }
            Column(
                modifier = Modifier.align(Alignment.BottomStart).padding(10.dp)
            ) {
                Text("Última Tomada", color = Color.White, fontSize = 9.sp)
                Text("◷ Hoje às 14:32", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
            }
            Surface(
                color = FarmGreen,
                shape = CircleShape,
                modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
            ) {
                Text(
                    "Brix Est. 8.4°",
                    color = Color.White,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("●  Lente limpa", fontSize = 10.sp, color = FarmGreen)
                Text("    Resolução 2K", fontSize = 9.sp, color = TextSecondary)
            }
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF064B3A)),
                shape = RoundedCornerShape(8.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Icon(Icons.Filled.CameraAlt, null, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(5.dp))
                Text("Capturar Nova\nFoto", fontSize = 10.sp, lineHeight = 12.sp)
            }
        }
    }
}

@Composable
private fun ImageLabel(text: String) {
    Surface(color = Color.White.copy(alpha = 0.9f), shape = CircleShape) {
        Text(
            text,
            fontSize = 8.sp,
            color = TextPrimary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun GreenhouseIllustration(modifier: Modifier = Modifier) {
    Canvas(
        modifier
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF9BC8C0), Color(0xFF427A5D), Color(0xFF1F563F))
                )
            )
    ) {
        val w = size.width
        val h = size.height
        val frameColor = Color(0xFFDCE8DF).copy(alpha = 0.75f)
        drawLine(frameColor, Offset(0f, h * 0.14f), Offset(w, h * 0.14f), 3f)
        drawLine(frameColor, Offset(w * 0.12f, 0f), Offset(w * 0.12f, h * 0.48f), 3f)
        drawLine(frameColor, Offset(w * 0.88f, 0f), Offset(w * 0.88f, h * 0.48f), 3f)
        drawLine(frameColor, Offset(w * 0.5f, 0f), Offset(w * 0.5f, h * 0.42f), 2f)
        drawLine(frameColor, Offset(0f, h * 0.4f), Offset(w, h * 0.4f), 2f)

        drawRect(Color(0xFF345D3D), topLeft = Offset(0f, h * 0.43f), size = Size(w, h * 0.57f))
        for (row in 0..3) {
            val y = h * (0.53f + row * 0.12f)
            drawLine(Color(0xFFE3D8C0), Offset(0f, y), Offset(w, y + h * 0.08f), 5f)
            for (plant in 0..9) {
                val x = w * (plant / 9f)
                val plantY = y - h * 0.025f
                drawLine(Color(0xFFB7D18B), Offset(x, plantY), Offset(x, plantY - h * 0.045f), 2f)
                drawCircle(Color(0xFF8FBE69), radius = 4f, center = Offset(x - 3f, plantY - h * 0.04f))
                drawCircle(Color(0xFF6D9E52), radius = 4f, center = Offset(x + 3f, plantY - h * 0.05f))
                drawCircle(Color(0xFFE65C55), radius = 2f, center = Offset(x, plantY - h * 0.018f))
            }
        }
        val path = Path().apply {
            moveTo(w * 0.42f, h * 0.45f)
            lineTo(w * 0.58f, h * 0.45f)
            lineTo(w * 0.64f, h)
            lineTo(w * 0.36f, h)
            close()
        }
        drawPath(path, Color(0xFFB5A68D).copy(alpha = 0.8f))
        drawLine(Color.White.copy(alpha = 0.35f), Offset(w * 0.5f, h * 0.45f), Offset(w * 0.5f, h), 2f)
    }
}

@Composable
private fun RecentActivitySection() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.WaterDrop, null, tint = FarmGreen, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(5.dp))
            Text(
                "Últimos Acionamentos",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Text("Ver todos ›", fontSize = 10.sp, color = FarmGreen, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(8.dp))
        ActivityItem(
            Icons.Filled.WaterDrop,
            "Ligar Água (Gotejamento)",
            "Executado via Rotina Automática • Hoje, 14:15",
            "Sucesso",
            LightGreen,
            FarmGreen
        )
        ActivityItem(
            Icons.Filled.Air,
            "Ligar Ventilação (Exaustor)",
            "Acionado por limite de temperatura • Hoje, 13:40",
            "Ativo",
            Color(0xFFE6F1F4),
            Color(0xFF376A78)
        )
        ActivityItem(
            Icons.Filled.WbSunny,
            "Ligar Sombra (Tela)",
            "Acionamento manual do operador • Hoje, 11:20",
            "Finalizado",
            Color(0xFFF0F1F2),
            Color(0xFF59615F)
        )
        ActivityItem(
            Icons.Filled.WaterDrop,
            "Desligar Água",
            "Tempo de irrigação finalizado • Hoje, 10:15",
            "Desligado",
            Color(0xFFF0F1F2),
            Color(0xFF59615F)
        )
    }
}

@Composable
private fun ActivityItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    status: String,
    statusBackground: Color,
    statusForeground: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 7.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(color = Color(0xFFEAF4F8), shape = RoundedCornerShape(8.dp)) {
                Icon(icon, null, tint = Color(0xFF456B6B), modifier = Modifier.padding(8.dp).size(18.dp))
            }
            Spacer(Modifier.width(9.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    description,
                    fontSize = 8.sp,
                    color = TextSecondary,
                    maxLines = 2,
                    lineHeight = 10.sp,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(5.dp))
            Surface(color = statusBackground, shape = CircleShape) {
                Text(
                    status,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Medium,
                    color = statusForeground,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun StatusPill(
    text: String,
    background: Color,
    foreground: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    Surface(color = background, shape = CircleShape) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(icon, null, tint = foreground, modifier = Modifier.size(10.dp))
                Spacer(Modifier.width(4.dp))
            }
            Text(text, fontSize = 9.sp, color = foreground, fontWeight = FontWeight.Medium)
        }
    }
}
