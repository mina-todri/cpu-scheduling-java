import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Current Directory: " + System.getProperty("user.dir"));
        System.out.print("Enter JSON filename: ");
        String filename = console.nextLine().trim();

        try {
            String fullContent = new String(Files.readAllBytes(Paths.get(filename)));

            boolean isAG = !fullContent.contains("\"rrQuantum\"");
            String processesJson = extractProcessesArray(fullContent);

            if (isAG) {
                List<AGProcess> agProcesses = parseAGProcesses(processesJson);
                System.out.println("\n================ AG Scheduler ================");
                new AGScheduler().run(agProcesses);

            } else {
                int rrQuantum = extractInt(fullContent, "rrQuantum");
                int contextSwitch = extractInt(fullContent, "contextSwitch");
                int agingInterval = extractInt(fullContent, "agingInterval");

                List<ProcessWithPriority> processList = parseRegularProcesses(processesJson);
                int n = processList.size();

                int[] burst = new int[n];
                int[] arrival = new int[n];
                int[] priorities = new int[n];
                String[] names = new String[n];

                for (int i = 0; i < n; i++) {
                    ProcessWithPriority pwp = processList.get(i);
                    burst[i] = pwp.process.burstTime;
                    arrival[i] = pwp.process.arrivalTime;
                    priorities[i] = pwp.priority;
                    names[i] = pwp.process.name;
                }

                System.out.println("\n================ Round Robin ================");
                List<Process> rrList = new ArrayList<>();
                for (ProcessWithPriority pwp : processList) {
                    rrList.add(new Process(pwp.process.name, pwp.process.arrivalTime, pwp.process.burstTime));
                }
                RoundRobinScheduler.run(rrList, rrQuantum, contextSwitch);

                System.out.println("\n================ SJF ================");
                SJF.sjf(
                        burst.clone(),
                        arrival.clone(),
                        names.clone(),
                        n,
                        contextSwitch);

                System.out.println("\n================ Priority ================");
                priority.priority(
                        burst.clone(),
                        arrival.clone(),
                        priorities.clone(),
                        names.clone(),
                        n,
                        contextSwitch,
                        agingInterval);
            }

        } catch (IOException e) {
            System.err.println("Error: File not found!");
        }

        console.close();
    }

    // Helper class to hold Process + priority together
    static class ProcessWithPriority {
        Process process;
        int priority;

        ProcessWithPriority(Process process, int priority) {
            this.process = process;
            this.priority = priority;
        }
    }

    private static String extractProcessesArray(String json) {
        Pattern p = Pattern.compile("\"processes\"\\s*:\\s*\\[(.*?)]", Pattern.DOTALL);
        Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        return "";
    }

    // Parse for AG tests (includes quantum)
    private static List<AGProcess> parseAGProcesses(String json) {
        List<AGProcess> list = new ArrayList<>();

        Pattern p = Pattern.compile("\\{[^}]+\\}");
        Matcher m = p.matcher(json);

        while (m.find()) {
            String block = m.group();

            String name = extractString(block, "name");
            int arrival = extractInt(block, "arrival");
            int burst = extractInt(block, "burst");
            int priority = extractInt(block, "priority");
            int quantum = extractInt(block, "quantum");

            list.add(new AGProcess(name, arrival, burst, priority, quantum));
        }
        return list;
    }

    // Parse for regular tests (no quantum) - using Process class
    private static List<ProcessWithPriority> parseRegularProcesses(String json) {
        List<ProcessWithPriority> list = new ArrayList<>();

        Pattern p = Pattern.compile("\\{[^}]+\\}");
        Matcher m = p.matcher(json);

        while (m.find()) {
            String block = m.group();

            String name = extractString(block, "name");
            int arrival = extractInt(block, "arrival");
            int burst = extractInt(block, "burst");
            int priority = extractInt(block, "priority");

            Process proc = new Process(name, arrival, burst);
            list.add(new ProcessWithPriority(proc, priority));
        }
        return list;
    }

    private static int extractInt(String text, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*(\\d+)");
        Matcher m = p.matcher(text);
        if (m.find()) {
            return Integer.parseInt(m.group(1));
        }
        return 0;
    }

    private static String extractString(String text, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]+)\"");
        Matcher m = p.matcher(text);
        if (m.find()) {
            return m.group(1);
        }
        return "";
    }
}