//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package top.nserly.Utils.Download;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileContents {
    public FileContents() {
    }

    public static String read(String path) {
        StringBuilder stringBuilder = new StringBuilder();
        char[] buffer = new char[102400];

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while(true) {
                int index = bufferedReader.read(buffer);
                if (index == -1) {
                    return stringBuilder.toString();
                }

                stringBuilder.append(new String(buffer, 0, index));
            }
        } catch (IOException e) {
            System.err.print(e.getMessage());
            return null;
        }
    }
}
