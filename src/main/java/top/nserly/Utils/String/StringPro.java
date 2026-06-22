//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package top.nserly.Utils.String;

import java.util.ArrayList;
import java.util.Collections;

public final class StringPro implements Cloneable {
    private StringBuffer str;

    public void append(Object object) {
        this.str.append(object.toString());
    }

    public StringPro(String string) {
        this.str = new StringBuffer(string);
    }

    public void clear() {
        this.str = new StringBuffer();
    }

    public StringPro() {
        this.str = new StringBuffer();
    }

    public StringPro(StringPro stringPro) {
        this.str = new StringBuffer(stringPro.toString());
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<String> StringToList(String... strings) {
        ArrayList<String> arrayList = new ArrayList();
        Collections.addAll(arrayList, strings);
        return arrayList;
    }

    public void appendLn(Object object) {
        this.str.append(object).append("\n");
    }

    public String toString() {
        return this.str.toString();
    }

    public StringBuffer toStringBuffer() {
        return this.str;
    }

    public int hashCode() {
        return this.str.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        } else if (object != null && this.getClass() == object.getClass()) {
            StringBuffer str = ((StringPro)object).toStringBuffer();
            return this.toString().contentEquals(str);
        } else {
            return false;
        }
    }
}
