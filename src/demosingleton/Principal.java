package demosingleton;

/**
 * @Author 12629
 * @Description：
 */
public class Principal {

    private static Principal principal;

    public String name;

    private Principal(String name) {
        this.name = name;
    }

    public static Principal getPrincipal() {
        if(principal == null) {
            principal = new Principal("王校长");
        }
        return principal;
    }

    // 校长的一些方法
    public void announcement(String message) {
        System.out.println(name + "通知：" + message);
    }

    public void approveDocument(String file) {
        System.out.println(name + "审批通过：" + file);
    }

}
