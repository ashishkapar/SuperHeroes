package com.example.superheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.superheroes.model.Hero
import com.example.superheroes.model.HeroesRepository.heroes
import com.example.superheroes.ui.theme.SuperheroesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperheroesTheme {
                SuperheroesUI()
            }
        }
    }
}

@Composable
fun SuperheroesUI(modifier:Modifier = Modifier){
    val superheroList = heroes

    Scaffold(
        topBar = {
            TopBar()
        }
    ) { innerPadding ->
        LazyColumn(modifier.padding(innerPadding)) {
            items(superheroList){ hero ->
                Hero(hero,modifier = modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp, top = 8.dp))
            }
        }
    }

}

@Composable
fun Hero(hero: Hero, modifier: Modifier = Modifier){

    Card(modifier.fillMaxWidth()) {
        Row (
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(72.dp),
            horizontalArrangement = Arrangement.SpaceBetween
            ){
            Column(modifier = Modifier.weight(1f)){
                Text(
                    text = stringResource(hero.nameRes),
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(hero.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge
                )

            }
            Spacer(modifier = Modifier.width(16.dp))
            HeroImageIcon(hero.imageRes,hero.nameRes)
        }
    }
}

@Composable
fun HeroImageIcon(
    @DrawableRes heroImageRes : Int,
    @StringRes heroDescription: Int,
    modifier: Modifier = Modifier
){
    Card(modifier.size(72.dp)) {
        Image(
            painter = painterResource(heroImageRes),
            contentDescription = stringResource(heroDescription),
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(72.dp,72.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(modifier: Modifier = Modifier){
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayLarge
            )
        }
    )
}



@Preview(showBackground = true)
@Composable
fun HeroPreview() {
    SuperheroesTheme {
        Hero(hero = heroes[3])
    }
}
