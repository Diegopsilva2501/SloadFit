
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.QuestionarioSaude;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QuestionarioSaudeRepository
        extends JpaRepository<QuestionarioSaude, Integer> {

    Optional<QuestionarioSaude> findByUsuario_IdUsuario(Integer idUsuario);
}
