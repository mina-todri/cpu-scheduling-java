# CPU Scheduling Simulator

An academic team project that simulates adaptive-quantum scheduling, round robin, preemptive shortest-job-first and priority scheduling with aging. The Java command-line program reads an arrival workload from JSON and reports execution order, waiting time and turnaround time.

## Run

Use JDK 17 or later. From the repository root, run these commands in PowerShell:

```powershell
$sources = Get-ChildItem src -Filter *.java | ForEach-Object FullName
javac -d out $sources
'examples/AG_test1.json' | java -cp out Main
'examples/test_1.json' | java -cp out Main
```

The first file demonstrates adaptive-quantum scheduling. The second runs the three other schedulers. The examples contain simulated arrivals, burst lengths and priorities.
