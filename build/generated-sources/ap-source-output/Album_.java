import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Album.class)
public abstract class Album_ {

	public static volatile SingularAttribute<Album, String> artista;
	public static volatile SingularAttribute<Album, Integer> anoLancamento;
	public static volatile SingularAttribute<Album, String> nomeAlbum;
	public static volatile SingularAttribute<Album, String> gravadora;
	public static volatile SingularAttribute<Album, String> generoMusical;
	public static volatile SingularAttribute<Album, Long> id;
	public static volatile SingularAttribute<Album, String> banda;

	public static final String ARTISTA = "artista";
	public static final String ANO_LANCAMENTO = "anoLancamento";
	public static final String NOME_ALBUM = "nomeAlbum";
	public static final String GRAVADORA = "gravadora";
	public static final String GENERO_MUSICAL = "generoMusical";
	public static final String ID = "id";
	public static final String BANDA = "banda";

}

