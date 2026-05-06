public class AgentManager {
    private Agent head = null;

    public void addAgent(int id, String name) {
        Agent newAgent = new Agent(id, name);
        if (head == null) head = newAgent;
        else {
            Agent temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newAgent;
        }
    }

    public Agent findFreeAgent() {
        Agent temp = head;
        while (temp != null) {
            if (temp.isFree) return temp;
            temp = temp.next;
        }
        return null;
    }

    public Agent findAgentById(int id) {
        Agent temp = head;
        while (temp != null) {
            if (temp.id == id) return temp;
            temp = temp.next;
        }
        return null;
    }

    public void displayAgents() {
        System.out.println("\n--- AGENT LIST (Singly Linked List) ---");
        Agent temp = head;
        if (temp == null) System.out.println("No agents registered.");
        while (temp != null) {
            String status = temp.isFree ? "\u001B[32mFREE\u001B[0m" : "\u001B[31mBUSY (Handling #" + temp.currentCall.id + ")\u001B[0m";
            System.out.printf("[ID: %d] Name: %-10s | Status: %s\n", temp.id, temp.name, status);
            temp = temp.next;
        }
    }
}