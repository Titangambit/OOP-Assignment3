interface Notification{
    void sendAlert(String receiver, String message);
}
class EmailNotification implements Notification{
    @Override
    public void sendAlert(String receiver, String message){
        System.out.println("Sending Email...");
        System.out.println("To: " +receiver);
        System.out.println("Message: " + message);
        System.out.println("Status: Email sent successfully via SMTP server.\n");
    }
}
class SMSNotification implements Notification{
    @Override
    public void sendAlert(String receiver, String message){
        System.out.println("Sending SMS...");
        System.out.println("To (Phone): " + receiver);
        System.out.println("Message: " + message);
        System.out.println("Status: SMS delivered successfully via Telecom Gateway.\n");
    }
}
public class Alert {
    public static void main(String[] args) {
        Notification email1=new EmailNotification();
        Notification sms1=new SMSNotification();
        email1.sendAlert("ram123@gmail.com","Hello World!");
        sms1.sendAlert("binod234@gmail.com","You have 40k dues!");
    }
}
