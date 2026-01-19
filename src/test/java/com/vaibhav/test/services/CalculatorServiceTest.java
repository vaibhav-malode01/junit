package com.vaibhav.test.services;

import com.vaibhav.test.services.CalculatorService;
import org.junit.*;

import java.util.Date;

import static org.junit.Assert.*;

public class CalculatorServiceTest {

    @BeforeClass
    public static void init() {
        System.out.println("Executirngg before everything"+ new Date());
    }


    int counter = 0;

    @Before
    public void executeBeforeEveryTestCase() {
        counter = 0;
    }


    @Test(timeout = 1000)
    public void testAddTwoNumbers() {
        Thread.sleep(3000);
        int result = CalculatorService.addTwoNumbers(10, 20);
        Assert.assertEquals(30, result);
        System.out.println("extecuting testAddTwoNumbers");


        System.out.println(counter+"after addTwoNumbers");
    }


    @Test
    public void testSumAnyNumbers(){
        int result  = CalculatorService.sumAnyNumbers(2,4,8,7,9);
        int expected = 30;

        Assert.assertEquals(expected,result);
        System.out.println(counter +"counter");
    }


    @AfterClass
    public static void cleanup()  {
        System.out.println("After the executiiion of test or this class");
        System.out.println("Doing cleanup activities like resource closing etc etc");
    }
}

