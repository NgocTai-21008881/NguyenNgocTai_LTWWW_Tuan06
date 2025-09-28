import DJEXample.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        // Tạo ApplicationContext từ beans.xml
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Lấy bean Employee
        Employee employee = (Employee) context.getBean("employee");

        // In thông tin nhân viên và địa chỉ
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getName());
        System.out.println("Employee Address: " + employee.getAddress().getCity() + ", "
                + employee.getAddress().getState() + ", " + employee.getAddress().getCountry());
    }
}
