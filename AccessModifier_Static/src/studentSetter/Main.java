package studentSetter;

import student.Student;

public class Main {
    static void main(String[] args) {
        StudentSetter studentSetter1 = new StudentSetter();
        StudentSetter studentSetter2 = new StudentSetter();

        System.out.println("Tên của học sinh 1 là: " + studentSetter1.getName());
        studentSetter1.setName("Khanh");
        System.out.println("Tên của học sinh 1 sau khi thay đổi là: " + studentSetter1.getName());
    }
}
