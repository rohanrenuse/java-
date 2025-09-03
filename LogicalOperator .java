public class LogicalOperator {
    public static void main(String[] args) {
        boolean rameshHasTicket = true;
        boolean sureshHasTicket = false;

        // AND: Both must have tickets
        boolean bothHaveTickets = rameshHasTicket && sureshHasTicket;

        // OR: Either one has a ticket
        boolean eitherHasTicket = rameshHasTicket || sureshHasTicket;

        System.out.println("Do both have tickets? " + bothHaveTickets);
        System.out.println("Does either have a ticket? " + eitherHasTicket);
    }
}
