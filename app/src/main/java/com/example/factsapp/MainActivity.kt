package com.example.factsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Модель данных
data class FactItem(
    val title: String,
    val imageRes: Int,
    val description: String,
    val date: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FactsList(getFacts())
                }
            }
        }
    }
}

@Composable
fun FactsList(facts: List<FactItem>) {
    LazyColumn(
        modifier = Modifier.padding(8.dp)
    ) {
        items(facts) { fact ->
            FactCard(fact)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun FactCard(fact: FactItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(fact.date, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(fact.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = painterResource(id = fact.imageRes),
                contentDescription = fact.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(fact.description, fontSize = 14.sp)
        }
    }
}

// Данные (30 фильмов)
fun getFacts(): List<FactItem> {
    return listOf(
        FactItem("Inception", R.drawable.inception, "A mind-bending thriller about shared dreams.", "2010-07-16"),
        FactItem("Interstellar", R.drawable.interstellar, "Exploring space and time paradoxes.", "2014-11-07"),
        FactItem("The Matrix", R.drawable.matrix, "A hacker discovers the truth about reality.", "1999-03-31"),
        FactItem("The Dark Knight", R.drawable.dark_knight, "Batman faces the Joker in Gotham City.", "2008-07-18"),
        FactItem("Fight Club", R.drawable.fight_club, "An underground club with shocking secrets.", "1999-10-15"),
        FactItem("Forrest Gump", R.drawable.forrest_gump, "Life journey of an extraordinary ordinary man.", "1994-07-06"),
        FactItem("The Godfather", R.drawable.godfather, "The saga of the Corleone crime family.", "1972-03-24"),
        FactItem("Pulp Fiction", R.drawable.pulp_fiction, "Interwoven crime stories in Los Angeles.", "1994-10-14"),
        FactItem("The Fellowship of the Ring", R.drawable.lotr, "The journey to destroy the One Ring begins.", "2001-12-19"),
        FactItem("The Shawshank Redemption", R.drawable.shawshank, "Hope and friendship in prison.", "1994-09-22"),
        FactItem("Gladiator", R.drawable.gladiator, "A betrayed general seeks revenge in Rome.", "2000-05-05"),
        FactItem("Titanic", R.drawable.titanic, "A love story aboard the doomed ship.", "1997-12-19"),
        FactItem("Avatar", R.drawable.avatar, "A marine on Pandora joins the Na’vi.", "2009-12-18"),
        FactItem("The Avengers", R.drawable.avengers, "Earth's mightiest heroes unite.", "2012-05-04"),
        FactItem("Black Panther", R.drawable.black_panther, "The king of Wakanda defends his nation.", "2018-02-16"),
        FactItem("Spider-Man: No Way Home", R.drawable.spiderman_no_way_home, "Spider-Man faces villains from the multiverse.", "2021-12-17"),
        FactItem("Doctor Strange", R.drawable.doctor_strange, "A surgeon learns the mystic arts.", "2016-11-04"),
        FactItem("Iron Man", R.drawable.iron_man, "The birth of the armored Avenger.", "2008-05-02"),
        FactItem("Thor: Ragnarok", R.drawable.thor_ragnarok, "Thor fights to save Asgard from destruction.", "2017-11-03"),
        FactItem("Captain America: Civil War", R.drawable.civil_war, "Heroes divided by politics and friendship.", "2016-05-06"),
        FactItem("Guardians of the Galaxy", R.drawable.guardians, "A ragtag team saves the galaxy.", "2014-08-01"),
        FactItem("Joker", R.drawable.joker, "The origin story of Gotham’s clown prince.", "2019-10-04"),
        FactItem("Dune", R.drawable.dune, "A young man leads a desert revolution.", "2021-10-22"),
        FactItem("The Lion King", R.drawable.lion_king, "A lion prince reclaims his kingdom.", "1994-06-24"),
        FactItem("Shrek", R.drawable.shrek, "An ogre’s journey with unexpected friends.", "2001-05-18"),
        FactItem("Frozen", R.drawable.frozen, "A princess with icy powers learns love.", "2013-11-27"),
        FactItem("Coco", R.drawable.coco, "A boy journeys to the Land of the Dead.", "2017-11-22"),
        FactItem("Zootopia", R.drawable.zootopia, "A rabbit cop solves a citywide conspiracy.", "2016-03-04"),
        FactItem("Inside Out", R.drawable.inside_out, "The emotions of a girl come alive.", "2015-06-19"),
        FactItem("Toy Story", R.drawable.toy_story, "Toys secretly come to life when kids aren’t around.", "1995-11-22")
    )
}
