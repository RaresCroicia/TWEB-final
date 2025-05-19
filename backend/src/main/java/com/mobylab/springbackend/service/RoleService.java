package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.role.RoleRequestDTO;
import com.mobylab.springbackend.dto.role.RoleResponseDTO;
import com.mobylab.springbackend.entity.Role;
import com.mobylab.springbackend.exception.BadRequestException;
import com.mobylab.springbackend.exception.ResourceNotFoundException;
import com.mobylab.springbackend.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;

    private static final Logger logger = LoggerFactory.getLogger(RoleService.class);

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleResponseDTO createRole(RoleRequestDTO roleRequestDTO) {
        Role role = new Role();
        role.setName(roleRequestDTO.getName());
        Role savedRole = roleRepository.save(role);
        return convertToResponseDTO(savedRole);
    }

    public RoleResponseDTO getRoleById(UUID id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        return convertToResponseDTO(role);
    }

    public RoleResponseDTO getRoleByName(String name) {
        Role role = roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with name: " + name));
        return convertToResponseDTO(role);
    }

    public List<RoleResponseDTO> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public RoleResponseDTO updateRole(UUID id, RoleRequestDTO roleRequestDTO) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        role.setName(roleRequestDTO.getName());
        Role updatedRole = roleRepository.save(role);
        return convertToResponseDTO(updatedRole);
    }

    public void deleteRole(UUID id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found with id: " + id);
        }
        roleRepository.deleteById(id);
    }

    private RoleResponseDTO convertToResponseDTO(Role role) {
        RoleResponseDTO responseDTO = new RoleResponseDTO();
        responseDTO.setId(role.getId());
        responseDTO.setName(role.getName());
        return responseDTO;
    }

    public List<String> addRoles(List<String> roleNameList) {
        if (roleNameList.isEmpty()) {
            logger.info("Role list shouldn't be empty");
            throw new BadRequestException("Role list shouldn't be empty");
        }

        return roleNameList.stream()
                .filter(name -> roleRepository.findRoleByName(name).isEmpty())
                .peek(name -> {
                    Role role = new Role().setName(name);
                    roleRepository.save(role);
                })
                .toList();
    }
}
