package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserServiceImpl();

        // 1) Create table
        service.createUsersTable();

        // 2) Add 4 users (each addition prints confirmation from DAO)
        service.saveUser("John", "Doe", (byte) 25);
        service.saveUser("Jane", "Smith", (byte) 30);
        service.saveUser("Mike", "Brown", (byte) 41);
        service.saveUser("Sara", "Lee", (byte) 22);

        // 3) Get all users and print (User#toString should be implemented)
        service.getAllUsers().forEach(System.out::println);

        // 4) Clear table
        service.cleanUsersTable();

        // 5) Drop table
        service.dropUsersTable();

    }
}
