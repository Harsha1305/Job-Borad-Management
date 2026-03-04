package com.engineerneedjob.jobmanagementapp.service;

import com.engineerneedjob.jobmanagementapp.model.Users;

public interface UserService {
    Users getCurrentUser(String userName);

    Users saveUser(Users user);

    Users updateUser(Users user);

    public boolean deleteUser(String userName);


}
