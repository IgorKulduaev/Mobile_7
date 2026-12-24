package com.example.jetpack2.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack2.R

@Composable
fun CatalogScreen(onProductClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        CatalogHeader()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                CategoryCard(
                    title = "Clothes",
                    count = "345",
                    background = PalePink,
                    foreground = PinkText,
                    height = 226.dp
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Checkroom,
                        contentDescription = null,
                        tint = PinkText,
                        modifier = Modifier.size(44.dp)
                    )
                }

                CassetteCard(height = 150.dp)

                CategoryCard(
                    title = "Memes",
                    count = null,
                    background = PaleMint,
                    foreground = DarkText,
                    height = 152.dp
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = Cyan,
                        modifier = Modifier.size(46.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                CategoryCard(
                    title = "Games",
                    count = "1 456",
                    background = Purple,
                    foreground = Color.White,
                    height = 208.dp
                ) {
                    Icon(
                        imageVector = Icons.Outlined.SportsEsports,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                }

                CategoryCard(
                    title = "Shoes",
                    count = "4 455",
                    background = PaleLilac,
                    foreground = Violet,
                    height = 176.dp,
                    onClick = onProductClick
                ) {
                    SneakerIcon(
                        color = Violet,
                        modifier = Modifier.size(width = 54.dp, height = 32.dp)
                    )
                }

                CategoryCard(
                    title = "Music",
                    count = null,
                    background = DeepPurple,
                    foreground = Color.White,
                    height = 96.dp
                ) {}
            }
        }
    }
}

@Composable
private fun CategoryCard(
    title: String,
    count: String?,
    background: Color,
    foreground: Color,
    height: Dp,
    onClick: () -> Unit = {},
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(20.dp))
            .background(background)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 14.dp)
        ) {
            Text(
                text = title,
                color = foreground,
                fontSize = 15.sp,
                lineHeight = 19.sp,
                fontWeight = FontWeight.Bold
            )

            if (count != null) {
                Spacer(Modifier.height(5.dp))
                Text(
                    text = count,
                    color = foreground.copy(alpha = 0.65f),
                    fontSize = 11.sp
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(14.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun CassetteCard(height: Dp) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(20.dp))
            .background(Cyan)
    ) {
        Image(
            painter = painterResource(R.drawable.cassette),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 16.dp, y = 16.dp)
                .size(width = 132.dp, height = 96.dp)
        )

        Column(
            modifier = Modifier.padding(start = 16.dp, top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = "Audio\nCassettes",
                color = Color.White,
                fontSize = 15.sp,
                lineHeight = 19.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "1 005",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun CatalogHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(206.dp)
            .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
    ) {
        WaveHeader()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.GridView,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )

                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Поиск",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Text(
                text = "Catalog",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 46.dp)
            )

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 14.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(DeepPurple)
                    .padding(horizontal = 20.dp, vertical = 17.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Sort",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Filters",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.width(10.dp))
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(Violet),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "4",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WaveHeader() {
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .background(Purple)
    ) {
        val amplitude = size.height / 26f
        val step = amplitude * 2.6f
        val stroke = size.height / 44f

        for (index in -2..20) {
            val y = index * (size.height / 15f)
            val path = Path().apply {
                moveTo(-step, y)
                var x = -step
                var up = true
                while (x < size.width + step) {
                    quadraticTo(
                        x + step / 2f,
                        if (up) y - amplitude else y + amplitude,
                        x + step,
                        y
                    )
                    x += step
                    up = !up
                }
            }

            drawPath(
                path = path,
                color = if (index % 2 == 0) Cyan else Violet.copy(alpha = 0.5f),
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun SneakerIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = h / 6f

        fun point(x: Float, y: Float) = Offset(w * x / 100f, h * y / 56f)

        val outline = listOf(
            2f to 48f, 4f to 40f, 10f to 34f, 18f to 31f, 26f to 30f, 32f to 29f,
            36f to 26f, 40f to 23f, 44f to 21f, 48f to 14f, 56f to 11f, 64f to 11f,
            70f to 15f, 74f to 22f, 78f to 32f, 82f to 39f, 88f to 44f, 92f to 47f
        )

        val path = Path().apply {
            outline.forEachIndexed { index, (x, y) ->
                val p = point(x, y)
                if (index == 0) moveTo(p.x, p.y) else lineTo(p.x, p.y)
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        drawLine(color, point(2f, 48f), point(94f, 48f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color, point(3f, 52f), point(93f, 52f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color, point(36f, 30f), point(42f, 27f), strokeWidth = stroke * 0.8f, cap = StrokeCap.Round)
        drawLine(color, point(40f, 33f), point(46f, 30f), strokeWidth = stroke * 0.8f, cap = StrokeCap.Round)
    }
}
