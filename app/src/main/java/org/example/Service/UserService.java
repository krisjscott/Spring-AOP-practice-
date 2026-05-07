package org.example.Service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    @Getter
    @Setter
    @AllArgsConstructor
    public class User{
        private String name;
        private int age;
        private String address;

        }


    private User user;

    public UserService(){
        user = new User("Krish", 22, "Pune");
    }

    public void logIn() {
        System.out.println("Loggin user in: ");
    }

    public void logOut() throws  Exception {
        System.out.println("Logout user in: ");
        throw new Exception("Enable to logout the user");

    }
}
