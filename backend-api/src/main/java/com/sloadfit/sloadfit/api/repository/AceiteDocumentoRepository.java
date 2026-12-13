
package com.sloadfit.sloadfit.api.repository;

import com.sloadfit.sloadfit.api.entity.AceiteDocumento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AceiteDocumentoRepository
        extends JpaRepository<AceiteDocumento, Integer> {

    List<AceiteDocumento> findByUsuario_IdUsuario(Integer idUsuario);
}
