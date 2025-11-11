package org.project;

public class MainLuncher {

    public static void main(String[] args) {
        if(args.length > 0) {
            String appToRun = args[0];
            switch (appToRun) {
                case "TCPServer":
                    TCPServer.main(new String[0]);
                    break;
                case "TCPClient":
                    TCPClient.main(new String[0]);
                    break;
                default:
                    System.out.println("Unknown application: " + appToRun);
            }
        } else {
            System.out.println("Please specify an application to run (e.g., TCPServer or TCPClient).");
        }
    }
}
