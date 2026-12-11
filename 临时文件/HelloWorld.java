/**
 * 这是一个简单的Java程序，用于验证JDK配置是否成功
 * 程序会输出"Hello World"并显示当前Java版本信息
 */
public class HelloWorld {
    /**
     * 程序的入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 输出"JDK配置成功"的提示信息
        System.out.println("✅ JDK配置成功！Hello World!");
        // 输出当前Java版本信息
        System.out.println("Java版本: " + System.getProperty("java.version"));
    }
}