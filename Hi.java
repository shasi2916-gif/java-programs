import java.util.Scanner;

class Mark {
    private String name;
    private int marks[] = new int[6];

    Mark(String name) {
        this.name = name;
    }

    public void setMarks() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the marks:");

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Subject " + (i + 1) + " Marks: ");
            int mark = sc.nextInt();

            if (mark >= 0 && mark <= 100) {
                marks[i] = mark;
            } else {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                i--;
            }
        }
    }

    public int[] getMarks() {
        return marks;
    }

    public int totalMark() {
        int total = 0;

        for (int mark : marks) {
            total=total+mark;   // Corrected
        }

        return total;
    }

    public double percentage() {
        return (double) totalMark() / marks.length;
    }

    public void display() {
        System.out.println("\n----- Student Result -----");
        System.out.println("Student Name : " + name);

        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("Total Marks : " + totalMark());
        System.out.println("Percentage : " + percentage() + "%");

        if (percentage() >= 90) {
            System.out.println("Grade : A+");
        } else if (percentage() >= 80) {
            System.out.println("Grade : A");
        } else if (percentage() >= 70) {
            System.out.println("Grade : B");
        } else if (percentage() >= 60) {
            System.out.println("Grade : C");
        } else if (percentage() >= 50) {
            System.out.println("Grade : D");
        } else if (percentage() >= 35) {
            System.out.println("Grade : E");
        } else {
            System.out.println("Result : FAIL");
        }
    }
}

public class Hi {
    public static void main(String[] args) {
        Mark mk = new Mark("Shasi");

        mk.setMarks();
        mk.display();
    }
}