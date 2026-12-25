
import java.util.*;

public class AGScheduler {

    public void run(List<AGProcess> processes) {
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));

        Queue<AGProcess> readyQ = new LinkedList<>();
        List<AGProcess> completedList = new ArrayList<>();
        List<String> ganttChart = new ArrayList<>();

        int timer = 0;
        AGProcess currProc = null;
        int usedQuantum = 0;

        int arrivalIdx = 0;

        while (completedList.size() < processes.size()) {

            while (arrivalIdx < processes.size() && processes.get(arrivalIdx).arrivalTime <= timer) {
                AGProcess p = processes.get(arrivalIdx);
                readyQ.add(p);
                arrivalIdx++;
            }

            if (currProc == null && !readyQ.isEmpty()) {
                currProc = readyQ.poll();
                usedQuantum = 0;
            }

            if (currProc != null) {
                if (ganttChart.isEmpty() || !ganttChart.get(ganttChart.size() - 1).equals(currProc.name)) {
                    ganttChart.add(currProc.name);
                }
            }

            if (currProc != null) {
                int q = currProc.quantum;

                int q25 = (int) Math.ceil(q * 0.25);

                boolean switched = false;

                if (usedQuantum == q25) {
                    AGProcess highPriorityProc = null;

                    for (AGProcess p : readyQ) {
                        if (highPriorityProc == null || p.priority < highPriorityProc.priority) {
                            highPriorityProc = p;
                        }
                    }

                    if (highPriorityProc != null && highPriorityProc.priority < currProc.priority) {
                        int remainingQ = q - usedQuantum;
                        currProc.quantum += (int) Math.ceil(remainingQ / 2.0);
                        currProc.quantumHistory.add(currProc.quantum);

                        readyQ.add(currProc);
                        currProc = highPriorityProc;
                        readyQ.remove(highPriorityProc);

                        usedQuantum = 0;
                        switched = true;
                        ganttChart.add(currProc.name);
                    }
                }

                if (usedQuantum >= (q25 + q25) && !switched) {
                    AGProcess shortJob = null;

                    for (AGProcess p : readyQ) {
                        if (shortJob == null || p.remainingTime < shortJob.remainingTime) {
                            shortJob = p;
                        }
                    }

                    if (shortJob != null && shortJob.remainingTime < currProc.remainingTime) {
                        int remainingQ = q - usedQuantum;
                        currProc.quantum += remainingQ;
                        currProc.quantumHistory.add(currProc.quantum);

                        readyQ.add(currProc);
                        currProc = shortJob;
                        readyQ.remove(shortJob);

                        usedQuantum = 0;
                        ganttChart.add(currProc.name);
                    }
                }
            }

            if (currProc != null) {
                currProc.remainingTime--;
                usedQuantum++;

                if (currProc.remainingTime == 0) {
                    currProc.completionTime = timer + 1;
                    currProc.turnaroundTime = currProc.completionTime - currProc.arrivalTime;
                    currProc.waitingTime = currProc.turnaroundTime - currProc.burstTime;

                    currProc.quantum = 0;
                    currProc.quantumHistory.add(0);

                    completedList.add(currProc);
                    currProc = null;
                    usedQuantum = 0;
                } else if (usedQuantum == currProc.quantum) {
                    currProc.quantum += 2;
                    currProc.quantumHistory.add(currProc.quantum);
                    readyQ.add(currProc);

                    currProc = null;
                    usedQuantum = 0;
                }
            }
            timer++;
        }

        printResults(ganttChart, completedList);
    }

    private void printResults(List<String> order, List<AGProcess> list) {
        System.out.println("\nExecution Order: " + String.join(" -> ", order));

        double totalWait = 0, totalTurnaround = 0;

        list.sort(Comparator.comparing(p -> p.name));

        for (AGProcess p : list) {
            System.out.println("Process: " + p.name + ", Wait: " + p.waitingTime + ", Turnaround: " +
                    p.turnaroundTime + ", Quantum History " + p.quantumHistory);
            totalWait += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
        }

        System.out.println("Avg Waiting Time: " + (totalWait / list.size()));
        System.out.println("Avg Turnaround Time: " + (totalTurnaround / list.size()));
    }
}