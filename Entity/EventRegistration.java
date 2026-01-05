package Entity;

public class EventRegistration 
{

    private String id;
    private String name;
    private String email;
    private String phone;
    private String event;
    private String ticket;

    public EventRegistration() {}

    public EventRegistration(String id, String name, String email,String phone, String event, String ticket)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.event = event;
        this.ticket = ticket;
    }

   

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }

    public String getTicket() { return ticket; }
    public void setTicket(String ticket) { this.ticket = ticket; }

    
    public void showRegistration() 
	{
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Event: " + event);
        System.out.println("Ticket: " + ticket);
    }

    
    public String getRegistrationInfo() 
	{
        return "ID: " + id + ", Name: " + name + ", Email: " + email + ", Phone: " + phone + ", Event: " + event + ", Ticket: " + ticket;
               
    }
}
