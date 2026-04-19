package demofactoryproxy;

/**
 * @Author 12629
 * @Description：
 */
public class AdminUser extends User{

    public AdminUser(String name,int age) {
        super(name, age);
    }

    @Override
    public void menu() {
        System.out.println("管理员的菜单");
    }

    public void addBook(String bookName) {
        System.out.println("管理员 " + name + " 上架了 " + bookName);
    }


}
