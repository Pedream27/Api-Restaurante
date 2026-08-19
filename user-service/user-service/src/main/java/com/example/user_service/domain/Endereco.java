package com.example.user_service.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "enderecos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @EqualsAndHashCode.Include
    private UUID id;

    @NotBlank(message = "A rua é obrigatória")
    @Column(nullable = false)
    private String rua;

    @NotBlank(message = "O número é obrigatório. Use 'S/N' caso não possua.")
    @Column(nullable = false)
    private String numero;

    @NotBlank(message = "O bairro é obrigatório")
    @Column(nullable = false)
    private String bairro;

    @NotBlank(message = "A cidade é obrigatória")
    @Column(nullable = false)
    private String cidade;

    @NotBlank(message = "O CEP é obrigatório")
    @Pattern(regexp = "\\d{5}-\\d{3}|\\d{8}", message = "O CEP deve estar no formato 00000-000 ou 00000000")
    @Column(nullable = false, length = 9)
    private String cep;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude 
    @JsonBackReference
    private User user; 
}
