package Package1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ServiceTest {

    @Test
    void gerNameTest(){
        Service service = new Service();
        String result = service.getName(-1);


        Assertions.assertEquals("a", result);
    }

}
