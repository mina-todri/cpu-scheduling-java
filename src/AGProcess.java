import java.util.ArrayList;
import java.util.List;

public class AGProcess {
    String name;
    int arrivalTime;
    int burstTime;
    int priority;
    int quantum;
    int remainingTime;

    int completionTime;
    int turnaroundTime;
    int waitingTime;

    List<Integer> quantumHistory = new ArrayList<>();

    public AGProcess(String name, int arrivalTime, int burstTime, int priority, int quantum) {
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.quantum = quantum;
        this.remainingTime = burstTime;
        quantumHistory.add(quantum);
    }
}
