package basic.project.basic.repository;

import basic.project.basic.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<UserEntity,Long> {
}
