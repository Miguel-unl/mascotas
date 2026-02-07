package unl.edu.ec.miMascotaConfig;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

/**
 * Configuración Singleton para la conexión a MongoDB.
 *
 * Esta clase gestiona la conexión a MongoDB de forma centralizada,
 * asegurando que solo exista una instancia de MongoClient en toda la aplicación.
 *
 * Uso:
 * <pre>
 *     MongoDatabase db = MongoConfig.getDatabase();
 *     MongoCollection<Document> collection = db.getCollection("clients");
 * </pre>
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class MongoConfig {

    // ========================================
    // CONFIGURACIÓN
    // ========================================

    // URI con autenticación para conectarse desde tu PC al MongoDB en Docker (puerto 27018)
    private static final String DEFAULT_MONGO_URI = "mongodb://localhost:27018/mascotaa";
    private static final String DATABASE_NAME = "mascotaa";

    // ========================================
    // SINGLETON PATTERN
    // ========================================

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // Constructor privado para evitar instanciación externa
    private MongoConfig() {}

    /**
     * Obtiene la instancia del cliente MongoDB (Singleton).
     * Si no existe, la crea automáticamente.
     *
     * @return MongoClient configurado
     */
    public static synchronized MongoClient getClient() {
        if (mongoClient == null) {
            initializeClient();
        }
        return mongoClient;
    }

    /**
     * Obtiene la base de datos MongoDB configurada.
     * Esta es la forma recomendada de acceder a las colecciones.
     *
     * @return MongoDatabase lista para usar
     */
    public static synchronized MongoDatabase getDatabase() {
        if (database == null) {
            initializeClient();
        }
        return database;
    }

    /**
     * Inicializa el cliente y la base de datos MongoDB.
     * Lee la URI de conexión de la variable de entorno MONGO_URI,
     * o usa una URI por defecto si no está configurada.
     */
    private static void initializeClient() {
        try {
            // 1. Leer URI de conexión (desde Docker o local)
            String mongoUri = System.getenv("MONGO_URI");
            if (mongoUri == null || mongoUri.isEmpty()) {
                System.out.println("⚠️  MONGO_URI no configurada, usando URI por defecto");
                mongoUri = DEFAULT_MONGO_URI;
            }

            // 2. Configurar codec para POJOs (Plain Old Java Objects)
            // Esto permite que MongoDB serialice/deserialice objetos Java automáticamente
            CodecRegistry pojoCodecRegistry = fromProviders(
                    PojoCodecProvider.builder().automatic(true).build()
            );

            CodecRegistry codecRegistry = fromRegistries(
                    MongoClientSettings.getDefaultCodecRegistry(),
                    pojoCodecRegistry
            );

            // 3. Configurar cliente MongoDB
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(mongoUri))
                    .codecRegistry(codecRegistry)
                    .build();

            // 4. Crear cliente
            mongoClient = MongoClients.create(settings);

            // 5. Obtener base de datos
            database = mongoClient.getDatabase(DATABASE_NAME);

            System.out.println("✅ Conexión exitosa a MongoDB: " + DATABASE_NAME);

        } catch (Exception e) {
            System.err.println("❌ Error conectando a MongoDB: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("No se pudo conectar a MongoDB", e);
        }
    }

    /**
     * Cierra la conexión a MongoDB.
     * Debería ser llamado al cerrar la aplicación.
     * En un servidor Jakarta EE, esto podría ir en un @PreDestroy.
     */
    public static synchronized void close() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            database = null;
            System.out.println("🔌 Conexión a MongoDB cerrada");
        }
    }

    /**
     * Verifica si la conexión está activa.
     * Útil para health checks.
     *
     * @return true si la conexión está activa, false en caso contrario
     */
    public static boolean isConnected() {
        try {
            if (mongoClient == null) {
                return false;
            }
            // Intentar un ping a la base de datos
            getDatabase().runCommand(new org.bson.Document("ping", 1));
            return true;
        } catch (Exception e) {
            System.err.println("⚠️  Error verificando conexión: " + e.getMessage());
            return false;
        }
    }
}