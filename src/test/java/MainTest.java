import org.junit.Assert;
import org.junit.Test;

import org.example.Ageverify;
import static org.example.Ageverify.user_age;

public class MainTest {
    @Test
    public void ageCategoryTest(){
        Assert.assertEquals("Ребенок",user_age(10));
        Assert.assertEquals("Взрослый",user_age(20));
        Assert.assertEquals("Пенсионер",user_age(41));
        Assert.assertEquals("Ребенок",user_age(17));
        Assert.assertEquals("Взрослый",user_age(18));
        Assert.assertEquals("Пенсионер",user_age(40));
        Assert.assertEquals("Пенсионер",user_age(-40));
        Assert.assertEquals("Ребенок",user_age(-17));
    }
}
