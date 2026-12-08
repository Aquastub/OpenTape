package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class vh1 {
    public static final vh1 f = new vh1();
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static Handler h = null;
    public static final ey i = new ey(1);
    public static final ey j = new ey(2);
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final xs1 d = new xs1();
    public final fr1 c = new fr1();
    public final fr1 e = new fr1(new t9(13));

    public static void b() {
        if (h == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            h = handler;
            handler.post(i);
            h.postDelayed(j, 200L);
        }
    }

    public final void a(View view, dp1 dp1Var, JSONObject jSONObject, boolean z) {
        String str;
        if (us1.b(view) == null) {
            xs1 xs1Var = this.d;
            char c = ((HashSet) xs1Var.f).contains(view) ? (char) 1 : xs1Var.a ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject a = dp1Var.a(view);
            ft1.c(jSONObject, a);
            HashMap hashMap = (HashMap) xs1Var.b;
            if (hashMap.size() == 0) {
                str = null;
            } else {
                String str2 = (String) hashMap.get(view);
                if (str2 != null) {
                    hashMap.remove(view);
                }
                str = str2;
            }
            boolean z2 = false;
            if (str == null) {
                ev.y(((HashMap) xs1Var.c).get(view));
                dp1Var.b(view, a, this, c == 1, z);
                return;
            }
            try {
                a.put("adSessionId", str);
            } catch (JSONException e) {
                Log.e("OMIDLIB", "Error with setting ad session id", e);
            }
            WeakHashMap weakHashMap = (WeakHashMap) xs1Var.i;
            if (weakHashMap.containsKey(view)) {
                weakHashMap.put(view, Boolean.TRUE);
            } else {
                z2 = true;
            }
            try {
                a.put("hasWindowFocus", Boolean.valueOf(z2));
            } catch (JSONException e2) {
                Log.e("OMIDLIB", "Error with setting has window focus", e2);
            }
            xs1Var.a = true;
        }
    }
}
