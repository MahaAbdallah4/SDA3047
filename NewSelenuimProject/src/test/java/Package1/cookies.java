package Package1;

import Utilities.TestBase;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Cookie;

import java.util.Set;

public class cookies extends TestBase {

        /*
            Go to URL: https://kitchen.applitools.com/ingredients/cookie
            Get Cookie.
            Find the total number of cookies.
            Print all the cookies.
            Add Cookie.
            Edit Cookie.
            Delete Cookie.
            Delete All Cookies.
         */
        @Test
        public void cookiesTest() {

//        Go to URL: https://kitchen.applitools.com/ingredients/cookie
            driver.get("https://kitchen.applitools.com/ingredients/cookie");

//        Print all the cookies.
Set<Cookie> cookiesSet = driver.manage().getCookies();
cookiesSet.forEach(System.out::println);


//        Get Cookie.
Cookie firstCookie = driver.manage().getCookieNamed("protein");
System.out.println("first cookie "+firstCookie);


//        Find the total number of cookies.
int numOFcookies = cookiesSet.size();
System.out.println("numofcookies ="+ numOFcookies);


//        Add Cookie.
Cookie newCookie = new Cookie("sweet", "sugar");
driver.manage().addCookie(newCookie);
System.out.println("---------after new cookeus added--------");
driver.manage().getCookies().forEach(System.out::println);


//        Delete Cookie.
driver.manage().deleteCookie(newCookie);
System.out.println("---------after new cookeus deleted--------");
driver.manage().getCookies().forEach(System.out::println);


driver.manage().deleteCookieNamed("vegetable");
  System.out.println("---------after veg deleted--------");
  driver.manage().getCookies().forEach(System.out::println);


//        Delete All Cookies.
driver.manage().deleteAllCookies();
System.out.println("---------after all cookies deleted--------");
driver.manage().getCookies().forEach(System.out::println);


        }

    }

