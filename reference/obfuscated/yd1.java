package defpackage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class yd1 {
    public static final HashMap a = new HashMap();

    public static String a() {
        HashMap hashMap = a;
        if (hashMap.containsKey("ro.opengles.version")) {
            return (String) hashMap.get("ro.opengles.version");
        }
        Process exec = Runtime.getRuntime().exec("/system/bin/getprop ro.opengles.version");
        exec.waitFor();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
        String readLine = bufferedReader.readLine();
        bufferedReader.close();
        exec.destroy();
        hashMap.put("ro.opengles.version", readLine);
        return readLine;
    }
}
