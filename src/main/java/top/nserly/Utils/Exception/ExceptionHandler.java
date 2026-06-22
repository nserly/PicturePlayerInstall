//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package top.nserly.Utils.Exception;

public class ExceptionHandler {
    public ExceptionHandler() {
    }

    public static String getExceptionMessage(Throwable e) {
        if (e == null) {
            return null;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(e.getClass().getName()).append(":").append(e.getMessage()).append("\n");
            StackTraceElement[] stackTraceElements = e.getStackTrace();
            if (stackTraceElements != null) {
                for(StackTraceElement stackTraceElement : stackTraceElements) {
                    stringBuilder.append("at ").append(stackTraceElement.getClassName()).append("(line:").append(stackTraceElement.getLineNumber()).append(")\n");
                }
            }

            Throwable throwable = e.getCause();
            if (throwable != null) {
                stringBuilder.append("Caused by:").append(getExceptionMessage(throwable));
            }

            return stringBuilder.toString();
        }
    }
}
