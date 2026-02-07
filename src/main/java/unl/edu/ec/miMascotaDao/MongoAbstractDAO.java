package unl.edu.ec.miMascotaDao;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import org.bson.Document;
import unl.edu.ec.miMascotaConfig.MongoConfig;
import unl.edu.ec.miMascotaModel.BaseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO Abstracto para MongoDB con operaciones CRUD genéricas.
 *
 * Reemplaza a JsonAbstractDAO manteniendo la misma interfaz pública,
 * lo que permite migrar sin modificar la capa de servicios.
 *
 * Características:
 * - Soporte para Soft Delete (isDeleted flag)
 * - Serialización/Deserialización con Jackson
 * - Operaciones genéricas para cualquier entidad que extienda BaseEntity
 * - Thread-safe usando MongoDB nativo (sin bloqueos de archivos)
 *
 * @param <T> Tipo de entidad que extiende BaseEntity
 *
 * @author Tu Nombre
 * @version 1.0
 */
public abstract class MongoAbstractDAO<T extends BaseEntity> {

    // ========================================
    // CONFIGURACIÓN DE JACKSON
    // ========================================

    protected static final ObjectMapper mapper = new ObjectMapper();
    static {
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    // ========================================
    // ATRIBUTOS
    // ========================================

    private final Class<T> type;
    private final String collectionName;
    private final MongoCollection<Document> collection;

    /**
     * Constructor del DAO abstracto.
     *
     * @param type Clase del tipo de entidad (ej: Client.class)
     * @param collectionName Nombre de la colección en MongoDB (ej: "clients")
     */
    public MongoAbstractDAO(Class<T> type, String collectionName) {
        this.type = type;
        this.collectionName = collectionName;

        // Obtener base de datos y colección desde MongoConfig
        MongoDatabase database = MongoConfig.getDatabase();
        this.collection = database.getCollection(collectionName);

        System.out.println("📦 DAO inicializado para colección: " + collectionName);
    }

    // ========================================
    // OPERACIONES CRUD
    // ========================================

    /**
     * Obtiene TODOS los registros activos (no eliminados lógicamente).
     *
     * @return Lista de entidades activas
     */
    public List<T> findAll() {
        List<T> results = new ArrayList<>();

        try {
            // Filtramos solo los documentos NO eliminados
            // Si no existe el campo 'deleted', se considera como false (no eliminado)
            collection.find(Filters.ne("deleted", true))
                    .into(new ArrayList<>())
                    .forEach(doc -> {
                        try {
                            // Convertir Document de MongoDB a objeto Java usando Jackson
                            String json = doc.toJson();
                            T entity = mapper.readValue(json, type);
                            results.add(entity);
                        } catch (Exception e) {
                            System.err.println("Error deserializando documento: " + e.getMessage());
                            e.printStackTrace();
                        }
                    });

        } catch (Exception e) {
            System.err.println("Error en findAll() para " + collectionName + ": " + e.getMessage());
            e.printStackTrace();
        }

        return results;
    }

    /**
     * Busca una entidad por su ID.
     *
     * @param id Identificador único de la entidad
     * @return Optional con la entidad si existe y no está eliminada
     */
    public Optional<T> findById(String id) {
        if (id == null || id.isEmpty()) {
            return Optional.empty();
        }

        try {
            Document doc = collection.find(
                    Filters.and(
                            Filters.eq("id", id),
                            Filters.ne("deleted", true)
                    )
            ).first();

            if (doc != null) {
                String json = doc.toJson();
                T entity = mapper.readValue(json, type);
                return Optional.of(entity);
            }

        } catch (Exception e) {
            System.err.println("Error en findById(" + id + "): " + e.getMessage());
            e.printStackTrace();
        }

        return Optional.empty();
    }

    /**
     * Guarda o actualiza una entidad (Upsert).
     * Si la entidad ya existe (mismo ID), la reemplaza.
     * Si no existe, la inserta.
     *
     * @param entity Entidad a guardar
     */
    public void save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("No se puede guardar una entidad nula");
        }

        if (entity.getId() == null || entity.getId().isEmpty()) {
            throw new IllegalArgumentException("La entidad debe tener un ID antes de guardar");
        }

        try {
            // Convertir objeto Java a Document de MongoDB usando Jackson
            String json = mapper.writeValueAsString(entity);
            Document doc = Document.parse(json);

            // Upsert: actualiza si existe, inserta si no existe
            // Usamos _id como el campo id de nuestra entidad para aprovechar el índice
            collection.replaceOne(
                    Filters.eq("id", entity.getId()),
                    doc,
                    new ReplaceOptions().upsert(true)
            );

            System.out.println("✅ Guardado exitoso: " + collectionName + "/" + entity.getId());

        } catch (Exception e) {
            System.err.println("❌ Error guardando en " + collectionName + ": " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al guardar en MongoDB: " + collectionName, e);
        }
    }

    /**
     * Elimina lógicamente una entidad (Soft Delete).
     * No borra el documento, solo marca el campo 'deleted' como true.
     *
     * @param id ID de la entidad a eliminar
     */
    public void delete(String id) {
        if (id == null || id.isEmpty()) {
            System.err.println("⚠️  Intento de eliminar con ID nulo o vacío");
            return;
        }

        try {
            Optional<T> entityOpt = findById(id);

            if (entityOpt.isPresent()) {
                T entity = entityOpt.get();
                entity.setDeleted(true); // Marcamos como eliminado
                save(entity); // Guardamos el cambio

                System.out.println("🗑️  Eliminación lógica exitosa: " + collectionName + "/" + id);
            } else {
                System.out.println("⚠️  No se encontró la entidad para eliminar: " + id);
            }

        } catch (Exception e) {
            System.err.println("❌ Error en delete(" + id + "): " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Elimina FÍSICAMENTE una entidad (Hard Delete).
     * ⚠️  USAR CON PRECAUCIÓN - Esta operación es IRREVERSIBLE.
     *
     * @param id ID de la entidad a eliminar permanentemente
     */
    protected void hardDelete(String id) {
        if (id == null || id.isEmpty()) {
            System.err.println("⚠️  Intento de hard delete con ID nulo o vacío");
            return;
        }

        try {
            collection.deleteOne(Filters.eq("id", id));
            System.out.println("💀 Hard delete exitoso: " + collectionName + "/" + id);

        } catch (Exception e) {
            System.err.println("❌ Error en hardDelete(" + id + "): " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Cuenta el total de documentos activos (no eliminados) en la colección.
     *
     * @return Número de documentos activos
     */
    public long count() {
        return collection.countDocuments(Filters.ne("deleted", true));
    }

    /**
     * Elimina TODOS los documentos de la colección.
     * ⚠️  USAR SOLO EN DESARROLLO/TESTING
     */
    protected void deleteAll() {
        collection.deleteMany(new Document());
        System.out.println("🧹 Colección limpiada: " + collectionName);
    }

    // ========================================
    // GETTERS
    // ========================================

    /**
     * Obtiene la colección de MongoDB directamente.
     * Útil para consultas personalizadas en DAOs específicos.
     *
     * @return MongoCollection de la entidad
     */
    protected MongoCollection<Document> getCollection() {
        return collection;
    }

    /**
     * Obtiene el nombre de la colección.
     *
     * @return Nombre de la colección en MongoDB
     */
    protected String getCollectionName() {
        return collectionName;
    }

    /**
     * Obtiene el tipo de clase de la entidad.
     *
     * @return Clase del tipo de entidad
     */
    protected Class<T> getType() {
        return type;
    }
}