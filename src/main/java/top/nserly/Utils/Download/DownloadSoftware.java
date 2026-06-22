//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package top.nserly.Utils.Download;

import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

public class DownloadSoftware {
    private final VersionID versionID;
    private final String savePath;
    public final int TotalFileCount;
    public int currentDownloadingFileIndex;
    public double currentDownloadingFileProgress;
    private Thread downloadThread;
    public boolean isCompleted;
    public ArrayList<FileDownloader> downloaders = new ArrayList();

    public DownloadSoftware(VersionID versionID, String savePath) {
        this.versionID = versionID;
        this.savePath = savePath;
        this.TotalFileCount = versionID.getNormalDependencies().size() + 2;
    }

    public void startDownload() {
        AtomicReference<FileDownloader> MainFileDownloader = new AtomicReference();
        this.downloadThread = new Thread(() -> {
            this.startDownload(this.savePath, VersionID.getString(this.versionID.getStartMainFile(), this.versionID.getSpecialFields()),this.versionID.getStartMainFile_SHA_256());
            MainFileDownloader.set(this.startDownload(this.savePath, VersionID.getString(this.versionID.getNormalVersionMainFile(), this.versionID.getSpecialFields()),this.versionID.getNormalVersionMainFile_SHA_256()));

            for (String Dependencies : this.versionID.getNormalDependencies().keySet()) {
                this.startDownload(this.savePath + "lib/", VersionID.getString(this.versionID.getNormalDependencies().get(Dependencies), this.versionID.getSpecialFields()),this.versionID.getNormalDependencies_SHA_256().get(Dependencies));
            }

        });
        this.downloadThread.start();
        (new Thread(() -> {
            try {
                this.downloadThread.join();
            } catch (InterruptedException var5) {
            }

            File DownloadMainFile = new File(MainFileDownloader.get().getFinalPath().replace("\\", "/"));
            File DownloadMainFileDir = DownloadMainFile.getParentFile();
            String var10002 = DownloadMainFileDir.getPath();
            File RenameToFile = new File(var10002.replace("\\", "/") + "/PicturePlayer.jar");
            if (!DownloadMainFile.renameTo(RenameToFile)) {
                System.err.println("Rename Main File Error");
            }

            this.isCompleted = true;
        })).start();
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
        fileDownloader.setDownloadErrorHandler((ioException, _) -> System.out.println(ioException.getMessage()));
        (new Thread(() -> {
            while (true) {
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
        })).start();
        fileDownloader.setHashCode(versionID.getFileHashCodeType(), hashcode);
        fileDownloader.startDownload();
        ++this.currentDownloadingFileIndex;
        return fileDownloader;
    }
}
