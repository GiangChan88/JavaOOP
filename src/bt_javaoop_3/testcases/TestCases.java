package bt_javaoop_3.testcases;

import bt_javaoop_3.common.BaseTest;

public class TestCases extends BaseTest {
    //- Tại package "testcases" :
// + Tạo class "TestCases" để viết 2 TC: Login và Add Category từ https://cms.anhtester.com/login
//    Yêu cầu:
//	- 2 hàm TC từ class TestCases sẽ kế thừa lại class BaseTest và mỗi TC phải có thông tin createDriver và closeDriver
//	- Hàm TC tự viết các step theo ý mình tự nghiên cứu không cần hỏi lại. Dạng step in ra System.out.println("step...")
//    Note:	+ Hàm xây dựng và hàm get/set tương ứng để giải quyết bài toán theo yêu cầu (nếu có)

    private String url;
    private String email;
    private String password;

    public String getUrl() {
        return url;
    }

    public void setUrl() {
        this.url = "https://crm.anhtester.com/admin/authentication";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail() {
        this.email = "admin@example.com";
    }

    public String getPassword() {
        return password;
    }

    public void setPassword() {
        this.password = "123456";
    }

    public void setData() {
        setUrl();
        setEmail();
        setPassword();
    }

    public void TC_Login() {
        createDriver();
        System.out.println("Truy cập vào URL: " + getUrl());
        System.out.println("Verify URL hiển thị đúng: 'https://crm.anhtester.com/admin/authentication'");
        System.out.println("Verify header đã hiển thị đúng: 'Login'");
        System.out.println("Nhập email: " + getEmail());
        System.out.println("Nhập mật khẩu: " + getPassword());
        System.out.println("Click button Login");
        System.out.println("Verify đã đăng nhập thành công và hiển thị màn hình Dashboard");
        closeDriver();
    }

    public void TC_AddCategory() {
        createDriver();
        System.out.println("Truy cập vào URL: " + getUrl());
        System.out.println("Verify URL hiển thị đúng: 'https://crm.anhtester.com/admin/authentication'");
        System.out.println("Verify header đã hiển thị đúng: 'Login'");
        System.out.println("Nhập email: " + getEmail());
        System.out.println("Nhập mật khẩu: " + getPassword());
        System.out.println("Click button Login");
        System.out.println("Verify đã đăng nhập thành công và header Dashboard hiển thị");
        System.out.println("Chọn menu Customers");
        System.out.println("Verify header hiển thị đúng: 'Customers Summary'");
        System.out.println("Nhấn button New Customer");
        System.out.println("Verify tab title đã hiển thị đúng: 'Customer Details'");
        System.out.println("Nhập dữ liệu đầy đủ các trường");
        System.out.println("Click button Save");
        System.out.println("Verify đã thêm mới customer thành công: 'Customer added successfully'");
        System.out.println("Verify trong danh sách Customers Summary hiển thị Customer vừa thêm mới");
        closeDriver();
    }

    public static void main(String[] args) {
        TestCases tc = new TestCases();
        tc.setData();
        tc.TC_Login();
        System.out.println("==================================================================");
        tc.TC_AddCategory();
    }

}
