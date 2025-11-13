package com.example.milsaboresmovil.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.milsaboresmovil.model.Usuario
import com.example.milsaboresmovil.model.Categoria
import com.example.milsaboresmovil.model.Producto
import com.example.milsaboresmovil.model.Resena
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        Usuario::class,
        Categoria::class,
        Producto::class,
        Resena::class
    ],
    version = 1
)
abstract class MilSaboresDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun categoriaDao(): CategoriaDao
    abstract fun productoDao(): ProductoDao
    abstract fun resenaDao(): ResenaDao

    companion object {
        private var database: MilSaboresDatabase? = null

        fun getDatabase(context: Context): MilSaboresDatabase {
            if (database == null) {
                database = Room.databaseBuilder(
                    context,
                    MilSaboresDatabase::class.java,
                    "milsabores.db"
                ).addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        database?.let { milSaboresDb ->
                            CoroutineScope(Dispatchers.IO).launch {
                                insertarDatosPorDefecto(milSaboresDb)
                            }
                        }
                    }
                })
                    .setJournalMode(JournalMode.TRUNCATE)
                    .build()
            }
            return database!!
        }

        private suspend fun insertarDatosPorDefecto(db: MilSaboresDatabase) {
            val usuarioDao = db.usuarioDao()
            val categoriaDao = db.categoriaDao()
            val productoDao = db.productoDao()
            val resenaDao = db.resenaDao()

            // Usuarios de prueba
            val usuarios = listOf(
                Usuario(id = 1, nombre = "Admin", correo = "admin@milsabores.cl", contrasena = "1234"),
                Usuario(id = 2, nombre = "Cliente Test", correo = "cliente@milsabores.cl", contrasena = "1234"),
                Usuario(id = 3, nombre = "Usuario Demo", correo = "demo@milsabores.cl", contrasena = "1234")
            )

            // Categorías
            val categorias = listOf(
                Categoria(id = "tortas-cuadradas", nombre = "Tortas Cuadradas", icono = "fas fa-square"),
                Categoria(id = "tortas-circulares", nombre = "Tortas Circulares", icono = "fas fa-circle"),
                Categoria(id = "postres-individuales", nombre = "Postres Individuales", icono = "fas fa-cookie-bite"),
                Categoria(id = "productos-sin-azucar", nombre = "Productos Sin Azúcar", icono = "fas fa-heart"),
                Categoria(id = "pasteleria-tradicional", nombre = "Pastelería Tradicional", icono = "fas fa-home"),
                Categoria(id = "productos-sin-gluten", nombre = "Productos Sin Gluten", icono = "fas fa-leaf"),
                Categoria(id = "productos-veganos", nombre = "Productos Veganos", icono = "fas fa-seedling"),
                Categoria(id = "tortas-especiales", nombre = "Tortas Especiales", icono = "fas fa-star")
            )

            // Productos de ejemplo (algunos de cada categoría)
            val productos = listOf(
                Producto(
                    id = "TC001",
                    nombre = "Torta Cuadrada de Chocolate",
                    precio = 45990,
                    imagen = "https://delicakesysnacks.com/wp-content/uploads/2025/01/vitxekmdoeio3sgmh5dr-1.webp",
                    descripcion = "Deliciosa torta de chocolate con relleno de crema.",
                    descripcionDetallada = "Exquisita torta de chocolate premium elaborada con los mejores ingredientes.",
                    rating = 4.8,
                    reviews = 24,
                    porciones = "10-15 personas",
                    calorias = "350 cal/porción",
                    ingredientes = "Chocolate premium, harina, huevos, azúcar, mantequilla, crema de leche, cacao en polvo",
                    categoriaId = "tortas-cuadradas"
                ),
                Producto(
                    id = "TC002",
                    nombre = "Torta Cuadrada de Frutas",
                    precio = 22990,
                    imagen = "https://thumbs.dreamstime.com/b/este-delicioso-pastel-de-fruta-cuadrada-con-capas-esponja-ligera-y-crema-delicada-adornado-generosidad-est%C3%A1-decorado-una-gran-398214730.jpg",
                    descripcion = "Torta fresca con frutas de temporada y crema chantilly.",
                    descripcionDetallada = "Hermosa torta cuadrada decorada con una selección de frutas frescas de temporada.",
                    rating = 4.7,
                    reviews = 19,
                    porciones = "10-15 personas",
                    calorias = "320 cal/porción",
                    ingredientes = "Frutas frescas de temporada, crema chantilly, harina, huevos, azúcar, vainilla, gelatina",
                    categoriaId = "tortas-cuadradas"
                ),
                Producto(
                    id = "TT001",
                    nombre = "Torta Circular de Vainilla",
                    precio = 18990,
                    imagen = "https://wiltonenespanol.com/wp-content/uploads/2017/02/pastel-de-vainilla.jpg",
                    descripcion = "Torta tradicional de vainilla con buttercream y frutas frescas.",
                    descripcionDetallada = "Clásica torta circular de vainilla, elaborada con extracto de vainilla natural.",
                    rating = 4.6,
                    reviews = 18,
                    porciones = "8-10 personas",
                    calorias = "320 cal/porción",
                    ingredientes = "Vainilla natural, harina, huevos, azúcar, mantequilla, frutas frescas",
                    categoriaId = "tortas-circulares"
                ),
                Producto(
                    id = "TT002",
                    nombre = "Torta Circular de Manjar",
                    precio = 15990,
                    imagen = "https://www.elingenio.cl/productos/bizcocho-manjar-lucuma.jpg",
                    descripcion = "Torta circular con manjar casero y decoración elegante.",
                    descripcionDetallada = "Exquisita torta circular de manjar casero, elaborada con la receta tradicional chilena.",
                    rating = 4.9,
                    reviews = 31,
                    porciones = "8-10 personas",
                    calorias = "380 cal/porción",
                    ingredientes = "Manjar casero, harina, huevos, azúcar, mantequilla, nueces, almendras",
                    categoriaId = "tortas-circulares"
                ),
                Producto(
                    id = "PI001",
                    nombre = "Mousse de Chocolate",
                    precio = 5990,
                    imagen = "https://images.aws.nestle.recipes/original/2024_10_18T11_53_16_badun_images.badun.es_4ed41e942636_mousse_de_chocolate_intenso.jpg",
                    descripcion = "Delicioso mousse de chocolate con decoración de frutas.",
                    descripcionDetallada = "Exquisito mousse de chocolate intenso, elaborado con chocolate premium y crema fresca.",
                    rating = 4.5,
                    reviews = 12,
                    porciones = "1 persona",
                    calorias = "280 cal/porción",
                    ingredientes = "Chocolate premium, crema de leche, huevos, azúcar, frutas frescas",
                    categoriaId = "postres-individuales"
                ),
                Producto(
                    id = "TE001",
                    nombre = "Torta Especial de Cumpleaños",
                    precio = 29990,
                    imagen = "assets/images/torta-cumpleaños.webp",
                    descripcion = "Torta personalizada para cumpleaños con decoración especial.",
                    descripcionDetallada = "Torta especial de cumpleaños personalizada según tus gustos y preferencias.",
                    rating = 4.9,
                    reviews = 35,
                    porciones = "12-15 personas",
                    calorias = "400 cal/porción",
                    ingredientes = "Harina premium, huevos frescos, azúcar, mantequilla, crema chantilly, frutas frescas, chocolates, decoración personalizada",
                    categoriaId = "tortas-especiales"
                )
            )

            // Reseñas de ejemplo
            val resenas = listOf(
                Resena(productoId = "TC001", autor = "María González", fecha = "2024-01-15", rating = 5, comentario = "¡Increíble! La mejor torta de chocolate que he probado."),
                Resena(productoId = "TC001", autor = "Carlos López", fecha = "2024-01-10", rating = 4, comentario = "Muy buena calidad, la recomiendo."),
                Resena(productoId = "TC002", autor = "Laura Sánchez", fecha = "2024-01-12", rating = 5, comentario = "Muy fresca y deliciosa."),
                Resena(productoId = "TT001", autor = "Pedro Rodríguez", fecha = "2024-01-09", rating = 5, comentario = "Excelente sabor y presentación.")
            )

            usuarios.forEach { usuarioDao.insertar(it) }
            categorias.forEach { categoriaDao.insertar(it) }
            productos.forEach { productoDao.insertar(it) }
            resenas.forEach { resenaDao.insertar(it) }
        }
    }
}

