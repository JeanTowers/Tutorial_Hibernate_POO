# Tutorial_Hibernate_POO
Projeto Feito na Materia Persistência Orientada a Objetos no Curso de Sistemas para Internet - IFMT

-----

# Configuração de Projeto de Discografia Java Web com Hibernate e MySQL

**Instituição:** IFMT — Instituto Federal de Mato Grosso  
**Curso:** Tecnologia em Sistemas para Internet

-----

## 📝 Resumo

Este tutorial apresenta os passos necessários para criar um sistema de **Discografia** utilizando **Java**, **Hibernate** e **MySQL** no **NetBeans**. O guia abrange desde a configuração do ambiente até a persistência de álbuns musicais no banco de dados.

-----

## 1\. Introdução

Este documento detalha o procedimento para configurar um ambiente de desenvolvimento focado em persistência de dados. O objetivo é permitir o cadastro de álbuns (nome, artista, banda, gênero, etc.) de forma automatizada via Hibernate, facilitando o gerenciamento de uma discografia digital.

-----

## 2\. Downloads e Configurações Iniciais

Certifique-se de ter as seguintes ferramentas instaladas:

### 2.1. Hibernate

Utilizaremos a versão **5.4.33** (ou superior compatível com JPA 2.1).

  * [Hibernate ORM Releases](https://hibernate.org/orm/releases/5.4/)

### 2.2. Java (JDK 17)

  * [Adoptium Temurin 17](https://adoptium.net/pt-BR/temurin/releases?version=17)

### 2.3. MySQL e Connector/J

  * **MySQL Community Server:** [suspicious link removed]
  * **MySQL Connector/J:** [Download](https://dev.mysql.com/downloads/connector/j/)

### 2.4. IDE NetBeans

  * [Apache NetBeans](https://netbeans.apache.org/front/main/index.html)

-----

## 3\. Criação do Projeto no NetBeans

### 3.1. Criando o Projeto Web

1.  Acesse **File** → **New Project**.
2.  Selecione **Java with Ant** → **Java Web** → **Web Application**. Clique em **Next**.
3.  Nomeie o projeto (ex: `ProjetoDiscografia`) e clique em **Next**.
4.  Em **Server**, selecione **GlassFish Server**.
5.  Finalize a criação clicando em **Finish**.

### 3.2. Configurando o JDK 17

1.  Clique com o botão direito no projeto → **Properties**.
2.  Em **Libraries**, verifique se a **Java Platform** está apontando para o JDK 17. Caso não esteja, adicione-o em *Manage Platforms*.

-----

## 4\. Configuração do Hibernate

### 4.1. Adicionando Bibliotecas

1.  No projeto, vá em **Properties** → **Libraries**.
2.  Clique em **Add JAR/Folder** e adicione:
      - Todos os arquivos `.jar` da pasta `lib/required` do Hibernate.
      - O arquivo do driver **mysql-connector-j**.
3.  Clique em **OK**.

### 4.2. Configurando o persistence.xml

1.  Em **Web Pages**, clique com o botão direito na pasta **META-INF** (crie-a se não existir).
2.  Selecione **New** → **Persistence Unit...**.
3.  Nomeie a unidade como **`Album`** (conforme definido no seu código Java).
4.  Utilize o código abaixo para configurar a conexão:

<!-- end list -->

```xml
<?xml version="1.0" encoding="UTF-8"?>
<persistence version="2.1" xmlns="http://xmlns.jcp.org/xml/ns/persistence"
             xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
             xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/persistence http://xmlns.jcp.org/xml/ns/persistence/persistence_2_1.xsd">
    <persistence-unit name="Album">
        <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
        <exclude-unlisted-classes>false</exclude-unlisted-classes>
        <properties>
            <property name="javax.persistence.jdbc.driver" value="com.mysql.cj.jdbc.Driver"/>
            <property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/discografia?createDatabaseIfNotExist=true"/>
            <property name="javax.persistence.jdbc.user" value="root"/>
            <property name="javax.persistence.jdbc.password" value="SUA_SENHA_AQUI"/>
            
            <property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
            <property name="hibernate.hbm2ddl.auto" value="update"/>
            <property name="hibernate.show_sql" value="true"/>
            <property name="hibernate.format_sql" value="true"/>
        </properties>
    </persistence-unit>
</persistence>
```

-----

## 5\. Implementação do Sistema

### 5.1. Classe de Entidade (`Album.java`)

Esta classe representa a tabela no banco de dados.

```java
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

    public Album() {}

    // Getters e Setters
    public Long getId() { return id; }
    public String getNomeAlbum() { return nomeAlbum; }
    public void setNomeAlbum(String nomeAlbum) { this.nomeAlbum = nomeAlbum; }
    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }
    public String getBanda() { return banda; }
    public void setBanda(String banda) { this.banda = banda; }
    public String getGeneroMusical() { return generoMusical; }
    public void setGeneroMusical(String generoMusical) { this.generoMusical = generoMusical; }
    public String getGravadora() { return gravadora; }
    public void setGravadora(String gravadora) { this.gravadora = gravadora; }
    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }
}
```

### 5.2. Testando a Inserção (`Inserir.java`)

Classe principal para persistir um novo álbum no banco de dados.

```java
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Inserir {
    public static void main(String[] args) {
        // Inicializa a fábrica com o nome da unidade de persistência
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("Album");
        EntityManager em = factory.createEntityManager();

        // Criação do objeto Album
        Album album = new Album();
        album.setNomeAlbum("Thriller");
        album.setArtista("Michael Jackson");
        album.setBanda("N/A");
        album.setGeneroMusical("Pop, Rock, R&B");
        album.setGravadora("Epic Records");
        album.setAnoLancamento(1982);

        // Execução da transação
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(album);
        tx.commit();

        // Fechamento das conexões
        em.close();
        factory.close();
        
        System.out.println("Álbum inserido com sucesso!");
    }
}
```
---

## 6. Como Executar

1. No arquivo **Inserir.java**, clique com o botão direito em qualquer parte do código.
2. Clique na opção **Run File**.
3. Se tudo estiver correto, aparecerá a mensagem **BUILD SUCCESSFUL** em verde no seu terminal.

---