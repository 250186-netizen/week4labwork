public class StepCounterTest {
    public static void main(String[] args) {


        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        userA.walk(1000);
        userB.walk(500);

        System.out.println("User A steps: " + userA.getIndividualSteps());
        System.out.println("User B steps: " + userB.getIndividualSteps());

        System.out.println("Global steps: " + StepCounter.totalStepsAllUsers);
    }
}