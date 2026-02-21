import java.util.Scanner;
public class rollno {
    public static void main (String[]args){
Scanner sc =new Scanner(System.in);
System.out.println("enter name");
String name = sc.nextLine();
System.out.println("name department name");
String name2 = sc.nextLine();
System.out.println("total quantity of students");
int student =sc.nextInt();
System.out.println("University: " + name);
System.out.println("Department: " + name2);
System.out.println("Roll no  of Students:");
for(int i=1; i<=student; i++){
System.out.println( "25CS0"+i);
}
sc.close();
}
}