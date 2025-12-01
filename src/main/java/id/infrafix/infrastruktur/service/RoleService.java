package id.infrafix.infrastruktur.service;

import id.infrafix.infrastruktur.dto.RoleRequest;
import id.infrafix.infrastruktur.dto.RoleResponse;
import id.infrafix.infrastruktur.model.Role;
import id.infrafix.infrastruktur.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleResponse createRole(RoleRequest roleRequest) {
        Role role = new Role();
        role.setRoleName(roleRequest.getRoleName());
        role.setDescription(roleRequest.getDescription());
        Role savedRole = roleRepository.save(role);
        return mapToRoleResponse(savedRole);
    }

    public List<RoleResponse> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream()
                .map(this::mapToRoleResponse)
                .collect(Collectors.toList());
    }

    public RoleResponse getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
        return mapToRoleResponse(role);
    }

    public RoleResponse updateRole(Long id, RoleRequest roleRequest) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));

        role.setRoleName(roleRequest.getRoleName());
        role.setDescription(roleRequest.getDescription());

        Role updatedRole = roleRepository.save(role);
        return mapToRoleResponse(updatedRole);
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    private RoleResponse mapToRoleResponse(Role role) {
        return new RoleResponse(role.getRoleId(), role.getRoleName(), role.getDescription(), role.getCreatedAt());
    }
}
