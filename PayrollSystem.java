import java.sql.*;

public class PayrollSystem {

    // Add Employee
    public void addEmployeee(Employeee emp) {
        try {
            Connection con = DBconnection.getConnection();
            String sql = "INSERT INTO employees(name, designation, basic_salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.name);
            ps.setString(2, emp.designation);
            ps.setDouble(3, emp.basicSalary);
            ps.executeUpdate();
            System.out.println("Employee Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Salary
    public void updateSalary(int empId, double salary) {
        try {
            Connection con = DBconnection.getConnection();
            String sql = "UPDATE employees SET basic_salary=? WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, salary);
            ps.setInt(2, empId);
            ps.executeUpdate();
            System.out.println("Salary Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Process Payroll
    public void processPayroll(int empId, double hra, double da, double tax, double bonus) {
        try {
            Connection con = DBconnection.getConnection();

            String query = "SELECT basic_salary FROM employees WHERE emp_id=?";
            PreparedStatement ps1 = con.prepareStatement(query);
            ps1.setInt(1, empId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                double basic = rs.getDouble("basic_salary");
                double netSalary = basic + hra + da + bonus - tax;

                String insert = "INSERT INTO payroll(emp_id,hra,da,tax,bonus,net_salary) VALUES(?,?,?,?,?,?)";
                PreparedStatement ps2 = con.prepareStatement(insert);
                ps2.setInt(1, empId);
                ps2.setDouble(2, hra);
                ps2.setDouble(3, da);
                ps2.setDouble(4, tax);
                ps2.setDouble(5, bonus);
                ps2.setDouble(6, netSalary);
                ps2.executeUpdate();

                System.out.println("Payroll Processed. Net Salary: " + netSalary);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Generate Payslip
    public void generatePayslip(int empId) {
        try {
            Connection con = DBconnection.getConnection();

            String sql = "SELECT e.name, e.designation, e.basic_salary, p.* " +
                         "FROM employees e JOIN payroll p ON e.emp_id = p.emp_id WHERE e.emp_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("\n--- PAYSLIP ---");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Basic: " + rs.getDouble("basic_salary"));
                System.out.println("HRA: " + rs.getDouble("hra"));
                System.out.println("DA: " + rs.getDouble("da"));
                System.out.println("Bonus: " + rs.getDouble("bonus"));
                System.out.println("Tax: " + rs.getDouble("tax"));
                System.out.println("Net Salary: " + rs.getDouble("net_salary"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}