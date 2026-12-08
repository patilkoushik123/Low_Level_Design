package factory;

public class NotifyService {
  public void sendNotification() {
	
	Notification notification =   NotificationFactory.SendNotification("EMAIL");
	notification.send();
  }
	
	
	
}
