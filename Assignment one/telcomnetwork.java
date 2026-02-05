class TelecomNode {
    String name;
    double latency;
    int throughput;
    String events;

    public TelecomNode(String name, double latency, int throughput, String events) {
        this.name = name;
        this.latency = latency;
        this.throughput = throughput;
        this.events = events;
    }

    public void passMessage(TelecomNode target, String message) {
        double totalLatency = this.latency + target.latency;
        System.out.println("[SIGNAL] " + this.name + " -> " + target.name + 
                           " | Payload: " + message + " | Delay: " + totalLatency + "ms");
    }
}

public class TelecomSystem {
    public static void main(String[] args) {
        TelecomNode edge1 = new TelecomNode("Edge1", 12.0, 500, "RPCCall");
        TelecomNode core1 = new TelecomNode("Core1", 8.0, 1000, "Transaction Commit");
        edge1.passMessage(core1, "INIT_TRANSACTION_REQ");
    }
}