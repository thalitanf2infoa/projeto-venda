package br.com.senai.infoa.backend.projeto_venda.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.senai.infoa.backend.projeto_venda.models.Cliente;
import br.com.senai.infoa.backend.projeto_venda.services.ClienteService;


@RestController
@RequestMapping("/cliente")
public class ClienteController {

  private final ClienteService clienteService;

  public ClienteController(ClienteService clienteService) {
    this.clienteService = clienteService;
  }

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

  @PostMapping("/cadastrar")
  public Cliente cadastrar(@RequestBody Cliente cliente) {
    return clienteService.cadastrar(cliente);
  }

  @PostMapping("/login")
  public Cliente login(@RequestBody LoginRequest request) {
    return clienteService.login(request.email(), request.senha());
  }

  public record LoginRequest(String email, String senha) {
  }
}
