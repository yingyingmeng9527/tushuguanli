package user.factory;

import user.User;

/**
 * @Author 12629
 * @Description：
 */
public interface IUserFactory {

    User createUser(String name,int userID);
}
