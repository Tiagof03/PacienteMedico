import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jpa.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistenceUnit");
        EntityManager em = emf.createEntityManager();

        Medicamento m1 = Medicamento.builder()
                .nombre("Paracetamol")
                .droga("Acetaminofeno")
                .pesoEnGramos(500)
                .build();

        Medicamento m2 = Medicamento.builder()
                .nombre("Ibuprofeno")
                .droga("Ácido 2-(4-isobutilfenil) propanoico")
                .pesoEnGramos(600)
                .build();

        Medicamento m3 = Medicamento.builder()
                .nombre("Aspirina")
                .droga("Ácido acetilsalicílico")
                .pesoEnGramos(100)
                .build();

        Medicamento m4 = Medicamento.builder()
                .nombre("Amoxicilina")
                .droga("Amoxicilina trihidrato")
                .pesoEnGramos(50)
                .build();

        em.getTransaction().begin();
        em.persist(m1);
        em.persist(m2);
        em.persist(m3);
        em.persist(m4);

        Consulta c1 = Consulta.builder()
                .fecha(LocalDate.of(2025, 1, 10))
                .diagnostico("Cefalea tensional. Se recomienda Paracetamol.")
                .build();

        Consulta c2 = Consulta.builder()
                .fecha(LocalDate.of(2025, 1, 15))
                .diagnostico("Control anual. Se ajusta medicación de asma.")
                .build();

        Consulta c3 = Consulta.builder()
                .fecha(LocalDate.of(2025, 1, 20))
                .diagnostico("Síndrome gripal leve.")
                .build();

        Consulta c4 = Consulta.builder()
                .fecha(LocalDate.of(2025, 1, 25))
                .diagnostico("Dolor abdominal. Sospecha de gastroenteritis.")
                .build();

        em.persist(c1);
        em.persist(c2);
        em.persist(c3);
        em.persist(c4);

        Paciente p1 = Paciente.builder()
                .nombre("Juan")
                .apellido("Rodríguez")
                .edad(45) // > 30 años
                .DNI("20123456")
                .obraSocial("OSDE") // Obra social específica
                .fechaNacimiento(LocalDate.of(1980, 5, 10))
                .sexo('M')
                .consultas(new ArrayList<>())
                .medicamentos(new ArrayList<>(Arrays.asList(m1, m2)))
                .build();

        Paciente p2 = Paciente.builder()
                .nombre("María")
                .apellido("Giménez")
                .edad(25) // < 30 años
                .DNI("35987654")
                .obraSocial("PAMI") // Otra obra social
                .fechaNacimiento(LocalDate.of(2000, 2, 20))
                .sexo('F')
                .consultas(new ArrayList<>())
                .medicamentos(new ArrayList<>(Arrays.asList(m4)))
                .build();

        Paciente p3 = Paciente.builder()
                .nombre("Pedro")
                .apellido("Acosta")
                .edad(32) // > 30 años
                .DNI("28555999")
                .obraSocial("OSDE") // Mismo OS que Juan
                .fechaNacimiento(LocalDate.of(1993, 11, 5))
                .sexo('M')
                .consultas(new ArrayList<>())
                .medicamentos(new ArrayList<>(Arrays.asList(m3)))
                .build();

        p1.getConsultas().addAll(Arrays.asList(c1, c4));
        p2.getConsultas().add(c2);
        p3.getConsultas().add(c3);
        
        em.persist(p1);
        em.persist(p2);
        em.persist(p3);
        
        HistoriaClinica hc1 = HistoriaClinica.builder()
                .descripcion("Historial inicial. Sin antecedentes crónicos, alergia a la penicilina.")
                .paciente(p1)
                .build();

        HistoriaClinica hc2 = HistoriaClinica.builder()
                .descripcion("Historial de control. Asma leve, requiere inhalador preventivo.")
                .paciente(p2)
                .build();

        HistoriaClinica hc3 = HistoriaClinica.builder()
                .descripcion("Historial creado en el primer control. Sin alergias, antecedentes de fractura de clavícula a los 10 años.")
                .paciente(p3)
                .build();

        em.persist(hc1);
        em.persist(hc2);
        em.persist(hc3);

        Medico med1 = Medico.builder()
                .nombre("Juan")
                .apellido("Gómez")
                .edad(55)
                .especialidad("Cardiología")
                .matricula("MG5543")
                .consultas(new ArrayList<>())
                .build();

        Medico med2 = Medico.builder()
                .nombre("Ana")
                .apellido("Pérez")
                .edad(38)
                .especialidad("Pediatría")
                .matricula("AP3811")
                .consultas(new ArrayList<>())
                .build();

        med1.getConsultas().addAll(Arrays.asList(c1, c3));
        med2.getConsultas().addAll(Arrays.asList(c2, c4));

        em.persist(med1);
        em.persist(med2);
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
