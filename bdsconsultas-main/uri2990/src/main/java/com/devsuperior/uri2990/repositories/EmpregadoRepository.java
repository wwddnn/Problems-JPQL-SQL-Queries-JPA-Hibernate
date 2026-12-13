package com.devsuperior.uri2990.repositories;

import com.devsuperior.uri2990.dto.EmpregadoDeptDTO;
import com.devsuperior.uri2990.projections.EmpregadoDeptProjection;
import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.uri2990.entities.Empregado;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmpregadoRepository extends JpaRepository<Empregado, String> {

    //SQL Query
    @Query(nativeQuery = true, value = "SELECT empregados.cpf, empregados.enome, departamentos.dnome "
            + "FROM empregados "
            + "INNER JOIN departamentos ON departamentos.dnumero = empregados.dnumero "
            + "LEFT JOIN trabalha ON trabalha.cpf_emp = empregados.cpf "
            + "WHERE trabalha.cpf_emp IS NULL "
            + "ORDER BY empregados.cpf ")
    List<EmpregadoDeptProjection> search1();

    //JPQL Query
    @Query(value = "SELECT new com.devsuperior.uri2990.dto.EmpregadoDeptDTO (obj.cpf, obj.enome, obj.departamento.dnome) "
            + "FROM Empregado obj "
            + "WHERE obj.projetosOndeTrabalha IS EMPTY "
            + "ORDER BY obj.cpf ")
    List<EmpregadoDeptDTO> search2();
}
