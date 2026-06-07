package com.projetoBarbearia.Barbearia.projeto.Repository;

import com.projetoBarbearia.Barbearia.projeto.Entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, UUID> {
}
