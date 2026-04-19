package demofactoryproxy;

/**
 * @Author 12629
 * @Description：
 */
public class NormalUser extends User{
    public NormalUser(String name, int age) {
        super(name, age);
    }

    @Override
    public void menu() {
        System.out.println("普通用户的菜单");
    }

    public void borrowBook(String bookName) {
        System.out.println("普通用户 " + name + " 借阅了 " + bookName);
    }
}
