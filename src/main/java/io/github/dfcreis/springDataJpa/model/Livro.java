package io.github.dfcreis.springDataJpa.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "livros")
@Data
@ToString(exclude = "autor")
@EntityListeners(AuditingEntityListener.class)
public class Livro {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name= "isbn", length = 20, nullable = false)
    private String isbn;

    @Column(name= "titulo", length = 150, nullable = false)
    private String titulo;

    @Column(name = "data_publicacao", nullable = false)
    private LocalDate dataPublicacao;

    @CreatedDate
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;

    @LastModifiedDate
    @Column(name= "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    @Column(name= "id_usuario")
    private UUID idUsuario;

    @Enumerated(EnumType.STRING)
    @Column(name= "genero", nullable = false)
    private GeneroLivro genero;

    @Column(name= "preco",precision = 18, scale = 2)
    private BigDecimal preco;

    @ManyToOne(
            //cascade = CascadeType.ALL,
            fetch = FetchType.LAZY) //muitos para um (Um autor pode ter varios livros)
    @JoinColumn(name= "id_autor")
    private Autor autor;


}
