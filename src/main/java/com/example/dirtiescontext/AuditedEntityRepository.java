package com.example.dirtiescontext;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditedEntityRepository extends JpaRepository<AuditedEntity, Long> {

}
