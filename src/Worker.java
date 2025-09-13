public class Worker extends Person {

    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate() {
        return hourlyPayRate;
    }

    public void setHourlyPayRate(double hourlyPayRate) {
        this.hourlyPayRate = hourlyPayRate;
    }


    public double calculateWeeklyPay(double hoursWorked) {
        double totalPay;
        if (hoursWorked <= 40) {
            totalPay = hourlyPayRate * hoursWorked;
        } else {
            double regularPay = 40 * hourlyPayRate;
            double overtimeHours = hoursWorked - 40;
            double overtimeRate =  hourlyPayRate * 1.5;
            double overtimePay = overtimeHours * overtimeRate;
            totalPay = regularPay + overtimePay;
        } return totalPay;
    }

    public void displayWeeklyPay(double hoursWorked) {
        System.out.println("Weekly Pay for: " + getFullName());
        if (hoursWorked <= 40) {
            double regularPay = hourlyPayRate * hoursWorked;
            System.out.printf("Regular hours: %.2f | Pay: $%.2f%n" , hoursWorked, regularPay);
            System.out.println("No overtime hours worked.");
            System.out.printf("Total Pay: $%.2f%n" , regularPay);
        }
    }
    @Override
    public String toCSV() {
        return super.toCSV() + ", " + hourlyPayRate;
    }









}
