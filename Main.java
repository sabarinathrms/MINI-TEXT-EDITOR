import java.util.*;

interface Editor {
    void addText(String text);
    void deleteText(int start, int end);
    void undo();
}

class InvalidTextException extends Exception {
    private final String message;

    InvalidTextException(String message) {
        super(message);
        this.message = message;
    }
}

class TextEditor implements Editor {
    private String currentText = "";
    private final Deque<String> history = new ArrayDeque<>();

    public void addText(String text) {
        try {
            if (text.isEmpty())
                throw new InvalidTextException("Empty text");
            history.push(currentText);
            currentText += text;
        } catch (InvalidTextException exception) {
            System.out.println(exception.getMessage());
        }
        System.out.println("Text: " + currentText);
    }

    public void deleteText(int start, int end) {
        try {
            if (start < 1 || end > currentText.length() || start > end)
                throw new InvalidTextException("Invalid positions");
            history.push(currentText);
            currentText = currentText.substring(0, start - 1)
                        + currentText.substring(end);
        } catch (InvalidTextException exception) {
            System.out.println(exception.getMessage());
        }
        System.out.println("Text: " + currentText);
    }

    public void undo() {
        try {
            if (history.isEmpty())
                throw new InvalidTextException("Nothing to undo");
            currentText = history.pop();
        } catch (InvalidTextException exception) {
            System.out.println(exception.getMessage());
        }
        System.out.println("Text: " + currentText);
    }
}

class EditorApplication {
    private final Editor editor = new TextEditor();
    private final Scanner scanner = new Scanner(System.in);

    public void startEditor() {
        System.out.print("Enter initial text: ");
        editor.addText(scanner.nextLine());
        while (true) {
            System.out.println("\n1.Add  2.Delete  3.Undo  4.Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 4)
                break;
            performChoice(choice);
        }
    }

    public void performChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.print("Enter text: ");
                editor.addText(scanner.nextLine());
                break;
            case 2:
                System.out.print("From position: ");
                int start = scanner.nextInt();
                System.out.print("To position: ");
                int end = scanner.nextInt();
                scanner.nextLine();
                editor.deleteText(start, end);
                break;
            case 3:
                editor.undo();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}

public class Main {
    private final EditorApplication application = new EditorApplication();

    public static void main(String[] args) {
        Main program = new Main();
        System.out.println("Mini Text Editor");
        program.application.startEditor();
        System.out.println("Editor Closed");
    }
}
