import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static Scanner in = new Scanner(System.in);
    private static ArrayList<String> list = new ArrayList<>();

    private static Path currentFile = null;
    private static boolean needsToBeSaved = false;

    public static void main(String[] args) {

        boolean done = false;
        String choice;

        do {
            printList();

            System.out.println("\nMenu Options:");
            System.out.println("A - Add an item");
            System.out.println("D - Delete an item");
            System.out.println("I - Insert an item");
            System.out.println("M - Move an item");
            System.out.println("O - Open a list file");
            System.out.println("S - Save the list");
            System.out.println("C - Clear the list");
            System.out.println("V - View the list");
            System.out.println("Q - Quit");

            choice = SafeInput.getRegExString(in, "Enter your choice", "[AaDdIiMmOoSsCcVvQq]");
            choice = choice.toUpperCase();

            try {
                if (choice.equals("A")) {
                    addItem();
                }
                else if (choice.equals("D")) {
                    deleteItem();
                }
                else if (choice.equals("I")) {
                    insertItem();
                }
                else if (choice.equals("M")) {
                    moveItem();
                }
                else if (choice.equals("O")) {
                    openFile();
                }
                else if (choice.equals("S")) {
                    saveFile();
                }
                else if (choice.equals("C")) {
                    clearList();
                }
                else if (choice.equals("V")) {
                    printList();
                }
                else if (choice.equals("Q")) {
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit")) {
                        done = readyToContinue();
                    }
                }
            } catch (IOException e) {
                System.out.println("File operation failed: " + e.getMessage());
            }




        } while (!done);
        System.out.println("Goodbye!");
    }
    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter an item to add");
        list.add(item);
        needsToBeSaved = true;
        System.out.println("Item added!.");
    }

    private static void deleteItem() {
        if (list.size() == 0) {
            System.out.println("The list is empty.");
            return;
        }
        printList();
        int number = SafeInput.getRangedInt(
                in, "Enter the item number you wish to delete",
                1, list.size());

        list.remove(number - 1);
        needsToBeSaved = true;
        System.out.println("Item deleted!.");
    }
    private static void insertItem() {
        printList();
        int number = SafeInput.getRangedInt(
                in, "Enter the position to insert",
                1, list.size() + 1);

        String item = SafeInput.getNonZeroLenString(in, "Enter the item to insert");

        list.add(number - 1, item);
        needsToBeSaved = true;
        System.out.println("Item inserted!.");
    }

    private static void printList() {
        System.out.println("\n----- Current List -----");
        if (list.size() == 0) {
            System.out.println("The list is empty.");
        }
        else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println("------------------------");
    }
    private static void moveItem() {
        if (list.size() < 2) {
            System.out.println("You need at least two items to move one.");
            return;
        }

        printList();

        int from = SafeInput.getRangedInt(in, "Which item do you want to move?", 1, list.size());
        int to = SafeInput.getRangedInt(in, "What should its final position be?", 1, list.size());

        if (from != to) {
            String item = list.remove(from - 1);
            list.add(to - 1, item);
            needsToBeSaved = true;
        }
    }

    private static void clearList() {
        if (!list.isEmpty()) {
            list.clear();
            needsToBeSaved = true;
        }
    }
    private static boolean saveFile() throws IOException {
        Path destination = currentFile;

        if (destination == null) {
            String name = SafeInput.getNonZeroLenString(in, "Enter a filename");

            if (!name.toLowerCase().endsWith(".txt")) {
                name += ".txt";
            }
            destination = Path.of("src", name);

            if (Files.exists(destination)) {
                if (!SafeInput.getYNConfirm(in, "That file already exists. Overwrite it?")) {
                    return false;
                }
            }
        }

        Files.write(destination, list);
        currentFile = destination;
        needsToBeSaved = false;
        System.out.println("Saved to " + currentFile);
        return true;
    }
    private static boolean readyToContinue() throws IOException {
        if (!needsToBeSaved) {
            return true;
        }

        boolean saveFirst = SafeInput.getYNConfirm(
                in, "Save your changes first? Choose N to continue without saving");

        if (saveFirst) {
            return saveFile();
        }


        return true;
    }
    private static void openFile() throws IOException {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(Path.of("src").toFile());
        chooser.setDialogTitle("Choose a list file");

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        Path selectedFile = chooser.getSelectedFile().toPath();

        if (!selectedFile.getFileName().toString().toLowerCase().endsWith(".txt")) {
            System.out.println("Please choose a .txt file.");
            return;
            
        }

        if (!readyToContinue()) {
            return;
        }

        list = new ArrayList<>(Files.readAllLines(selectedFile));
        currentFile = selectedFile;
        needsToBeSaved = false;
        System.out.println("Opened " + currentFile);
    }

}