
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table (name="Album")
public class Album implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nomeAlbum;
    private String artista;
    private String banda;
    private String generoMusical;
    private String gravadora;
    private int anoLancamento;

    // Construtor para inicializar a obra
    public Album() {
    }

    // Getters (Para ler os dados)
    public Long getId() {
        return id;
    }
    
    public String getNomeAlbum() {
        return nomeAlbum;
    }

    public String getArtista() {
        return artista;
    }

    public String getBanda() {
        return banda;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }
    public String getGravadora() {
        return gravadora;
    }
   
    public int getAnoLancamento() {
        return anoLancamento;
    }

    // Setters (Para alterar os dados)
    public void setNomeAlbum(String nomeAlbum) {
        this.nomeAlbum = nomeAlbum;
    }
    
    public void setArtista(String artista) {
        this.artista = artista;
    }


    public void setBanda(String banda) {
        this.banda = banda;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }
    
    public void setGravadora(String gravadora) {
        this.gravadora = gravadora;
    }
    
    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
}