package cz.ivosahlik.foodapp.auth_users.services;

import cz.ivosahlik.foodapp.auth_users.dtos.UserDTO;
import cz.ivosahlik.foodapp.auth_users.entity.User;
import cz.ivosahlik.foodapp.response.Response;

import java.util.List;

public interface UserService {


    User getCurrentLoggedInUser();

    Response<List<UserDTO>> getAllUsers();

    Response<UserDTO> getOwnAccountDetails();

    Response<?> updateOwnAccount(UserDTO userDTO);

    Response<?> deactivateOwnAccount();

}
