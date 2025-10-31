import java.util.*;

public class TextEditor {
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();
    private String text = "";

    // Fungsi untuk menulis teks baru
    public void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear(); // setiap kali nulis baru, redo direset
    }

    // Fungsi untuk undo
    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
        }
    }

    // Fungsi untuk redo
    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
        }
    }

    // Fungsi untuk menampilkan teks
    public void show() {
        System.out.println("Isi Text Editor: " + text);
    }

    // Fungsi utama (main)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TextEditor editor = new TextEditor();
        boolean running = true;

        while (running) {
            System.out.println("\nPilih perintah: write | undo | redo | show | exit");
            System.out.print("> ");
            String command = scanner.nextLine();

            switch (command.toLowerCase()) {
                case "write":
                    System.out.print("Masukkan teks: ");
                    String newText = scanner.nextLine();
                    editor.write(newText);
                    break;

                case "undo":
                    editor.undo();
                    break;

                case "redo":
                    editor.redo();
                    break;

                case "show":
                    editor.show();
                    break;

                case "exit":
                    running = false;
                    break;

                default:
                    System.out.println("Perintah tidak dikenal!");
            }
        }

        scanner.close();
    }
}