package padilla.kevin.examen.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import padilla.kevin.examen.R


@Preview
@Composable
fun PantallaUno() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF),
                        Color(0xFFB3E5FC)
                    )
                )
            )
            .padding(16.dp)
    ) {

        Text(
            text = "Examen 1",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Inicio",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(8.dp))


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFB4E84D))
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Text(
                    text = "Informacion",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "¡Hola Kevin Guillermo!",
                    color = Color.White
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text("Inicio", color = Color(0xFFB4E84D))
                }
            }
            Image(
                painter = painterResource(id = R.drawable.info),
                contentDescription = "Imagen Info",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(100.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        
        Text(
            text = "Opciones",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(12.dp))

        CursoItem("Principiante", "Introduccion a Kotling", "$129", R.drawable.princi)
        Spacer(Modifier.height(12.dp))
        CursoItem("Intermedio", "Curso de Programacion Avanzado", "$399", R.drawable.inter)
    }
}

@Preview
@Composable
fun PantallaDos() {
    Column(
        modifier = Modifier
            .fillMaxSize()

            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF), // blanco
                        Color(0xFFB3E5FC)  // azul cielo claro
                    )
                )
            )
            .padding(16.dp)
    ) {
        Text(
            text = "Perfil",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(12.dp))


        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.usuario),
                contentDescription = "Usuario",
                modifier = Modifier.size(60.dp)
            )
            Spacer(Modifier.width(8.dp))
            Column {
                Text("Kevin Guillermo", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text("Principiante", color = Color.Gray)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Introduccion", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))

        CursoItem("Semana 1", "Conceptos Basicos", "100%", R.drawable.imagen)
        Spacer(Modifier.height(12.dp))
        CursoItem("Semana 2", "Teoria", "Iniciar", R.drawable.imagen2)
    }
}


@Composable
fun CursoItem(titulo: String, subtitulo: String, precio: String, imagen: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFEFF6FF))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = titulo,
            modifier = Modifier.size(60.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(subtitulo, color = Color.Gray, fontSize = 13.sp)
        }
        Text(precio, color = Color(0xFFFF6B6B), fontWeight = FontWeight.Bold)
    }
}
