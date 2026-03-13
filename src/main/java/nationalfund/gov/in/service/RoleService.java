package nationalfund.gov.in.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.Role;
import nationalfund.gov.in.repository.RoleRepository;

@Service
public interface RoleService {

	public static final RoleRepository roleRepository = null;

    public default Optional<Role> findByName(String name) {
        return roleRepository.findByName(name);
    }

    public default void saveRole(Role role) {
        roleRepository.save(role);
    }
}
