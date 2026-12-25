import java.util.ArrayList;
import java.util.Arrays;

public class priority {
   
  
    public static void priority(int[] burst_time, int[] arrivalTime, int[] priority,String[] name, int processes,int cs,int aginginterval){
        int time = 0;
        ArrayList<Integer> q1 = new ArrayList<>();
        int highpr=Integer.MAX_VALUE;
        int highprindex=0;
        int nextpr=Integer.MAX_VALUE;
        int nextprindex=0;
        int counter=0;
        int prev=-1;
        ArrayList<String> executionorder = new ArrayList<>();
        int []waitaging=new int[processes];
        int[] waitingTime = new int[processes];
        int[] turnaroundTime = new int[processes];
        int[] new_arrival=Arrays.copyOf(arrivalTime, arrivalTime.length);
        float averagewaiting=0;
        float averageturnaround=0;
        boolean csnow=false;
        boolean change=false;
         for (int i = 0; i < processes; i++) {
            waitingTime[i]=0;
            turnaroundTime[i]=burst_time[i];
        }
        for (int i = 0; i < processes; i++) {
            waitaging[i]=0;
        }
        while (true) {
            csnow=false;
            for (int i = 0; i < processes; i++) {
                if (arrivalTime[i] == time) {
                    q1.add(i);   
                }

            }

            if (!q1.isEmpty()) {
                for (int k = 0; k < q1.size(); k++) {
                            int pid = q1.get(k);
                            if(q1.get(k)!=highprindex&&arrivalTime[q1.get(k)]<time){
                            // waitaging[pid]++;
                            if(waitaging[q1.get(k)]!=0&&waitaging[q1.get(k)]%aginginterval==0){
                                priority[q1.get(k)]--;
                                if(priority[q1.get(k)]<1){
                                   priority[q1.get(k)] =1;
                                }
                             } 
                            }
                        }
                 highpr = Integer.MAX_VALUE;  
                 highprindex = -1;
                for (int i = 0; i < q1.size(); i++) {
                    if(priority[q1.get(i)]==highpr){
                        if(arrivalTime[q1.get(i)]<arrivalTime[highprindex]){
                            highpr=priority[q1.get(i)];
                            highprindex=i;
                        }
                    }
                    if(priority[q1.get(i)]<highpr){
                        highpr=priority[q1.get(i)];
                        highprindex=i;
                    }
                }


                  
                nextprindex=highprindex;
                if(prev!=-1&&prev!=q1.get(highprindex)){
                    csnow=true;
                    new_arrival[prev]=time;
                    for (int i = 0; i < cs; i++) {
                            time++;

                       

                        for (int k = 0; k < q1.size(); k++) {
                            int pid = q1.get(k);
                            
                            waitaging[pid]++;

                            if(waitaging[q1.get(k)]%aginginterval==0){
                                priority[q1.get(k)]--;
                                if(priority[q1.get(k)]<1){
                                   priority[q1.get(k)] =1;
                                }
                                
                             } 
                        } 

                          for (int j = 0; j < processes; j++) {
                                if (arrivalTime[j] == time) {
                                    q1.add(j);   
                                }
                        } 
                         nextpr = Integer.MAX_VALUE;  
                        nextprindex = -1;
                        for (int s = 0; s < q1.size(); s++) {
                    if(priority[q1.get(s)]==nextpr){
                        if(arrivalTime[q1.get(s)]<arrivalTime[nextprindex]){
                            nextpr=priority[q1.get(s)];
                            nextprindex=s;
                        }
                    }
                    if(priority[q1.get(s)]<nextpr){
                        nextpr=priority[q1.get(s)];
                        nextprindex=s;
                    }
                }
               
                    }

                    waitingTime[q1.get(highprindex)]+=time-new_arrival[q1.get(highprindex)];

                
                }
            

            if(highprindex==nextprindex){
 
                 for (int i = 0; i < q1.size(); i++) {
                  if (q1.get(i) != q1.get(highprindex)) {

                }
                }
                 time++;  
              burst_time[q1.get(highprindex)]--;
            }else{
                 for (int i = 0; i < q1.size(); i++) {
                  if (q1.get(i) != q1.get(nextprindex)) {
                }
                }
            }
            waitaging[q1.get(highprindex)]=0;
            if(prev!=q1.get(highprindex)){
                executionorder.add(name[q1.get(highprindex)]);
            }
            prev=q1.get(highprindex);
            

            for (int k = 0; k < q1.size(); k++) {
            int pid = q1.get(k);
            if(q1.get(k)!=q1.get(highprindex)&&arrivalTime[q1.get(k)]<time){
            waitaging[pid]++;
            }
        }
            if (burst_time[q1.get(highprindex)] == 0) {
                    q1.remove(highprindex);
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

