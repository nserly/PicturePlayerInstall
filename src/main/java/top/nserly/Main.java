package top.nserly;

import top.nserly.Components.MainFrame;

import javax.swing.*;

public class Main {
    private static final String webSite = "https://PicturePlayer.nserly.top/artifacts/PicturePlayer_jar/VersionID.sum";

    public Main() {
    }

    static void main(String[] args) {
        String classPath = System.getProperty("java.class.path");
        if (classPath == null || classPath.isBlank()) {
            System.setProperty("java.home", ".");
        }
        String webSite = Main.webSite;
        for (String arg : args) {
            if (arg.startsWith("--website=")) {
                webSite = arg.split("=")[1].trim();
                System.err.println("That will start to download from " + webSite);
                System.err.println("Must be sure that is secure");
            }
        }
        MainFrame mainFrame = new MainFrame(webSite);
        mainFrame.pack();
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setVisible(true);
    }
}
