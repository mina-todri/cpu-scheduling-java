import java.util.ArrayList;
import java.util.Arrays;

public class SJF {
   
    public static void sjf(int[] burst_time, int[] arrivalTime, String[] name, int processes,int cs) {
        int time = 0;
        ArrayList<Integer> q1 = new ArrayList<>();
        int shortest=Integer.MAX_VALUE;
        int shortestindex=0;
        int counter=0;
        int prev=-1;
        int[] waitingTime = new int[processes];
        int[] turnaroundTime = new int[processes];
        float averagewaiting=0;
        float averageturnaround=0;
        ArrayList<String> executionorder = new ArrayList<>();

        for (int i = 0; i < processes; i++) {
            waitingTime[i]=0;
            turnaroundTime[i]=burst_time[i];
        }
        while (true) {
            for (int i = 0; i < processes; i++) {
                if (arrivalTime[i] == time) {
                    q1.add(i);   
                }

            }

            if (!q1.isEmpty()) {
                 shortest = Integer.MAX_VALUE;  
                 shortestindex = -1;
                for (int i = 0; i < q1.size(); i++) {
                    if(burst_time[q1.get(i)]<shortest){
                        shortest=burst_time[q1.get(i)];
                        shortestindex=i;
                    }
                }
               
                for (int i = 0; i < q1.size(); i++) {
                        if (q1.get(i) != q1.get(shortestindex)) {
                             waitingTime[q1.get(i)]++;
                        }
                }

                burst_time[q1.get(shortestindex)]--;
                if(prev!=-1&&prev!=q1.get(shortestindex)){
                    for (int i = 0; i < cs; i++) {
                         time++;
                         for (int j = 0; j < processes; j++) {
                                if (arrivalTime[j] == time) {
                                    q1.add(j);   
                                }
                        }
                        

                        for (int k = 0; k < q1.size(); k++) {
                            int pid = q1.get(k);
                            waitingTime[pid]++; 
                        }


                         
                    }
                }
                 if(prev!=q1.get(shortestindex)){
                executionorder.add(name[q1.get(shortestindex)]);
                }
                prev=q1.get(shortestindex);
                time++;
            
            if (burst_time[q1.get(shortestindex)] == 0) {
                    q1.remove(shortestindex);
            }
        }
            for (int i = 0; i < processes; i++) {
                if(burst_time[i]!=0){
                    counter++;
                }
            }
            if(counter==0){
                System.err.println(executionorder);
                for (int i = 0; i < processes; i++) {
                    System.err.println(name[i]+"waiting time: "+waitingTime[i]);
                    averagewaiting+=waitingTime[i];
                    turnaroundTime[i]+=waitingTime[i];
                    averageturnaround+=turnaroundTime[i];
                }
                for (int i = 0; i < processes; i++) {
                    System.err.println(name[i]+"turnaround time: "+turnaroundTime[i]);
                }
                
                averagewaiting=averagewaiting/processes;
                averageturnaround=averageturnaround/processes;
                
                System.err.println("average waiting time: "+averagewaiting);
                System.err.println("average turnaround time: "+averageturnaround);
                return;
            }
            else{
                counter=0;
            }
            
        }
    }
    
}