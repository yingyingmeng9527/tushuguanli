package demofactoryproxy;

import com.bit.utils.FileUtils;

/**
 * @Author 12629
 * @Description：
 */
public class Test {

    public static void main(String[] args) {
        UserFactory adminUserFactory = new AdminFactory();
        User admin = adminUserFactory.createUser("唐僧",100);


        UserFactory NormalUserFactory = new NormalUserFactory();

        User normal1 = NormalUserFactory.createUser("孙悟空",1000);

        User normal2 = NormalUserFactory.createUser("猪八戒",800);


        //使用代理模式
        ProxyUser proxyUserAdmin = new ProxyUser(admin);
        proxyUserAdmin.borrowBook("西游记");

        ProxyUser proxyUserNormal = new ProxyUser(normal1);
        proxyUserNormal.addBook("水浒传");
        proxyUserNormal.borrowBook("西游记");

    }

    public static void main1(String[] args) {
        AdminUser adminUser = new AdminUser("唐僧",100);

        NormalUser normalUser1 = new NormalUser("孙悟空",1000);

        NormalUser normalUser2 = new NormalUser("猪八戒",800);


    }
}
