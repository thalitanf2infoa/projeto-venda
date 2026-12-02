package br.com.senai.infoa.backend.projeto_venda.services;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.senai.infoa.backend.projeto_venda.models.Cliente;
import br.com.senai.infoa.backend.projeto_venda.repositories.ClienteRepository;


@Service
public class ClienteService {

  private final ClienteRepository clienteRepository;
  private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  public ClienteService(ClienteRepository clienteRepository) {
      this.clienteRepository = clienteRepository;
  }

  public Long contar() {
    return clienteRepository.count();
  }

  public List<Cliente> listar() {
      return clienteRepository.findAll();
  }

  public Cliente buscarPorId(Integer id) {
      return clienteRepository.findById(id)
          .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
  }

  public Cliente cadastrar(Cliente cliente) {
      if (cliente == null || cliente.getNome() == null || cliente.getNome().isBlank()
          || cliente.getEmail() == null || cliente.getEmail().isBlank()
          || cliente.getSenha() == null || cliente.getSenha().isBlank()) {
          throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome, e-mail e senha são obrigatórios");
      }

      cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
      return clienteRepository.save(cliente);
  }

  public Cliente login(String email, String senha) {
      if (email == null || email.isBlank() || senha == null || senha.isBlank()) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas");
      }

      Cliente cliente = clienteRepository.findByEmail(email)
          .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas"));

      if (cliente.getSenha() == null || !passwordEncoder.matches(senha, cliente.getSenha())) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas");
      }

      return cliente;
  }
}