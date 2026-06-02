package org.example.TransactionalTest;



public interface UserService {
    void createUserWithRequired(User user);
    void createUserWithRequiresNew(User user);
    void createUserWithNested(User user);
    void performNestedOperation(User user);
    User findUserById(Long id);
}    