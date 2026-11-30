import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;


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
                    if (new File("tasks.csv").exists()) {
                        try (BufferedReader reader = new BufferedReader(new FileReader("tasks.csv"))) {
                            while (reader.readLine() != null) {
                                count++;
                            }
                        } catch (IOException e) {
                            IO.println(e.getMessage());
                        }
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
                listTasks();
                break;
            case "done":
                if (args.length == 1) {
                    IO.println("missing task id");
                    return;
                } else {
                    doneTask(args[1]);
                }
                break;
            case "stats":
                showStats();
                break;
            default:
                IO.println(getHelp());
                break;

        }

    }

    public static String getHelp() {
        return "choose commands (add, list, done, stats) in order to commence";
    }

    public static ArrayList<Task> loadTasks() {
        if (new File("tasks.csv").exists() == false) {
            return new ArrayList<Task>();
        } else {
            String line;
            ArrayList<Task> tasks = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader("tasks.csv"))) {
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    int id = Integer.parseInt(parts[0]);
                    String text = parts[1];
                    LocalDate dateAdded = LocalDate.parse(parts[2]);
                    boolean done = Boolean.parseBoolean(parts[3]);
                    Task t = new Task(id, text, dateAdded, done);
                    tasks.add(t);
                }
            } catch (IOException e) {
                IO.println(e.getMessage());
            }

            return tasks;
            
                
        }

    

    }

    public static void listTasks() {

        ArrayList<Task> tasks = loadTasks();
        int count = 0;
        for (Task t : tasks) {
            if (t.getDone() == false) {
                count++;
                
            }
            
        }

        if (count == 0) {
            IO.println("No open tasks");
            return;
        }

        IO.println("Open tasks: " + count);

        for (Task t : tasks) {
           
            if (t.getDone() == false) {
                IO.println(t.getId() + ": " + t.getText() + " (" + t.getDateAdded() + ")");
            }
            
        }

    }



    public static void showStats() {
        ArrayList<Task> tasks = loadTasks();
        int openCount = 0;
        int doneCount = 0;

        for (Task t : tasks) {
            if (t.getDone() == false) {
                openCount++;
            } else {
                doneCount++;
            }
        }

        IO.println("Open tasks: " + openCount);
        IO.println("Completed tasks: " + doneCount);

    }















    public static void saveTasks(ArrayList<Task> tasks) {
        try (PrintWriter pr = new PrintWriter(new FileWriter("tasks.csv"))) {
            
            for (Task t : tasks) {
                String line = t.getId() + "," + t.getText() + "," + t.getDateAdded() + "," + t.getDone();
                pr.println(line);
            }
        } catch (IOException e) {
            IO.println(e.getMessage());
        }
    }

    public static void doneTask(String idText) {

        
        ArrayList<Task> tasks = loadTasks();
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            IO.println("Invalid id");
            return;
        }     
        boolean found = false;
        for (Task t : tasks) {
            
            if (t.getId() == id) {
                found = true;
                if (t.getDone() == false) {
                    t.markDone();  
                    IO.println("Marked task " + idText + " as done");
                } else {
                    IO.println("task " + idText + " is already done");
                    return;
                }
            }
        }
        if (found == false) {
            IO.println("task not found");
            return;
        }
       

        saveTasks(tasks);
        
        


    }


}