package old;

import java.util.Stack;

public class Print {

    public static void printJobs(String[] jobs) {
        Stack<String> stack = new Stack<>();

        for (String job : jobs) {
            stack.push(job);
        }

        while (!stack.isEmpty()) {
            System.out.println("Printing " + stack.pop());
        }
    }
}