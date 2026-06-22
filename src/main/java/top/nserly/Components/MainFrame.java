package top.nserly.Components;

import java.awt.*;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import top.nserly.Utils.Download.FileContents;
import top.nserly.Utils.Download.FileDownloader;
import top.nserly.Utils.Download.VersionID;
import top.nserly.Utils.Exception.ExceptionHandler;
import top.nserly.Utils.Thread.ThreadControl;

public class MainFrame extends JFrame {
    private JTextField savePathField;
    private JButton ChooseButton;
    private JButton downloadButton;
    private JPanel MainPanel;

    public MainFrame() {
        this.setContentPane(MainPanel);
        initListener();
    }


    private void initListener() {
        this.savePathField.setText(getDefaultInstallPath(System.getProperty("os.name")));
        this.ChooseButton.addActionListener((e) -> {
            JFileChooser fileChooser = new JFileChooser(this.savePathField.getText());
            fileChooser.setFileSelectionMode(1);
            int returnVal = fileChooser.showOpenDialog((Component) null);
            if (returnVal == 0) {
                String filePath = fileChooser.getSelectedFile().getAbsolutePath();
                this.savePathField.setText(filePath);
            }

        });
        this.downloadButton.addActionListener((e) -> (new Thread(() -> {
            String savePath = this.savePathField.getText();
            savePath = savePath.replace("\\", "/");
            if (!savePath.endsWith("/")) {
                savePath = savePath + "/";
            }

            savePath = savePath + "PicturePlayer/";
            FileDownloader fileDownloader = new FileDownloader("https://gitee.com/nserly-huaer/ImagePlayer/raw/master/artifacts/PicturePlayer_jar/VersionID.sum", savePath);
            fileDownloader.startDownload();
            VersionID versionID = VersionID.gson.fromJson(FileContents.read(fileDownloader.getFinalPath()), VersionID.class);
            ShowDownloadStatusFrame showDownloadStatusFrame = new ShowDownloadStatusFrame(versionID, savePath);
            showDownloadStatusFrame.startDownloadAndWait();
            int choice = JOptionPane.showConfirmDialog(this, "下载完成，是否启动？", "下载完成", JOptionPane.YES_NO_OPTION);
            if (choice == 0) {
                try {
                    Runtime.getRuntime().exec(new String[]{showDownloadStatusFrame.downloadSoftware.downloaders.getFirst().getFinalPath()});
                } catch (IOException ex) {
                    System.err.println(ExceptionHandler.getExceptionMessage(ex));
                }
            }
            try {
                ThreadControl.virtualThreadsController.shutdown(0, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                System.err.println(ExceptionHandler.getExceptionMessage(ex));
            }
            System.exit(0);
        })).start());
    }

    private static String getDefaultInstallPath(String os) {
        Map<String, String> env = System.getenv();
        os = os.toLowerCase();
        if (os.contains("win")) {
            return env.containsKey("ProgramFiles") ? (String) env.get("ProgramFiles") : (String) env.getOrDefault("ProgramFiles(x86)", "C:\\Program Files");
        } else if (os.contains("mac")) {
            return "/Applications";
        } else {
            return !os.contains("nix") && !os.contains("nux") && !os.contains("aix") ? "Error System" : "/opt";
        }
    }

}
