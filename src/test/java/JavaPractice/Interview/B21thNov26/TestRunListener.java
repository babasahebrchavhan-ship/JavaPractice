package JavaPractice.Interview.B21thNov26;

import org.testng.IExecutionListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class TestRunListener implements IExecutionListener, ITestListener {
    private final AtomicInteger testNumber = new AtomicInteger();
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onExecutionStart() {
        System.out.println("Starting B21thNov26 test program");
    }


    @Override
    public void onTestStart(ITestResult result) {
        int number = testNumber.incrementAndGet();
        String testName = result.getTestClass().getName() + "." + result.getMethod().getMethodName();
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        System.out.println("Test #" + number + " [" + timestamp + "]: " + testName);
        System.out.println("Hello Babasaheb I am here");
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Passed: " + result.getName());
    }
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Failed: " + result.getName());
    }

}
