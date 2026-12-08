package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class mt1 extends dt1 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(fr1 fr1Var, HashSet hashSet, JSONObject jSONObject, long j, int i) {
        super(fr1Var);
        this.f = i;
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }

    @Override // defpackage.dt1
    /* renamed from: a */
    public final void onPostExecute(String str) {
        gt1 gt1Var;
        int i = this.f;
        long j = this.e;
        HashSet hashSet = this.c;
        switch (i) {
            case 0:
                gt1 gt1Var2 = gt1.c;
                if (gt1Var2 != null) {
                    for (zs1 zs1Var : Collections.unmodifiableCollection(gt1Var2.a)) {
                        if (hashSet.contains(zs1Var.h)) {
                            a4 a4Var = zs1Var.e;
                            if (j >= a4Var.e && a4Var.d != 3) {
                                a4Var.d = 3;
                                wa.F.f(a4Var.e(), "setNativeViewHierarchy", str, a4Var.a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (gt1Var = gt1.c) != null) {
                    for (zs1 zs1Var2 : Collections.unmodifiableCollection(gt1Var.a)) {
                        if (hashSet.contains(zs1Var2.h)) {
                            a4 a4Var2 = zs1Var2.e;
                            if (j >= a4Var2.e) {
                                a4Var2.d = 2;
                                wa.F.f(a4Var2.e(), "setNativeViewHierarchy", str, a4Var2.a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        int i = this.f;
        JSONObject jSONObject = this.d;
        switch (i) {
            case 0:
                break;
            default:
                fr1 fr1Var = this.b;
                if (!ft1.e(jSONObject, (JSONObject) fr1Var.b)) {
                    fr1Var.b = jSONObject;
                    break;
                }
                break;
        }
        return jSONObject.toString();
    }

    @Override // defpackage.dt1, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
