package user.factory;

import user.AdminUser;
import user.User;

/**
 * @Author 12629
 * @Description：
 */
public class AdminUserFactory implements IUserFactory{
    @Override
    public User createUser(String name, int userID) {
        return new AdminUser(name,userID);
    }
}
