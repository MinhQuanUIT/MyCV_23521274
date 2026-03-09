package com.example.mycv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.mycv.ui.theme.MyCVTheme
import coil.compose.AsyncImage
import kotlinx.coroutines.delay

data class Skill(val name: String, val level: Float)
data class Experience(val role: String, val company: String, val period: String, val highlights: String)
data class Project(val title: String, val description: String, val stack: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCVTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CVApp()
                }
            }
        }
    }
}

@Composable
fun CVApp() {
    val skills = remember {
        listOf(
            Skill("Kotlin", 0.9f),
            Skill("Jetpack Compose", 0.88f),
            Skill("Firebase", 0.8f),
            Skill("REST API", 0.84f),
            Skill("UI/UX", 0.78f)
        )
    }
    val experiences = remember {
        listOf(
            Experience(
                role = "Android Developer Intern",
                company = "Techify Studio",
                period = "2025 - Present",
                highlights = "Built reusable Compose components and improved screen performance by 30%."
            ),
            Experience(
                role = "Mobile Project Lead",
                company = "UIT Team Project",
                period = "2024 - 2025",
                highlights = "Led a team of 4 to ship a campus support app with 5k+ users."
            )
        )
    }
    val projects = remember {
        listOf(
            Project(
                title = "Smart CV Builder",
                description = "A mobile-first CV generator with PDF export and ATS-friendly templates.",
                stack = "Compose, Room, Coroutines"
            ),
            Project(
                title = "Course Tracker",
                description = "Planner app with calendar sync, reminders, and grade analytics.",
                stack = "Kotlin, WorkManager, Firebase"
            )
        )
    }

    val gradientShift = rememberInfiniteTransition(label = "bgShift").animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gradientShift"
    ).value

    val backgroundBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF0F172A),
            Color(0xFF1E293B),
            Color(0xFF0A4D68)
        ),
        start = Offset(0f, 0f),
        end = Offset(gradientShift, gradientShift / 2f + 600f)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { AnimatedSection(0) { ProfileHeaderCard() } }
            item { AnimatedSection(1) { AboutCard() } }
            item { AnimatedSection(2) { SkillsCard(skills = skills) } }
            item { AnimatedSection(3) { ExperienceCard(experiences = experiences) } }
            item { AnimatedSection(4) { ProjectsCard(projects = projects) } }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CVPreview() {
    MyCVTheme {
        CVApp()
    }
}

@Composable
fun AnimatedSection(order: Int, content: @Composable () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(order * 140L)
        visible = true
    }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(600)) +
            slideInVertically(initialOffsetY = { it / 3 }, animationSpec = tween(600))
    ) {
        content()
    }
}

@Composable
fun GlassCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
    ) {
        content()
    }
}

@Composable
fun ProfileHeaderCard() {
    val githubUsername = "your-github-username"

    GlassCard {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.White.copy(alpha = 0.4f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = "https://github.com/$githubUsername.png",
                    contentDescription = "GitHub avatar",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Minh Quan",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Android Developer | UIT Student",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Text(
                    text = "github.com/$githubUsername",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "minhquan.dev@gmail.com  |  +84 123 456 789",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White.copy(alpha = 0.75f)
                )
            }
        }
    }
}

@Composable
fun AboutCard() {
    GlassCard {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Product-minded Android developer focused on performance, delightful UI, and scalable architecture. I enjoy turning complex workflows into clean mobile experiences.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

@Composable
fun SkillsCard(skills: List<Skill>) {
    GlassCard {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Core Skills",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = true,
                    onClick = {},
                    label = { Text("Mobile") },
                    colors = chipColors()
                )
                FilterChip(
                    selected = true,
                    onClick = {},
                    label = { Text("Design System") },
                    colors = chipColors()
                )
            }

            skills.forEach { skill ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(skill.name, color = Color.White, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = "${(skill.level * 100).toInt()}%",
                            color = Color.White.copy(alpha = 0.85f),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    LinearProgressIndicator(
                        progress = { skill.level },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )
                }
            }
        }
    }
}

@Composable
fun ExperienceCard(experiences: List<Experience>) {
    GlassCard {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Experience",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            experiences.forEachIndexed { index, item ->
                ExperienceTimelineItem(
                    item = item,
                    isLast = index == experiences.lastIndex
                )
            }
        }
    }
}

@Composable
fun ExperienceTimelineItem(item: Experience, isLast: Boolean) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Canvas(modifier = Modifier.size(width = 18.dp, height = 86.dp)) {
            val centerX = size.width / 2
            drawCircle(
                color = Color.White,
                radius = 5f,
                center = Offset(centerX, 9f)
            )
            if (!isLast) {
                drawLine(
                    color = Color.White.copy(alpha = 0.6f),
                    start = Offset(centerX, 18f),
                    end = Offset(centerX, size.height),
                    strokeWidth = 3f
                )
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                text = item.role,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${item.company}  |  ${item.period}",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.8f)
            )
            Text(
                text = item.highlights,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun ProjectsCard(projects: List<Project>) {
    GlassCard {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Featured Projects",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            projects.forEach { project ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.White.copy(alpha = 0.06f),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = project.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = project.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                    Text(
                        text = project.stack,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Composable
private fun chipColors() = FilterChipDefaults.filterChipColors(
    containerColor = Color.White.copy(alpha = 0.16f),
    labelColor = Color.White,
    selectedContainerColor = Color.White.copy(alpha = 0.24f),
    selectedLabelColor = Color.White
)