package top.nserly.Components;

import java.awt.*;
import javax.swing.*;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import top.nserly.Utils.Download.DownloadSoftware;
import top.nserly.Utils.Download.VersionID;
import top.nserly.Utils.Exception.ExceptionHandler;

public class ShowDownloadStatusFrame extends JFrame {
    private final VersionID versionID;
    private final String savePath;
    private JPanel MainPanel;
    private JProgressBar totalDownloadProgressBar;
    private JProgressBar currentDownloadProgressBar;
    private JTextArea InfoTextArea;
    public DownloadSoftware downloadSoftware;

    public ShowDownloadStatusFrame(VersionID versionID, String savePath) {
        this.setAlwaysOnTop(true);
        this.setContentPane(this.MainPanel);
        this.setLocationRelativeTo(null);
        this.pack();
        this.initListener();
        this.versionID = versionID;
        this.savePath = savePath;
    }

    public void startDownloadAndWait() {
        this.setVisible(true);
        this.downloadSoftware = new DownloadSoftware(this.versionID, this.savePath);
        this.totalDownloadProgressBar.setMaximum(this.downloadSoftware.TotalFileCount * this.currentDownloadProgressBar.getMaximum());
        this.downloadSoftware.startDownload();
        (new Thread(() -> {
            while (true) {
                if (!this.downloadSoftware.isCompleted) {
                    this.currentDownloadProgressBar.setValue((int) this.downloadSoftware.currentDownloadingFileProgress);
                    this.totalDownloadProgressBar.setValue(this.downloadSoftware.currentDownloadingFileIndex * this.currentDownloadProgressBar.getMaximum() + (int) this.downloadSoftware.currentDownloadingFileProgress);
                    this.InfoTextArea.append("正在下载: " + this.downloadSoftware.currentDownloadingFileIndex + "/" + this.downloadSoftware.TotalFileCount + " " + this.downloadSoftware.currentDownloadingFileProgress + "%\n");
                    this.InfoTextArea.setCaretPosition(this.InfoTextArea.getDocument().getLength());
                    if (this.downloadSoftware.currentDownloadingFileIndex == this.downloadSoftware.TotalFileCount) {
                        this.InfoTextArea.append("下载完成!\n");
                    }

                    this.InfoTextArea.setCaretPosition(this.InfoTextArea.getDocument().getLength());

                    try {
                        Thread.sleep(250L);
                        continue;
                    } catch (InterruptedException var2) {
                        System.out.println("Listener Downloading thread is interrupted!");
                    }
                }

                this.totalDownloadProgressBar.setValue(this.totalDownloadProgressBar.getMaximum());
                this.currentDownloadProgressBar.setValue(this.currentDownloadProgressBar.getMaximum());
                return;
            }
        })).start();

        try {
            this.downloadSoftware.waitTillDownloadCompleted();
        } catch (InterruptedException e) {
            this.InfoTextArea.append(ExceptionHandler.getExceptionMessage(e) + "\n");
        }

        this.dispose();
    }

    private void initListener() {
    }

}
