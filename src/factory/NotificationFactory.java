package factory;

public class NotificationFactory {
public static Notification SendNotification(String Type) {  // we use static here coz see as we said no creation of object in business logic(service side) this sendNotification method should used in service side( notifyService class) so rather than creating an object( violates the rule of factory design which is no creation of object in service side) to access this method,we can access SendNotification method by calling NotificationFactory class coz static helps to access the method by calling class without creating an object,as static acts as class level. 
	if(Type.equals("EMAIL")) {
		return new EmailNotification();              // If you want to access a method or variable from another class without creating an object using the new keyword, you can use the static keyword. Static belongs to the class level rather than the object level. Therefore, static methods and variables can be accessed directly using the class name, without creating an object.
	} else if(Type.equals("SMS")) {
		return new SmsNotification();
	}
	
	throw new IllegalArgumentException("Invalid Type");
}
}    // also we can use list and for loop for continuity rather than individual and specific based like email or sms..

      // using list and for loop based helps in clean usage,just we can add another feature other than email or sms so we can make changes in code in required areas.


/* here we use notification but not EmailNotification or SmsNotification because the return of object would be either from EmailNotification or SmsNotification so we use Notification Interface,which handles both classes,so using interface we can get object of desired class,as both classes implements notification interface */
/* This is polymorphism: an interface reference can hold an object of different implementing classes.*/