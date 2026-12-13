
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.TokenRecuperacaoSenha;
import com.sloadfit.sloadfit.api.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRecuperacaoSenhaRepository
        extends JpaRepository<TokenRecuperacaoSenha, Integer> {

    List<TokenRecuperacaoSenha> findAllByUsuarioAndUtilizadoFalse(Usuario usuario);

    Optional<TokenRecuperacaoSenha> findTopByUsuarioOrderByDataCriacaoDesc(Usuario usuario);
}
