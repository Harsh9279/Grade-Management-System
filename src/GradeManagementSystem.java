import java.util.*;

public class GradeManagementSystem {
    static String[] names = new String[100];
    static double[][] marks = new double[100][5];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            System.out.println("\n1.Add 2.View 3.Average 4.Topper 5.Search 6.Report 7.Exit");
            int ch = sc.nextInt();
            sc.nextLine();
            switch(ch){
                case 1: add(); break;
                case 2: view(); break;
                case 3: avg(); break;
                case 4: top(); break;
                case 5: search(); break;
                case 6: report(); break;
                case 7: return;
            }
        }
    }

    static void add(){
        System.out.print("Name: ");
        names[count] = sc.nextLine();
        for(int i=0;i<5;i++){
            double m;
            while(true){
                System.out.print("Mark "+(i+1)+": ");
                m = sc.nextDouble();
                if(m>=0 && m<=100) break;
                System.out.println("Invalid! Enter 0-100");
            }
            marks[count][i]=m;
        }
        sc.nextLine();
        count++;
    }

    static void view(){
        for(int i=0;i<count;i++){
            double a = getAvg(i);
            System.out.print(names[i]+" (Grade "+grade(a)+"): ");
            for(int j=0;j<5;j++) System.out.print(marks[i][j]+" ");
            System.out.println(" Avg:"+a);
        }
    }

    static double getAvg(int i){
        double s=0;
        for(int j=0;j<5;j++) s+=marks[i][j];
        return s/5;
    }

    static void avg(){
        for(int i=0;i<count;i++){
            double a=getAvg(i);
            System.out.println(names[i]+" Avg:"+a+" Grade:"+grade(a));
        }
    }

    static String grade(double a){
        if(a>=90) return "A";
        else if(a>=80) return "B";
        else if(a>=70) return "C";
        else if(a>=60) return "D";
        else return "F";
    }

    static void top(){
        double max=0; int idx=0;
        for(int i=0;i<count;i++){
            double a=getAvg(i);
            if(a>max){max=a; idx=i;}
        }
        System.out.println("Topper: "+names[idx]+" Avg:"+max);
    }

    static void search(){
        System.out.print("Enter name: ");
        String n = sc.nextLine();
        for(int i=0;i<count;i++){
            if(names[i].equalsIgnoreCase(n)){
                double a=getAvg(i);
                System.out.println("Found: "+names[i]+" Avg:"+a+" Grade:"+grade(a));
                return;
            }
        }
        System.out.println("Not found");
    }

    static void report(){
        if(count==0){ System.out.println("No data"); return;}

        double[] subAvg = new double[5];
        int[] gradeCount = new int[5]; 

        for(int i=0;i<count;i++){
            double a=getAvg(i);
            String g=grade(a);

            if(g.equals("A")) gradeCount[0]++;
            else if(g.equals("B")) gradeCount[1]++;
            else if(g.equals("C")) gradeCount[2]++;
            else if(g.equals("D")) gradeCount[3]++;
            else gradeCount[4]++;

            for(int j=0;j<5;j++){
                subAvg[j]+=marks[i][j];
            }
        }

        System.out.println("\n--- REPORT ---");
        System.out.println("Total Students: "+count);

        for(int j=0;j<5;j++){
            System.out.println("Subject "+(j+1)+" Avg: "+(subAvg[j]/count));
        }

        System.out.println("Grade Distribution:");
        System.out.println("A:"+gradeCount[0]+" B:"+gradeCount[1]+" C:"+gradeCount[2]+" D:"+gradeCount[3]+" F:"+gradeCount[4]);
    }
}
