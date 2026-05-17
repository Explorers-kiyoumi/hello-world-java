import java.util.InputMismatchException;
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("科学计算器启动");
        System.out.println("输入数字对应操作，输入 0 退出。");

        while (true) {
            printMenu();
            System.out.print("请选择操作: ");
            int option;
            try {
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.println("无效输入，请输入数字。");
                continue;
            }

            if (option == 0) {
                System.out.println("退出计算器。再见！");
                break;
            }

            try {
                performOperation(option, scanner);
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.println("无效输入，请输入正确的数字。");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("---------------------------");
        System.out.println("0 退出");
        System.out.println("1 加法 (a + b)");
        System.out.println("2 减法 (a - b)");
        System.out.println("3 乘法 (a * b)");
        System.out.println("4 除法 (a / b)");
        System.out.println("5 幂运算 (a ^ b)");
        System.out.println("6 平方根 (sqrt a)");
        System.out.println("7 正弦 (sin a)");
        System.out.println("8 余弦 (cos a)");
        System.out.println("9 正切 (tan a)");
        System.out.println("10 对数 (log10 a)");
        System.out.println("11 自然对数 (ln a)");
        System.out.println("12 指数 (e^a)");
        System.out.println("13 阶乘 (a!)");
        System.out.println("14 绝对值 (abs a)");
        System.out.println("15 求双目表达式结果 (支持 + - * / ^)");
    }

    private static void performOperation(int option, Scanner scanner) {
        double a;
        double b;
        switch (option) {
            case 1:
                System.out.print("输入第一个数字: ");
                a = scanner.nextDouble();
                System.out.print("输入第二个数字: ");
                b = scanner.nextDouble();
                System.out.println("结果: " + (a + b));
                break;
            case 2:
                System.out.print("输入第一个数字: ");
                a = scanner.nextDouble();
                System.out.print("输入第二个数字: ");
                b = scanner.nextDouble();
                System.out.println("结果: " + (a - b));
                break;
            case 3:
                System.out.print("输入第一个数字: ");
                a = scanner.nextDouble();
                System.out.print("输入第二个数字: ");
                b = scanner.nextDouble();
                System.out.println("结果: " + (a * b));
                break;
            case 4:
                System.out.print("输入被除数: ");
                a = scanner.nextDouble();
                System.out.print("输入除数: ");
                b = scanner.nextDouble();
                if (b == 0) {
                    System.out.println("错误：除数不能为零。");
                } else {
                    System.out.println("结果: " + (a / b));
                }
                break;
            case 5:
                System.out.print("输入底数 a: ");
                a = scanner.nextDouble();
                System.out.print("输入指数 b: ");
                b = scanner.nextDouble();
                System.out.println("结果: " + Math.pow(a, b));
                break;
            case 6:
                System.out.print("输入数字 a: ");
                a = scanner.nextDouble();
                if (a < 0) {
                    System.out.println("错误：平方根输入不能为负数。");
                } else {
                    System.out.println("结果: " + Math.sqrt(a));
                }
                break;
            case 7:
                System.out.print("输入角度 a (度): ");
                a = scanner.nextDouble();
                System.out.println("结果: " + Math.sin(Math.toRadians(a)));
                break;
            case 8:
                System.out.print("输入角度 a (度): ");
                a = scanner.nextDouble();
                System.out.println("结果: " + Math.cos(Math.toRadians(a)));
                break;
            case 9:
                System.out.print("输入角度 a (度): ");
                a = scanner.nextDouble();
                System.out.println("结果: " + Math.tan(Math.toRadians(a)));
                break;
            case 10:
                System.out.print("输入数字 a: ");
                a = scanner.nextDouble();
                if (a <= 0) {
                    System.out.println("错误：对数输入必须大于0。");
                } else {
                    System.out.println("结果: " + Math.log10(a));
                }
                break;
            case 11:
                System.out.print("输入数字 a: ");
                a = scanner.nextDouble();
                if (a <= 0) {
                    System.out.println("错误：自然对数输入必须大于0。");
                } else {
                    System.out.println("结果: " + Math.log(a));
                }
                break;
            case 12:
                System.out.print("输入数字 a: ");
                a = scanner.nextDouble();
                System.out.println("结果: " + Math.exp(a));
                break;
            case 13:
                System.out.print("输入非负整数 a: ");
                int n = scanner.nextInt();
                if (n < 0) {
                    System.out.println("错误：阶乘只支持非负整数。");
                } else {
                    System.out.println("结果: " + factorial(n));
                }
                break;
            case 14:
                System.out.print("输入数字 a: ");
                a = scanner.nextDouble();
                System.out.println("结果: " + Math.abs(a));
                break;
            case 15:
                evaluateExpression(scanner);
                break;
            default:
                System.out.println("无效选项，请重新选择。");
                break;
        }
    }

    private static void evaluateExpression(Scanner scanner) {
        System.out.print("输入表达式，例如 2 + 3 或 4 ^ 2: ");
        double a = scanner.nextDouble();
        String op = scanner.next();
        double b = scanner.nextDouble();

        switch (op) {
            case "+":
                System.out.println("结果: " + (a + b));
                break;
            case "-":
                System.out.println("结果: " + (a - b));
                break;
            case "*":
                System.out.println("结果: " + (a * b));
                break;
            case "/":
                if (b == 0) {
                    System.out.println("错误：除数不能为零。");
                } else {
                    System.out.println("结果: " + (a / b));
                }
                break;
            case "^":
                System.out.println("结果: " + Math.pow(a, b));
                break;
            default:
                System.out.println("不支持的运算符: " + op);
        }
    }

    private static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
            if (result < 0) {
                return Long.MAX_VALUE;
            }
        }
        return result;
    }
}
