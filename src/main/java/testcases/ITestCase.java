package testcases;

public interface ITestCase {
    int sleepTime = 500;
    int verificationTime = 5000;
    void runTestCase() throws Exception;
}
