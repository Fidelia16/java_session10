import java.util.Scanner;

public class inputData {
    public static String getString(Scanner scanner, String s) {
        String input = "";
        String inputRegex = "^[A-Za-zÀ-ỹ\\s]+$";
        do {
            System.out.println(s);
            input = scanner.nextLine();
            if (input.isEmpty()) {
                System.out.println("Vui long khong duoc de trong");
            } else if (!input.matches(inputRegex)) {
                System.out.println("Vui long nhap chu");
            } else break;

        } while (true);
        return input;
    }

    public static int getInt(Scanner scanner, String s) {
        String rs = "";
        do {
            System.out.println(s);
            rs = scanner.nextLine();
            try {
                if (rs.isEmpty()) {
                    System.out.println("Vui long khong duoc de trong");
                } else if (Integer.parseInt(rs) <= 0) {
                    System.out.println("Vui long nhap so nguyen lon hon 0");
                } else
                    break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen lon hon 0");
            } catch (Exception e) {
                System.out.println("Vui long nhap so nguyen lon hon 0");
            }
        } while (true);
        return Integer.parseInt(rs);
    }

    public static double getDouble(Scanner scanner, String s) {
        String rs = "";
        do {
            System.out.println(s);
            rs = scanner.nextLine();
            try {
                if (rs.isEmpty()) {
                    System.out.println("Vui long khong duoc de trong");
                } else if (Double.parseDouble(rs) < 0) {
                    System.out.println("Vui long nhap dung diem cua sinh vien");
                } else
                    break;
            } catch (Exception e) {
                System.out.println("Vui long nhap diem cua sinh vien");
            }
        } while (true);
        return Double.parseDouble(rs);
    }
}
