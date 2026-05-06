public class Call {
    private static int nextId = 1001;
    int id;
    String customerName, issue, timestamp, resolvedTime, handledBy;

    public Call(String name, String issue, String time) {
        this.id = nextId++;
        this.customerName = name;
        this.issue = issue;
        this.timestamp = time; // This is the 'received' time
    }

    public void resolve(String agentName, String time) {
        this.handledBy = agentName;
        this.resolvedTime = time; // This is the 'completed' time
    }

    @Override
    public String toString() {
        // We now "read" the variables by including them in this string
        return String.format("ID: %-5d | Cust: %-10s | Agent: %-10s | Issue: %-10s | Rec: %s | Res: %s", 
                              id, customerName, (handledBy != null ? handledBy : "N/A"), 
                              issue, timestamp, (resolvedTime != null ? resolvedTime : "Pending"));
    }
}