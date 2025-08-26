package persistance.dao;

import persistance.model.Permission;

import java.util.*;

public interface PermissionRepository extends JpaRep<Permission, Integer> {
    Optional<Permission> findByPermissionName(String name);
}