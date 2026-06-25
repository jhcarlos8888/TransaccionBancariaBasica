package com.bank.cuentas.domain.repository;

import com.bank.cuentas.domain.model.ClienteSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteSnapshotRepository
        extends JpaRepository<ClienteSnapshot, Long> {

    Optional<ClienteSnapshot> findByClienteId(String clienteId);

    boolean existsByClienteId(String clienteId);
}
