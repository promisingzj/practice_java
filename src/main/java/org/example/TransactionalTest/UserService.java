package org.example.TransactionalTest;


import java.util.List;

public interface UserService {
    void createUserWithRequired(User user);
    void createUserWithRequiresNew(User user);
    void createUserWithNested(User user);
    void performNestedOperation(User user);
    User findUserById(Long id);

    List<User> findAllUsers();
}