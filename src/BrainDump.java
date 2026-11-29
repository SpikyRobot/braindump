import java.io.*;
import java.time.LocalDate;


public class BrainDump {

    public static void main(String[] args) {

        if (args.length == 0) {
            IO.println(getHelp());
            return;
        }

        switch (args[0]) {

            case "add":
                if (args.length == 1) {
                    IO.println("missing task");
                    return;
                } else {

                    int count = 0;
                    try (BufferedReader reader = new BufferedReader(new FileReader("tasks.csv"))) {
                        while (reader.readLine() != null) {
                            count++;
                        }
                    } catch (IOException e) {
                        IO.println(e.getMessage());
                    }

                    String result = args[1].replace(",", " ");
                    String line = (count + 1) + "," + result + "," + LocalDate.now() + "," + false;

                    try {
                        PrintWriter out = new PrintWriter(new FileWriter("tasks.csv", true));
                        out.println(line);
                        out.close();
                        IO.println("Added task " + (count + 1) + ": " + args[1]);
                    } catch (IOException e) {
                        IO.println(e.getMessage());
                    }
                }
                break;
            case "list":
                IO.println("list selected");
                break;
            case "done":
                IO.println("done selected");
                break;
            default:
                IO.println(getHelp());
                break;

        }

    }

    public static String getHelp() {
        return "choose commands (add, list, done) in order to commence";
    }


}