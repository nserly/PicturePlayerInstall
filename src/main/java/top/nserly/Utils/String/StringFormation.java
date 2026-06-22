//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package top.nserly.Utils.String;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringFormation {
    private HashMap<String, String> information;
    private final List<String> keys;
    public final String originalString;

    public StringFormation(String CastString) {
        this.originalString = CastString;
        this.information = new HashMap();
        this.keys = new ArrayList();
        Pattern pattern = Pattern.compile("\\{(.*?)}");
        Matcher matcher = pattern.matcher(CastString);

        while(matcher.find()) {
            String string = matcher.group();
            string = string.substring(1, string.length() - 1);
            this.information.put(string, "");
            this.keys.add(string);
        }

    }

    public static String ArrayToString(String... array) {
        StringPro st = new StringPro();

        for(String i : array) {
            st.append("{" + i + "}");
        }

        return st.toString();
    }

    public String getProcessingString() {
        if (this.information != null && !this.information.isEmpty()) {
            String result = this.originalString;

            for(String key : this.keys) {
                String cache = (String)this.information.get(key);
                if (cache != null && !cache.isEmpty()) {
                    result = result.replaceAll("\\{" + key + "}", cache);
                }
            }

            return result;
        } else {
            return this.originalString;
        }
    }

    public void reset() {
        for(String string : this.keys) {
            this.information.remove(string);
            this.information.put(string, "");
        }

    }

    public void add(String revalued, String value) {
        this.information.remove(revalued);
        this.information.put(revalued, value);
    }

    public void add(HashMap<String, String> hashMap) {
        this.information.putAll(hashMap);
    }

    public static void revise(Class c, String variable, Object value) throws NoSuchFieldException, IllegalAccessException {
        Field f = c.getDeclaredField(variable);
        f.setAccessible(true);
        f.set(variable, value);
    }

    public List<String> getArray() {
        return this.keys;
    }

    public void removeAndAdd(Map<String, String> map) {//revalued文本,value改变值
        if (map != null)
            information = new HashMap<>(map);
    }
}
