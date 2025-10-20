package bt_javaoop_2.company;

import bt_javaoop_2.person.Person;

public class Company {
    public static void main(String[] args) {
        Person person = new Person("GiangNguyen", 21, "Nữ", "8 Phạm Hùng", "0369584462");
        System.out.println("Name: "+ person.getName());
        System.out.println("Age: " +  person.getAge());
        System.out.println("Gender: " + person.getGender());
    }
}
