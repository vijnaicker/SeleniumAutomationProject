import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
//import org.openqa.selenium.support.ui.Sleeper;

public class basicFormTest {

    WebDriver driver;

    @Test
    public void navigateToBasicForm () throws InterruptedException {

    driver = new ChromeDriver();
    driver.get("https://ndosisimplifiedautomation.vercel.app/");
    driver.manage().window().maximize();
    driver.findElement(By.xpath("/html/body/div/div/nav/div[1]/div[3]/button/span[2]")).click();
    driver.findElement(By.id("login-email")).sendKeys("vijnaicker@gmail.com");
    driver.findElement(By.id("login-password")).sendKeys("vtest@ntest2");
    driver.findElement(By.xpath("/html/body/div/div/main/section/div/button")).click();//SubmitLogin

    driver.findElement(By.xpath("/html/body/div/div/nav/div[1]/div[2]/div[1]/button/span[2]")).isDisplayed();

    driver.findElement(By.xpath("/html/body/div/div/nav/div[1]/div[2]/div[1]/button/span[2]")).click();
        Thread.sleep(5000);
    driver.findElement(By.xpath("/html/body/div/div/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).isDisplayed();
    driver.findElement(By.xpath("/html/body/div/div/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).click();
    driver.findElement(By.xpath("/html/body/div/div/main/section/div[2]/button[3]")).isDisplayed();
    driver.findElement(By.xpath("/html/body/div/div/main/section/div[2]/button[3]")).click();
    driver.findElement(By.xpath("/html/body/div/div/main/section/div[3]/div/div/h2")).isDisplayed();
    driver.findElement(By.xpath("/html/body/div/div/main/section/div[3]/div/details/summary")).click();

        Thread.sleep(5000);
    }

    @AfterTest
    public void closeBrowser(){
        driver.quit();
    }
}
