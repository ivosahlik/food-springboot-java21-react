package cz.ivosahlik.foodapp.role.services;

import cz.ivosahlik.foodapp.response.Response;
import cz.ivosahlik.foodapp.role.dtos.RoleDTO;

import java.util.List;

public interface RoleService {


    Response<RoleDTO> createRole(RoleDTO roleDTO);

    Response<RoleDTO> updateRole(RoleDTO roleDTO);

    Response<List<RoleDTO>> getAllRoles();

    Response<?> deleteRole(Long id);
}
