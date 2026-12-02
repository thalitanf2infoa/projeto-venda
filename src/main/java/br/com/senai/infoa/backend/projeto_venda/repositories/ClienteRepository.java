package br.com.senai.infoa.backend.projeto_venda.repositories;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import br.com.senai.infoa.backend.projeto_venda.models.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByEmail(String email);

}