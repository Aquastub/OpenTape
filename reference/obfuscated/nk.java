package defpackage;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nk extends j3 {
    public final /* synthetic */ qk h;

    public nk(qk qkVar) {
        this.h = qkVar;
    }

    @Override // defpackage.j3
    public final void b(int i, c3 c3Var, Object obj, io1 io1Var) {
        Bundle bundle;
        int i2;
        c3Var.getClass();
        qk qkVar = this.h;
        b3 synchronousResult = c3Var.getSynchronousResult(qkVar, obj);
        int i3 = 0;
        if (synchronousResult != null) {
            new Handler(Looper.getMainLooper()).post(new mk(this, i, synchronousResult, i3));
            return;
        }
        Intent createIntent = c3Var.createIntent(qkVar, obj);
        if (createIntent.getExtras() != null) {
            Bundle extras = createIntent.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                createIntent.setExtrasClassLoader(qkVar.getClassLoader());
            }
        }
        if (createIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = createIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            createIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = io1Var != null ? ((ActivityOptions) io1Var.q).toBundle() : null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(createIntent.getAction())) {
            String[] stringArrayExtra = createIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            u2.M(qkVar, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(createIntent.getAction())) {
            qkVar.startActivityForResult(createIntent, i, bundle2);
            return;
        }
        ze0 ze0Var = (ze0) createIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            ze0Var.getClass();
            i2 = i;
            try {
                qkVar.startIntentSenderForResult(ze0Var.p, i2, ze0Var.q, ze0Var.r, ze0Var.s, 0, bundle2);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new mk(this, i2, e, 1));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }
}
