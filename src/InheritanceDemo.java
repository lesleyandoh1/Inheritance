import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();


        workers.add(new Worker("Don", "Richardt", "000001", "Mr.", 1990, 23.00));
        workers.add(new Worker("Melissa", "Downey", "000002", "Mrs.", 1988, 24.50));
        workers.add(new Worker("Chris", "Jackson", "000003", "Mr.", 2000, 26.00));

        workers.add(new SalaryWorker("Michael", "Hardin", "100001", "Mr.", 2004, 80000.00));
        workers.add(new SalaryWorker("Mandy", "Happlestreet", "100002", "Mrs.", 2002, 110000.00));
        workers.add(new SalaryWorker("Diana", "Moust", "100003", "Mrs.", 2004, 95000.00));

        int[] weeklyHours = {40, 50, 40};

        for (int i = 0; i<weeklyHours.length; i++) {
            int hours = weeklyHours[i];
            System.out.println("======================================");
            System.out.printf("=== Week %d Payroll (%d hours) ===%n", i + 1, hours);
            System.out.println("======================================");
            System.out.printf("%-20s | %-15s%n", "Worker Name", "Weekly Pay");
            System.out.println("----------------------------------------------");

            for (Worker worker : workers) {
                double pay = worker.calculateWeeklyPay(hours);
                System.out.printf("%-20s | $%,-14.2f%n", worker.getFullName(), pay);
            }
            System.out.println();
        }
    }
}
