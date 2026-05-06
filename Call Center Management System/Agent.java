public class Agent {
    int id;
    String name;
    boolean isFree;
    Call currentCall; // The call this agent is currently handling
    Agent next;

    public Agent(int id, String name) {
        this.id = id;
        this.name = name;
        this.isFree = true;
        this.next = null;
        this.currentCall = null;
    }
}