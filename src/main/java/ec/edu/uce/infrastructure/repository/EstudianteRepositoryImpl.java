package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
// Sirve para garantizar la integridad de la base de datos por ejemplo: guardar,
// eliminar y actualizar los datos
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    // la clase emtityManagerhace es el principal que gestiona e implementa ORM
    // gestionar todos los accesos de datos (CRUD)
    @Inject
    private EntityManager em;

    // persist es guardar en la base de datos,
    @Override
    public void crear(Estudiante estudiante) {

        this.em.persist(estudiante);

    }

    // para buscar usamos el metodo find para el objeto de la clase
    @Override
    public Estudiante seleccionar(Integer id) {

        return this.em.find(Estudiante.class, id);

    }

    // debe tener un dato primaria en la base de datos para el uso del merge
    @Override
    public void actualizar(Estudiante estudiante) {

        this.em.merge(estudiante);

    }

    // para el metodo eliminar usamos el metodo seleccionar por id
    @Override
    public void eliminar(Integer id) {

        this.em.remove(this.seleccionar(id));

    }

    // Query
    // 1.1 TypedQuery
    @Override
    public List<Estudiante> seleccionarEstudiantes() {

        TypedQuery<Estudiante> query = em.createQuery(
                "SELECT e FROM Estudiante e",
                Estudiante.class);

        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombre(String nombre) {

        // los dos puntos : nos ayudan lo que viene despues es el nombre de la variable
        TypedQuery<Estudiante> query = em.createQuery(
                "SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        query.setParameter("nombre1", nombre);
        return query.getResultList();

    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {

        TypedQuery<Estudiante> query = em.createQuery(
                "SELECT e FROM Estudiante e WHERE e.cedula = :cedula1 ",
                Estudiante.class);
        query.setParameter("cedula1", cedula);

        // solo va a retornar solo 1 registro y si hay 2 salta una excepcion
        // return query.getSingleResult();
        return query.getResultList().getFirst();
    }

    // 1.2 NAMEDQUERY
    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query query = (Query) this.em.createNamedQuery("Estudiante.buscarPorGenero");
        query.setParameter("genero", genero);
        return (List<Estudiante>) query.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {

        TypedQuery<Estudiante> query = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        query.setParameter("genero", genero);
        return query.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {

        TypedQuery<Estudiante> query = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        query.setParameter("inicio", fechaInicio);
        query.setParameter("fin", fechaFin);
        return query.getResultList();

    }

    @Override
    public Long seleccionarContar() {

        TypedQuery<Long> query = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return query.getSingleResult();

    }

    // NativeQuery
    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {

        Query query = this.em.createNativeQuery("SELECT * FROM estudiante",
                Estudiante.class);
        return query.getResultList();

    }

    // CriteryApIQuery
    // Metodo Select
    @Override
    public List<Estudiante> seleccionarEstudiantesCriteria() {

        // crear una instancia de la clase que va a ser la encargada de esta
        // construccion
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        // Definir el tipo de objeto que va retonrnar mi consulta
        CriteriaQuery<Estudiante> query = cb.createQuery(Estudiante.class);
        // Se define las entidades del FROM
        Root<Estudiante> root = query.from(Estudiante.class);
        // Defino con que tipo de sql voy a trabajar: SELECT
        query.select(root);

        // hasta aqui terminamos de contruir el query

        // Vamos a Transformar al query a un query ejecutable
        TypedQuery<Estudiante> query1 = this.em.createQuery(query);

        return query1.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> query = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = query.from(Estudiante.class);
        //Los predicados se contruyen a partir de CriteriaBuilder
        //En el primero equals que voy a comparar y 
        //El segundo equals contra que voy a comparar
        
        Predicate p1 = cb.equal(root.get("nombre"), nombre);
        query.select(root).where(p1);

        TypedQuery<Estudiante> query1 = this.em.createQuery(query);

        return query1.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> query = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = query.from(Estudiante.class);
        //Los predicados se contruyen a partir de CriteriaBuilder
        //En el primero equals que voy a comparar y 
        //El segundo equals contra que voy a comparar

        List<Predicate> condiciones = new ArrayList<>();

        if (nombre!= null) {
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
        }
        if (apellido!= null) {
            Predicate p2 = cb.equal(root.get("apellido"), apellido);
            condiciones.add(p2);
        }

        query.select(root).where(condiciones.toArray(new Predicate[0]));
        
        TypedQuery<Estudiante> query1 = this.em.createQuery(query);

        return query1.getResultList();
    }

}
