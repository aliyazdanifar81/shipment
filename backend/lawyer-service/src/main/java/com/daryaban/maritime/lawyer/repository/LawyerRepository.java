package com.daryaban.maritime.lawyer.repository;

import com.daryaban.maritime.lawyer.model.Lawyer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LawyerRepository extends JpaRepository<Lawyer, Long> {
    List<Lawyer> findAllByOrderByDisplayOrderAscIdAsc();
}
