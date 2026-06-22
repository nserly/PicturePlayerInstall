package top.nserly.Utils.Download;

import java.io.IOException;

public interface DownloadErrorHandler {
    void handler(IOException var1, FileDownloader var2);
}
