package divisha;

public class NotificationService {
	
	public void SendSMS(String mobile,String message) 
	{
		System.out.println("SMS to" + mobile + " : "+  message);
	}

	public void SendEmail(String email,String message) 
	{
	System.out.println("Email To" + email + " : " + message);
	}

	}


