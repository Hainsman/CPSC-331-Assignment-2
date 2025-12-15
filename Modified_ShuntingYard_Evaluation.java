package assignment2;
import java.util.Stack;

public class Modified_ShuntingYard_Evaluation {

	// Implement the steps of Modified Shunting Yard Algorithm here
	public static String convertToPostfix(String expression) {
		Stack<String> operatorStack = new Stack<>();
		StringBuilder postfix = new StringBuilder();
		String[] tokens = expression.split("(?<=[-+*/^()])|(?=[-+*/^()])");

		for (String token : tokens) {
			if (isOperand(token)) {
				postfix.append(token).append(' ');
			} else if (token.equals("(")) {
				operatorStack.push(token);
			} else if (token.equals(")")) {
				while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
					postfix.append(operatorStack.pop()).append(' ');
				}
				operatorStack.pop(); // Remove "(" from stack
			} else {
				while (!operatorStack.isEmpty() && hasHigherPrecedence(operatorStack.peek(), token)) {
					postfix.append(operatorStack.pop()).append(' ');
				}
				operatorStack.push(token);
			}
		}

		while (!operatorStack.isEmpty()) {
			postfix.append(operatorStack.pop()).append(' ');
		}

		return postfix.toString().trim();
	}

	// isOperand checks if the string passed is an operand
	private static boolean isOperand(String token) {
		return token.matches("\\d+"); // Matches a sequence of digits (an operand)
	}

	// hasHigherPrecedence checks which operator has higher precedence
	private static boolean hasHigherPrecedence(String op1, String op2) {
		return getPrecedence(op1) >= getPrecedence(op2);
	}

	// getPrecedence is used to set up a precedence score to the operator passed
	private static int getPrecedence(String operator) {
		switch (operator) {
			case "+":
			case "-":
				return 1;
			case "*":
			case "/":
				return 2;
			case "^":
				return 3;
			default:
				return -1;
		}
	}

	// evaluatePostfix takes the postfix expression to evaluate the result
	public static double evaluatePostfix(String expression) {
		Stack<Double> operandStack = new Stack<>();
		String[] tokens = expression.split(" ");

		for (String token : tokens) {
			if (isOperand(token)) {
				operandStack.push(Double.parseDouble(token));
			} else {
				double operand2 = operandStack.pop();
				double operand1 = operandStack.pop();
				double result = performOperation(operand1, operand2, token);
				operandStack.push(result);
			}
		}

		return operandStack.pop();
	}

	// performOperation is used for actual operation to perform,
	// such as addition, subtraction, multiplication, exponentiation etc.
	// based on the operator
	private static double performOperation(double operand1, double operand2, String operator) {
		switch (operator) {
			case "+":
				return operand1 + operand2;
			case "-":
				return operand1 - operand2;
			case "*":
				return operand1 * operand2;
			case "/":
				return operand1 / operand2;
			case "^":
				return Math.pow(operand1, operand2);
			default:
				throw new IllegalArgumentException("Invalid operator: " + operator);
		}
	}

	public static void main(String[] args) {
		String expression1 = "2+3*1";
		String expression2 = "3*2^4-7";

		String postfix1 = convertToPostfix(expression1);
		String postfix2 = convertToPostfix(expression2);

		System.out.println(expression1 + " -> Postfix: " + postfix1 + ", Evaluation: " + evaluatePostfix(postfix1));
		System.out.println(expression2 + " -> Postfix: " + postfix2 + ", Evaluation: " + evaluatePostfix(postfix2));
	}
}