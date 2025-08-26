package service;

import persistance.model.PermissionDTO;

import java.util.*;

public interface IPermissionService {

    PermissionDTO addPermission(PermissionDTO permission);
    PermissionDTO getPermissionById(Integer id);
    PermissionDTO getPermissionByName(String name);
    List<PermissionDTO> getAllPermissions();
    PermissionDTO updatePermission(Integer id, PermissionDTO permission);
    boolean removePermission(Integer id);
}
