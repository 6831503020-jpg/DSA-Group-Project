import java.util.*;

public class CallCenterConsole {
    public static final String RESET = "\u001B[0m", CYAN = "\u001B[36m", GREEN = "\u001B[32m", 
                               YELLOW = "\u001B[33m", RED = "\u001B[31m", PURPLE = "\u001B[35m", BOLD = "\u001B[1m";

    private static LinkedList<Call> callQueue = new LinkedList<>(); 
    private static Stack<Call> historyStack = new Stack<>();         
    private static AgentManager agentList = new AgentManager();
    private static Scanner sc = new Scanner(System.in);

   public static void clearScreen() {
    try {
        String os = System.getProperty("os.name").toLowerCase();
        
        if (os.contains("win")) {
            // Windows clear
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            // Linux (Codespaces), Mac, and Unix clear
            // This calls the actual 'clear' command in the Linux terminal
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        }
    } catch (Exception e) {
        // Ultimate fallback: scroll down 50 lines
        for (int i = 0; i < 50; i++) System.out.println();
    }

}

    public static void main(String[] args) {
        clearScreen();
        int choice = -1;
        while (choice != 0) {
            printDashboard();
            System.out.print(BOLD + "Select Option: " + RESET);
            try {
                choice = Integer.parseInt(sc.nextLine());
                clearScreen();
                switch (choice) {
                    case 1 -> registerAgent();
                    case 2 -> receiveCall();
                    case 3 -> assignCall();
                    case 4 -> resolveCall();
                    case 5 -> showHistory();
                    case 0 -> System.out.println(RED + "Exiting..." + RESET);
                    default -> System.out.println(RED + "Invalid choice!" + RESET);
                }
            } catch (Exception e) {
                System.out.println(RED + "Error: Enter a valid number." + RESET);
            }
        }
    }

    private static void printDashboard() {
        System.out.println("\n" + CYAN + "=".repeat(65) + RESET);
        System.out.println(CYAN + BOLD + "          CALL CENTER MANAGEMENT SYSTEM     " + RESET);
        System.out.println(CYAN + "=".repeat(65) + RESET);
        System.out.println(BOLD + "QUEUE: " + RESET + (callQueue.isEmpty() ? GREEN + "Empty" : YELLOW + callQueue.size() + " calls waiting") + RESET);
        System.out.println(CYAN + "-".repeat(65) + RESET);
        System.out.println(GREEN + " 1. Add Agent      " + YELLOW + " 2. Receive Call" + RESET);
        System.out.println(PURPLE + " 3. Assign Call    " + RED + " 4. Resolve Call" + RESET);
        System.out.println(BOLD + " 5. View History   " + RESET + " 0. Exit");
        System.out.println(CYAN + "-".repeat(65) + RESET);
    }

    private static void registerAgent() {
        try {
            System.out.print("Agent ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Agent Name: ");
            String name = sc.nextLine();
            agentList.addAgent(id, name);
            System.out.println(GREEN + "✔ Agent added." + RESET);
        } catch (Exception e) { System.out.println(RED + "Invalid ID." + RESET); }
    }

    private static void receiveCall() {
        System.out.print("Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Issue: ");
        String issue = sc.nextLine();
        Call newCall = new Call(name, issue, new Date().toString());
        callQueue.addLast(newCall);
        System.out.println(GREEN + "✔ Call #" + newCall.id + " added to Queue." + RESET);
    }

    private static void assignCall() {
        if (callQueue.isEmpty()) {
            System.out.println(RED + "⚠ Queue is empty." + RESET);
            return;
        }
        Agent freeAgent = agentList.findFreeAgent();
        if (freeAgent != null) {
            Call call = callQueue.removeFirst(); // Dequeue
            freeAgent.isFree = false;
            freeAgent.currentCall = call; // Agent is now holding the call
            System.out.println(PURPLE + ">>> Call #" + call.id + " assigned to " + freeAgent.name + "." + RESET);
        } else {
            System.out.println(RED + "⚠ No free agents available." + RESET);
        }
    }

    private static void resolveCall() {
        agentList.displayAgents();
        System.out.print("\nEnter Agent ID to resolve their call: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Agent agent = agentList.findAgentById(id);
            if (agent != null && !agent.isFree) {
                Call call = agent.currentCall;
                call.resolve(agent.name, new Date().toString());
                historyStack.push(call); // Push to History (LIFO)
                
                agent.isFree = true;
                agent.currentCall = null;
                System.out.println(GREEN + "✔ Call #" + call.id + " resolved. Agent " + agent.name + " is now FREE." + RESET);
            } else {
                System.out.println(RED + "⚠ Agent is already free or ID not found." + RESET);
            }
        } catch (Exception e) { System.out.println(RED + "Invalid ID." + RESET); }
    }

    private static void showHistory() {
        System.out.println(BOLD + "\n--- RESOLVED HISTORY ---" + RESET);
        if (historyStack.isEmpty()) System.out.println("No records.");
        else {
            for (int i = historyStack.size() - 1; i >= 0; i--) {
                System.out.println(CYAN + "→ " + RESET + historyStack.get(i));
            }
        }
    }
}