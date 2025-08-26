package service;

import persistance.model.PermissionDTO;

import java.util.List;

public class PermissionService implements IPermissionService{
    
    @Override
    public PermissionDTO addPermission(PermissionDTO permission) {
        return null;
    }

    @Override
    public PermissionDTO getPermissionById(Integer id) {
        return null;
    }

    @Override
    public PermissionDTO getPermissionByName(String name) {
        return null;
    }

    @Override
    public List<PermissionDTO> getAllPermissions() {
        return List.of();
    }

    @Override
    public PermissionDTO updatePermission(Integer id, PermissionDTO permission) {
        return null;
    }

    @Override
    public boolean removePermission(Integer id) {
        return false;
    }
}
