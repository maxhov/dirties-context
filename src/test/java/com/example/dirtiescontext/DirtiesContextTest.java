package com.example.dirtiescontext;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;

@TestClassOrder(ClassOrderer.ClassName.class)
class DirtiesContextTest {

    @Nested
    @DataJpaTest(
        properties = {
            "spring.datasource.url=jdbc:tc:postgresql:16-alpine:///test",
            "spring.jpa.hibernate.ddl-auto=create-drop"
        }
    )
    @Import(JpaConfiguration.class)
    class AuditedEntityRepositoryTest {

        @Autowired
        private AuditedEntityRepository auditedEntityRepository;

        @Test
        void shouldHaveCreatedDate() {
            var entity = new AuditedEntity();
            var persisted = auditedEntityRepository.save(entity);
            assertThat(persisted.getCreatedDate()).isNotNull();
        }
    }


    @Nested
    @DataJpaTest(
        properties = {
            "spring.datasource.url=jdbc:tc:postgresql:16-alpine:///test",
            "spring.jpa.hibernate.ddl-auto=create-drop"
        }
    )
    @DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
    class SomeOtherTest {

        @Autowired
        private AuditedEntityRepository auditedEntityRepository;

        @Test
        void shouldHaveNoCreatedDate() {
            var entity = new AuditedEntity();
            var persisted = auditedEntityRepository.save(entity);
            assertThat(persisted.getCreatedDate()).isNull();
        }

    }
}
