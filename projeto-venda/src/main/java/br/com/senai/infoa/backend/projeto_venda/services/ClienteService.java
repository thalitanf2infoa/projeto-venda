package br.com.senai.infoa.backend.projeto_venda.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import br.com.senai.infoa.backend.projeto_venda.repositories.ClienteRepository;

import br.com.senai.infoa.backend.projeto_venda.models.Cliente;


@Service 

public class ClienteService {

  

  @Autowired 

  private ClienteRepository clienteRepository;


  public Long contar() {

    return clienteRepository.count();

  }


  public List<Cliente> listar() {

      return clienteRepository.findAll();

  }


  public Cliente buscarPorId(Integer id) {

      return clienteRepository.findById(id).get();

  }

}