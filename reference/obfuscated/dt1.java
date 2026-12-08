package defpackage;

import android.os.AsyncTask;

/* loaded from: classes2.dex */
public abstract class dt1 extends AsyncTask {
    public t9 a;
    public final fr1 b;

    public dt1(fr1 fr1Var) {
        this.b = fr1Var;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        t9 t9Var = this.a;
        if (t9Var != null) {
            t9Var.c = null;
            t9Var.e();
        }
    }
}
