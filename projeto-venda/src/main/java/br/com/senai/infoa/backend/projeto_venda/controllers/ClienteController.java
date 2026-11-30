package br.com.senai.infoa.backend.projeto_venda.controllers;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.PathVariable;



import br.com.senai.infoa.backend.projeto_venda.services.ClienteService;

import br.com.senai.infoa.backend.projeto_venda.models.Cliente;



@RestController 

@RequestMapping("/cliente")

public class ClienteController {

 

  @Autowired 

  private ClienteService clienteService;    


 @GetMapping("/contar")

 public Long contar() {

   return clienteService.contar();

 }

  

 @GetMapping("/listar")

 public List<Cliente> listar() {

   return clienteService.listar();

 }


 @GetMapping("/buscar/{id}")

 public Cliente buscarPorId(@PathVariable Integer id) {

   return clienteService.buscarPorId(id);

 }


}

