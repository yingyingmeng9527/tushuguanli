import user.AdminUser;
import user.NormalUser;
import user.ProxyUser;
import user.User;
import user.factory.AdminUserFactory;
import user.factory.IUserFactory;
import user.factory.NormalUserFactory;

import java.util.Scanner;

/**
 * @Author 12629
 * @Description：
 */
public class LibrarySystem {

    public static void main(String[] args) {

        // 工厂模式
        IUserFactory adminUserFactory = new AdminUserFactory();
        User admin = adminUserFactory.createUser("刘备", 1);


        IUserFactory normalUserFactory = new NormalUserFactory();
        User normal1 = normalUserFactory.createUser("张飞", 2);

        User normal2 = normalUserFactory.createUser("关羽", 3);

        //代理模式
        ProxyUser proxyUserAdmin = new ProxyUser(admin);
        ProxyUser proxyUserNormal1 = new ProxyUser(normal1);
        ProxyUser proxyUserNormal2 = new ProxyUser(normal2);

        LibrarySystem librarySystem = new LibrarySystem();

        ProxyUser currentUser = librarySystem.selectProxyRole(proxyUserAdmin,proxyUserNormal1,proxyUserNormal2);

        while (true) {
            int choice = currentUser.display();
            //如何实现 选择几（choice） 就执行 哪个用户（currentUser）的哪个操作？

            currentUser.handleOperation(choice);
        }

    }


    public  ProxyUser selectProxyRole(ProxyUser proxyUserAdmin,
                                      ProxyUser proxyUserNormal1,ProxyUser proxyUserNormal2) {

        System.out.println("选择角色进行登录：");
        System.out.println("1.管理员\n2.普通用户(张飞)\n3.普通用户(关羽)\n4.退出系统");
        ProxyUser currentUser = null;

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                currentUser = proxyUserAdmin;
                break;
            case 2:
                currentUser = proxyUserNormal1;
                break;
            case 3:
                currentUser = proxyUserNormal2;
                break;
            case 4:
                System.exit(0);
                System.out.println("退出系统了...");
                break;
            default:
                break;
        }
        return currentUser;

    }


    public static void main1(String[] args) {
        // 直接创建管理员用户
        User adminUser = new AdminUser("刘备", 1);
        // 直接创建普通用户
        User normalUser1 = new NormalUser("关羽", 2);

        User normalUser2 = new NormalUser("张飞", 3);
    }
}
