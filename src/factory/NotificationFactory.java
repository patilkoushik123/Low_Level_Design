package factory;

public class NotificationFactory {
public static Notification SendNotification(String Type) {
	if(Type.equals("EMAIL")) {
		return new EmailNotification();
	} else if(Type.equals("SMS")) {
		return new SmsNotification();
	}
	
	throw new IllegalArgumentException("Invalid Type");
}
}
