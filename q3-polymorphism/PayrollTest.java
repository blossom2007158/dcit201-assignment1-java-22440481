// Name: Iibimiteeny Blossom Aliodi | Student ID: 22440481 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Efua Darko", "C003", 2000, 30000, 0.05),
            new Intern("Kwame Ofori", "I004")
        };

        for (Employee e : staff) System.out.println(e);

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) System.out.println(Payroll.describe(e));
    }
}