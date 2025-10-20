package bt_javaoop_2.person;

public class Person {
//    - Tại package "person" :
//         + Tạo class "Person" với các thông tin: name, age, gender, address, phone
//	       + Hàm xây dựng và hàm get tương ứng để giải quyết bài toán theo yêu cầu
//	       + Tạo class "Information" để gọi lại tất cả các thông tin từ class Person
//    - Tại package "company" :
//Yêu cầu: + Tạo class "Company" để gọi lại thông tin từ class Person: name, age, gender.
//         + Còn lại các thông tin khác không được hiển thị ra.

    private String name;
    private int age;
    private String gender;
    private String address;
    private String phone;

    public Person(String name, int age, String gender, String address, String phone) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public void showInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
    }
}
