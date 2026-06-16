package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
public class Empleado {

    @Id
    @SequenceGenerator(name = "seq_empleado_generador", sequenceName = "seq_empleado", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_empleado_generador")
    @Column(name = "empl_id")
    private Integer id;
    @Column(name = "empl_salario")
    private Double salario;
    @Column(name = "empl_fecha_Ingreso")
    private LocalDate fechaIngreso;

    //declaro una entidad principal en la entidad secundaria
    //Damos la entidad 1 a 1
    //Join 
    //Crear un metodo en el seervice para crear un ciudadano 
    //cuando voy yo a persistir el atributo para el CRUD
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "empl_ciudadano")
    private Ciudadano ciudadano;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public Ciudadano getCiudadano() {
        return ciudadano;
    }
    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }
    @Override
    public String toString() {
        return "Empleado [id=" + id + ", salario=" + salario + ", fechaIngreso=" + fechaIngreso + ", ciudadano="
                + ciudadano + "]";
    }

    


    
}
