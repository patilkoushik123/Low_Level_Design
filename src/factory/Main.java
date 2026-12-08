
package factory;

public class Main {
    public static void main(String[] args) {

        NotifyService ns = new NotifyService();

        ns.emailNotifications();
        ns.smsNotifications();
    }
}
