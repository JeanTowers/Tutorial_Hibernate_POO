
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Jean Torres
 */
public class Inserir {

    public static void main(String[] args) {

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("Album");

        EntityManager em = factory.createEntityManager();

        Album album = new Album();
        album.setNomeAlbum("Thriller");
        album.setArtista("Michael Jackson");
        album.setBanda("N/A");
        album.setGeneroMusical("Pop, Rock, R&B");
        album.setGravadora("Epic Records");
        album.setAnoLancamento(1982);

        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(album);
        tx.commit();

        em.close();
        factory.close();
    }

}
