package service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import persistance.dao.PermissionRepository;
import persistance.model.Permission;
import persistance.model.PermissionDTO;

import java.util.*;
import java.util.stream.Collectors;

@Service

public class PermissionService{

    private final PermissionRepository permissionRepository;
    private final ModelMapper modelMapper;

    public PermissionService(PermissionRepository permissionRepository, ModelMapper modelMapper) {
        this.permissionRepository = permissionRepository;
        this.modelMapper = modelMapper;
    }

    public PermissionDTO addPermission(PermissionDTO permissionDTO) {

        Permission permission = modelMapper.map(permissionDTO, Permission.class);
        Permission saved = permissionRepository.save(permission);
        return modelMapper.map(saved, PermissionDTO.class);
    }



    public PermissionDTO getPermissionById(Integer id) {

        return permissionRepository.findById(id)
                .map(p -> modelMapper.map(p , PermissionDTO.class))
                .orElse(null);
    }



    public PermissionDTO getPermissionByName(String name) {

        return permissionRepository.findByPermissionName(name)
                .map(p -> modelMapper.map(p, PermissionDTO.class))
                .orElse(null);
    }



    public List<PermissionDTO> getAllPermissions() {

        return permissionRepository.findAll().stream()
                .map(p -> modelMapper.map(p, PermissionDTO.class))
                .collect(Collectors.toList());
    }



    public PermissionDTO updatePermission(Integer id, PermissionDTO permissionDTO) {
        Optional<Permission> optionalPermission = permissionRepository.findById(id);
        if (optionalPermission.isEmpty()) return null;

        Permission permission = optionalPermission.get();
        if (permissionDTO.getPermissionName() != null) permission.setPermissionName(permissionDTO.getPermissionName());
        if (permissionDTO.getDescription() != null) permission.setDescription(permissionDTO.getDescription());

        Permission updated = permissionRepository.save(permission);
        return modelMapper.map(updated, PermissionDTO.class);
    }



    public boolean removePermission(Integer id) {
        if (!permissionRepository.existsById(id)) return false;
        permissionRepository.deleteById(id);
        return true;
    }
}
