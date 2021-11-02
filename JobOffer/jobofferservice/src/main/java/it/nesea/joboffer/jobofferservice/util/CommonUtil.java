package it.nesea.joboffer.jobofferservice.util;

import java.io.PrintWriter;
import java.io.StringWriter;

public class CommonUtil {

    private CommonUtil(){

    }

    public static String getStackTrace(Throwable t) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        t.printStackTrace(pw);
        return sw.toString();
    }
}
