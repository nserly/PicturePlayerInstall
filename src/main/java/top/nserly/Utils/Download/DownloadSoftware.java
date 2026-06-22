package top.nserly.Utils.Download;

import lombok.Getter;
import top.nserly.Utils.Exception.ExceptionHandler;

import javax.swing.*;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class DownloadSoftware {
    private final VersionID versionID;
    private final String savePath;
    public final int TotalFileCount;
    public int currentDownloadingFileIndex;
    public double currentDownloadingFileProgress;
    private Thread downloadThread;
    @Getter
    private boolean isCompleted;
    public AtomicBoolean isStopped = new AtomicBoolean(false);
    public ArrayList<FileDownloader> downloaders = new ArrayList();

    public DownloadSoftware(VersionID versionID, String savePath) {
        this.versionID = versionID;
        this.savePath = savePath;
        this.TotalFileCount = versionID.getNormalDependencies().size() + 2;
    }

    public void startDownload() {
        isStopped.set(false);
        isCompleted = false;
        AtomicReference<FileDownloader> MainFileDownloader = new AtomicReference<>();
        this.downloadThread = new Thread(() -> {
            if (isStopped.get()) return;
            this.startDownload(this.savePath, VersionID.getString(this.versionID.getStartMainFile(), this.versionID.getSpecialFields()), this.versionID.getStartMainFile_SHA_256());
            MainFileDownloader.set(this.startDownload(this.savePath, VersionID.getString(this.versionID.getNormalVersionMainFile(), this.versionID.getSpecialFields()), this.versionID.getNormalVersionMainFile_SHA_256()));

            for (String Dependencies : this.versionID.getNormalDependencies().keySet()) {
                if (isStopped.get()) return;
                this.startDownload(this.savePath + "lib/", VersionID.getString(this.versionID.getNormalDependencies().get(Dependencies), this.versionID.getSpecialFields()), this.versionID.getNormalDependencies_SHA_256().get(Dependencies));
            }
            File DownloadMainFile = new File(MainFileDownloader.get().getFinalPath().replace("\\", "/"));
            File DownloadMainFileDir = DownloadMainFile.getParentFile();
            String var10002 = DownloadMainFileDir.getPath();
            File RenameToFile = new File(var10002.replace("\\", "/") + "/PicturePlayer.jar");
            if (!DownloadMainFile.renameTo(RenameToFile)) {
                JOptionPane.showMessageDialog(null, "Rename Main File Error,please retry later...", "下载错误", JOptionPane.ERROR_MESSAGE);
            } else {
                this.isCompleted = true;
            }

        });
        this.downloadThread.start();
    }

    public void stopDownload() {
        System.out.println("Stop Download");
        this.isStopped.set(true);
        this.downloadThread.interrupt();
    }

    public void waitTillDownloadCompleted() throws InterruptedException {
        if (this.downloadThread == null) {
            this.startDownload();
        }

        this.downloadThread.join();
    }

    private FileDownloader startDownload(String savePath, String url, String hashcode) {
        FileDownloader fileDownloader = new FileDownloader(url, savePath);
        this.downloaders.add(fileDownloader);
        fileDownloader.setDownloadErrorHandler((ioException, fileDownloader1) -> {
            System.err.println(ExceptionHandler.getExceptionMessage(ioException));
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(ExceptionHandler.getExceptionMessage(e));
            }
            fileDownloader1.startDownload();
        });

        new Thread(() -> {
            while (true) {
                if (isStopped.get()) fileDownloader.stopDownload();
                if (!fileDownloader.isCompleted()) {
                    this.currentDownloadingFileProgress = fileDownloader.getDownloadProgress();

                    try {
                        Thread.sleep(250L);
                        continue;
                    } catch (InterruptedException var3) {
                    }
                }

                return;
            }
        }).start();
        fileDownloader.setHashCode(versionID.getFileHashCodeType(), hashcode);
        fileDownloader.startDownload();
        ++this.currentDownloadingFileIndex;
        return fileDownloader;
    }
}
