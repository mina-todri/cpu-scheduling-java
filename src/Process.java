
public class Process {
    String name;
    int arrivalTime;
    int burstTime;
    int remainingTime;

    int waitingTime;
    int turnaroundTime;
    int completionTime;

    public Process(String name, int arrivalTime, int burstTime) {
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
    }

    public Process(Process p) {
        name = p.name;
        arrivalTime = p.arrivalTime;
        burstTime = p.burstTime;
        remainingTime = p.remainingTime;
        waitingTime = p.waitingTime;
        turnaroundTime = p.turnaroundTime;
        completionTime = p.completionTime;

    }
}
