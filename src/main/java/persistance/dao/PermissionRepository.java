package persistance.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNullApi;
import org.springframework.stereotype.Repository;
import persistance.model.Permission;

import java.util.*;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Integer> {

    Optional<Permission> findByPermissionName(String name);

    Permission save(Permission permission);

    Optional<Permission> findById(Integer id);

    List<Permission> findAll();

    boolean existsById(Integer id);

    void deleteById(Integer id);
}