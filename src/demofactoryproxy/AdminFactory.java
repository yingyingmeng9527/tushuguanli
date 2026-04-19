package demofactoryproxy;

/**
 * @Author 12629
 * @Description：
 */
public class AdminFactory implements UserFactory{
    @Override
    public User createUser(String name, int age) {
        return new AdminUser(name,age);
    }
}
