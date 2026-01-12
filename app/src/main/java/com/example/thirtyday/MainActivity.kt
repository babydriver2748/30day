package com.example.thirtyday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thirtyday.data.AllTask
import com.example.thirtyday.model.Task
import com.example.thirtyday.ui.theme.ThirtyDayTheme
import kotlin.math.exp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThirtyDayTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskApp(
                        alltask = AllTask.allTask,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun TaskApp(alltask: List<Task>, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            Card(
                modifier = modifier
                    .padding(start = 8.dp, top = 16.dp, end = 8.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "30 Days of Wellness",
                    modifier = modifier
                        .padding(5.dp),
                    style = MaterialTheme.typography.displaySmall
                )
            }
        }
    ) { it ->
        LazyColumn(contentPadding = it) {
            items(items = alltask) { task ->
                TaskItem(
                    task.day, task.title, task.description, task.image,
                    modifier = modifier
                        .clip(MaterialTheme.shapes.medium)
                )
            }
        }
    }

}

@Composable
fun TaskItem(
    @StringRes day: Int,
    @StringRes title: Int,
    @StringRes description: Int,
    @DrawableRes image: Int,
    modifier: Modifier = Modifier
) {
    var expended by remember { mutableStateOf(false) }

    Card(modifier = modifier.padding(8.dp)) {
        Column(
            modifier = modifier
                .padding(8.dp)
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
        ) {
            Text(
                text = stringResource(day), style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(title), style = MaterialTheme.typography.headlineSmall
            )
            Card(
                shape = RoundedCornerShape(
                    topEnd = 20.dp,
                    bottomEnd = 20.dp,
                    topStart = 0.dp,
                    bottomStart = 0.dp
                ),
                modifier = modifier
                    .padding(top = 5.dp, bottom = 5.dp)
                    .size(width = 400.dp, height = 200.dp)
            ) {
                Image(
                    painter = painterResource(image),
                    contentDescription = null,
                    modifier = modifier
                        .fillMaxSize()
                        .clickable { expended = !expended },
                    contentScale = ContentScale.Crop

                )
            }
            if(expended){
                Text(
                    text = stringResource(description), style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ThirtyDayTheme {
        TaskApp(alltask = AllTask.allTask, modifier = Modifier)
    }
}