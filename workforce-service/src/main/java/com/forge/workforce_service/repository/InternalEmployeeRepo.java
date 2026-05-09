package com.forge.workforce_service.repository;

import com.forge.workforce_service.entity.InternalEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternalEmployeeRepo extends JpaRepository<InternalEmployee,Integer> {
}
