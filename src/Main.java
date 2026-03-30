import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        //tôi muốn viết hàm để nhập vào n
        System.out.println("Nhập vào số lượng nhân viên:");
        Scanner sc= new Scanner(System.in);

        int n = sc.nextInt();
        List<Employee> employees = new ArrayList<>();
        for(int i =1;i<=n;i++){
            System.out.println("Nhập vào thông tin nhân viên thứ:"+i);
            employees.add(new Employee(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextInt()));
        }
        employees.forEach(employee -> employee.display());

        System.out.println("Thông tin nhân viên đã nhập tổng cộng là:"+n);
    }
}