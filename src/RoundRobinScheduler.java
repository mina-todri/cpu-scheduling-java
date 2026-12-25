
import java.util.*;

public class RoundRobinScheduler {

    public static void run(List<Process> inputProcesses, int quantum, int contextSwitch) {
        System.out.println("Quantum: " + quantum + " | Context Switch: " + contextSwitch);

        List<Process> processes = new ArrayList<>();
        for (Process p : inputProcesses) {
            processes.add(new Process(p.name, p.arrivalTime, p.burstTime));
        }

        Queue<Process> readyQ = new LinkedList<>();
        List<String> executionLog = new ArrayList<>();

        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int currentTime = 0;
        int completedCount = 0;
        int n = processes.size();
        int idx = 0;

        Process currentP = null;

        while (completedCount < n) {

            while (idx < n && processes.get(idx).arrivalTime <= currentTime) {
                readyQ.add(processes.get(idx));
                idx++;
            }

            if (readyQ.isEmpty()) {
                if (idx < n) {
                    currentTime = processes.get(idx).arrivalTime;
                }
                continue;
            }

            currentP = readyQ.poll();
            executionLog.add(currentP.name);

            int timeSlice = Math.min(quantum, currentP.remainingTime);

            currentP.remainingTime -= timeSlice;
            currentTime += timeSlice;

            while (idx < n && processes.get(idx).arrivalTime <= currentTime) {
                readyQ.add(processes.get(idx));
                idx++;
            }

            if (currentP.remainingTime > 0) {
                readyQ.add(currentP);
                currentTime += contextSwitch;
            } else {
                currentP.completionTime = currentTime;
                currentP.turnaroundTime = currentP.completionTime - currentP.arrivalTime;
                currentP.waitingTime = currentP.turnaroundTime - currentP.burstTime;
                completedCount++;

                if (!readyQ.isEmpty()) {
                    currentTime += contextSwitch;
                }
            }
        }

        printMetrics(executionLog, processes);
    }

    private static void printMetrics(List<String> execOrder, List<Process> processes) {
        System.out.print("Execution Order: ");
        for (String s : execOrder) {
            System.out.print(s + " -> ");
        }
        double totalWait = 0;
        double totalTurnaround = 0;
        System.out.println("");
        for (Process p : processes) {
            System.out
                    .println(
                            "Process: " + p.name + ", Waiting: " + p.waitingTime + ", Turnaround: " + p.turnaroundTime);
            totalWait += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
        }

        System.out.println("Avg Waiting Time: " + (totalWait / processes.size()));
        System.out.println("Avg Turnaround Time: " + (totalTurnaround / processes.size()));
    }
}