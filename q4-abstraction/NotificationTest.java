// Name: Iibimiteeny Blossom Aliodi | Student ID: 22440481 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
   
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your exam timetable has been published on the portal."));
        service.add(new PushNotification("tok_abc123456", "Assignment 1 is due soon."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "A".repeat(161)));

        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2027-01-15 09:00");
    }
}