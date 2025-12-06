package com.royalspring.app.repository;

import com.royalspring.app.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EntityRepository extends JpaRepository<Entidad, Long> {


}
