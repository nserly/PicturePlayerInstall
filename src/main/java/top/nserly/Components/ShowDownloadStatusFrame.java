package top.nserly.Components;

import javax.swing.*;

import top.nserly.Utils.Download.DownloadSoftware;
import top.nserly.Utils.Download.VersionID;
import top.nserly.Utils.Exception.ExceptionHandler;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ShowDownloadStatusFrame extends JFrame {
    private final JFrame ower;
    private final JFrame showDownloadStatusFrame;
    private final VersionID versionID;
    private final String savePath;
    private JPanel MainPanel;
    private JProgressBar totalDownloadProgressBar;
    private JProgressBar currentDownloadProgressBar;
    private JTextArea InfoTextArea;
    public DownloadSoftware downloadSoftware;

    public ShowDownloadStatusFrame(JFrame ower, VersionID versionID, String savePath) {
        this.showDownloadStatusFrame = this;
        this.ower = ower;
        this.setAlwaysOnTop(true);
        this.setContentPane(this.MainPanel);
        this.setLocationRelativeTo(null);
        this.pack();
        this.initListener();
        this.versionID = versionID;
        this.savePath = savePath;
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

    public void startDownloadAndWait() {
        this.setTitle("Downloading Software...");
        this.setVisible(true);
        this.ower.setVisible(false);
        this.downloadSoftware = new DownloadSoftware(this.versionID, this.savePath);
        this.totalDownloadProgressBar.setMaximum(this.downloadSoftware.TotalFileCount * this.currentDownloadProgressBar.getMaximum());
        this.downloadSoftware.startDownload();
        (new Thread(() -> {
            while (true) {
                if (!this.downloadSoftware.isCompleted()) {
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
        this.ower.setVisible(true);
    }

    private void initListener() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int choice = JOptionPane.showConfirmDialog(showDownloadStatusFrame, "是否停止下载？", "下载终止", JOptionPane.YES_NO_OPTION);
                if (choice == 0) {
                    downloadSoftware.stopDownload();
                    dispose();
                    ower.setVisible(true);
                }
            }
        });
    }

}
