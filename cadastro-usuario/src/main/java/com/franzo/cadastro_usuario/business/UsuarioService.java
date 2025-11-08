package com.franzo.cadastro_usuario.business;

import org.springframework.stereotype.Service;

import com.franzo.cadastro_usuario.infrastructure.entitys.Usuario;
import com.franzo.cadastro_usuario.infrastructure.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	private final UsuarioRepository repository;
	
	UsuarioService(UsuarioRepository repository){
		this.repository = repository;
	}
	
	public void salvarUsuario(Usuario usuario) {
		repository.saveAndFlush(usuario);
	}

	public Usuario buscarUsuarioPorEmail(String email) {
		return repository.findByEmail(email).orElseThrow(
				() -> new RuntimeException("Email not found")
				);
	}

	public void deletarUsuarioPorEmail(String email) {
		repository.deleteByEmail(email);
	}
	
	public void atualizarUsuarioPorId(Integer id,Usuario usuario) {
		Usuario usuarioEntity = repository.findById(id).orElseThrow(() ->
			new RuntimeException("User not found"));
		Usuario usuarioAtualizado = Usuario.builder()
				.email(usuario.getEmail() != null ? usuario.getEmail():
					usuarioEntity.getEmail())
				.nome(usuario.getNome() != null ? usuario.getNome() : 
					usuarioEntity.getNome())
				.id(usuarioEntity.getId())
				.build();
			repository.saveAndFlush(usuarioAtualizado);
	}
}
