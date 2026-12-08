package factory;

public class NotifyService {
 EmailNotification en = new EmailNotification();
 SmsNotification sn = new SmsNotification();
 
       public void emailNotifications() {
    	   en.send();
       }
       
       public void smsNotifications() {
    	   sn.send();
       }
	
	
	
}
