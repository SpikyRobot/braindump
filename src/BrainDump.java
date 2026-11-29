public class BrainDump {

    public static void main(String[] args) {

        if (args.length == 0) {
            IO.println(getHelp());
            return;
        }

        switch (args[0]) {

            case "add":
                IO.println("add selected");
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