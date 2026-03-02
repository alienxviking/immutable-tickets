import com.example.tickets.IncidentTicket;
import com.example.tickets.TicketService;

import java.util.List;

/**
 * Starter demo that shows why mutability is risky.
 *
 * After refactor:
 * - direct mutation should not compile (no setters)
 * - external modifications to tags should not affect the ticket
 * - service "updates" should return a NEW ticket instance
 */
public class TryIt {

    public static void main(String[] args) {
        TicketService service = new TicketService();

        // 1. Create a ticket using the service (which uses the Builder)
        IncidentTicket t1 = service.createTicket("TCK-1001", "reporter@example.com", "Payment failing on checkout");
        System.out.println("Created: " + t1);

        // 2. "Update" ticket through service - returns a NEW instance
        IncidentTicket t2 = service.assign(t1, "agent@example.com");
        IncidentTicket t3 = service.escalateToCritical(t2);

        System.out.println("\nOriginal ticket (should be unchanged): " + t1);
        System.out.println("After assignment (new object): " + t2);
        System.out.println("After escalation (new object): " + t3);

        // 3. Demonstrate that the tags list is protected
        try {
            List<String> tags = t3.getTags();
            tags.add("HACKED_FROM_OUTSIDE");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nSuccessfully blocked external tag mutation: " + e.getMessage());
        }
        
        System.out.println("Ticket tags after attempted hack: " + t3.getTags());

        // 4. Demonstrate Builder usage directly
        IncidentTicket custom = IncidentTicket.builder()
                .id("TCK-9999")
                .reporterEmail("boss@work.com")
                .title("Low ink in printer")
                .priority("LOW")
                .slaMinutes(480)
                .build();
        System.out.println("\nCustom built ticket: " + custom);
    }
}
