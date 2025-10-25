package bt_javaoop_3.common;

public class BaseTest {
    //	+ Tạo class "BaseTest" để tạo hàm createDriver và closeDriver
    //- Hàm createDriver hiển thị thông tin: Browser, Report, Headless
    //	- Hàm closeDriver hiển thị thông tin "Closed browser: " + browser và truyền Browser vào
    public void createDriver() {
        System.out.println("Browser: " + Constants.browser);
        System.out.println("Report: " + Constants.report);
        System.out.println("Headless: " + Constants.headless);
    }

    public void closeDriver() {
        if (Constants.browser != null) {
            System.out.println("Closed Browser: " + Constants.browser);
        } else {
            System.out.println("Browser not closed");
        }

    }

}
