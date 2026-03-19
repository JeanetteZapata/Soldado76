package com.example.soldado76_ex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                CharacterCard(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
fun CharacterCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // FONDO
        Image(
            painter = painterResource(id = R.drawable.fondo_1),
            contentDescription = "Fondo",
            modifier = Modifier
                .fillMaxSize()
                .blur(20.dp), //ESTO HACE QUE MI FONDO SE VEA BORROSO
            contentScale = ContentScale.Crop
        )

        //TODA LA INFORMACION
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // CAJA DE IMAGEN DE SOLDADO
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
            ) { //IMAGEN DE SOLDADO
                Image(
                    painter = painterResource(id = R.drawable.soldado2),
                    contentDescription = "Imagen del personaje",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Fit
                )

                // LOGO DE OVER SOBREPUESTO EN LA IMAGEN DE SOLDADO
                Image(
                    painter = painterResource(id = R.drawable.logo1), // tu logo en drawable
                    contentDescription = "Logotipo",
                    modifier = Modifier
                        .align(Alignment.TopEnd) // posición: esquina superior derecha
                        .size(80.dp) // tamaño del logo
                )
            }

            Spacer(modifier = Modifier.height(15.dp))
            val anton = FontFamily(Font(R.font.anton_regular))

            // NOMBRE DE PERSONAJE
            Text(
                text = "Soldado 76",
                style = TextStyle(
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = anton,
                    color = Color.White,
                    shadow = Shadow( // SOMBRA
                        color = Color.Black,        // COLOR DE LA SOMBRA
                        offset = Offset(4f, 4f),    // DEZPLAZAMIENTO DE SOMBRA EN X Y Y
                        blurRadius = 6f             // QUE TAN DIFUSA SE VE LA SOMBRA
                    )
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1f))

            // TARJETA DE TEXTO
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xAA2E2E2E))
            ) {
                Text(
                    text = "Soldado 76 es un personaje del videojuego Overwatch, un vigilante enmascarado que lucha por la justicia con tácticas militares y armamento avanzado. Es conocido por su estilo directo y accesible, ideal para jugadores principiantes, ya que combina velocidad, potencia de fuego y habilidades de sanación personal.",
                    style = TextStyle(
                        fontSize = 16.sp,
                        color = Color.White
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            val OrangeOverwatch = Color(0xFFFF9C00) //Se puede decir que guardamos un color para despues solo mandarlo a llamar por el nombre y no por numeros

            // Botón al final
            Button(
                onClick = { /* acción */ }, //Esto despues nos servira si le queremos poner una accion al boton, por le momento no tiene
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = OrangeOverwatch //Aqui usamos el color que anteriormente habiamos guardado
                )
            ) {
                Text(
                    text = "Siguiente",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CharacterCardPreview() {
    CharacterCard()
}
