package control;

import modelo.Alumno;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AlumnoDAO {
    
    public void guardarAlumno(Alumno alumno) {
        Transaction transaction = null;
        // Abrimos una sesión usando nuestra utilidad
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Iniciamos la transacción
            transaction = session.beginTransaction();
            
            // Guardamos el objeto alumno
            session.save(alumno);
            
            // Confirmamos los cambios
            transaction.commit();
            System.out.println("¡Alumno guardado correctamente en la base de datos!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Si algo falla, deshacemos los cambios
            }
            e.printStackTrace();
        }
    }
}