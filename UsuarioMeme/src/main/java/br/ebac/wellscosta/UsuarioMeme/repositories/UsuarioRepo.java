package br.ebac.wellscosta.UsuarioMeme.repositories;

import br.ebac.wellscosta.UsuarioMeme.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepo extends JpaRepository<Usuario, Long> {
}
