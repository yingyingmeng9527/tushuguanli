package demosingleton;

/**
 * @Author 12629
 * @Description：
 */
public class School {

    public static void main(String[] args) {
        Principal principal = Principal.getPrincipal();
        principal.announcement("今天全校放假3天");

        Principal principal2 = Principal.getPrincipal();
        principal2.approveDocument("食堂的饭每次都要加肉的文件");

        System.out.println("上述两个是同一位校长吗？ " + (principal == principal2));
    }
}
