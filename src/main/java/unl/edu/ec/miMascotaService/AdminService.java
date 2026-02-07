package unl.edu.ec.miMascotaService;

import javax.management.relation.Role;

public class AdminService {

    public boolean checkUser(String userName){

        return false;
    }

    public boolean checkRole(String userName, Role role){

        return false;
    }

    public boolean createUser(String userName, String password, Role role){
        return false;
    }

    public boolean deleteUser(String userName){
        return false;
    }

    public boolean changePassword(String userName, Role role, String newPassword){
        return false;
    }

    public boolean changeUserName(String userName, Role role, String newUserName){
        return false;
    }

    public void authenticate(String username, String password){
    }


}
