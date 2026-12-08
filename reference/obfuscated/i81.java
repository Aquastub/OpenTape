package defpackage;

import android.view.View;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i81 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ SettingsActivity q;
    public final /* synthetic */ ms r;

    public /* synthetic */ i81(SettingsActivity settingsActivity, ms msVar, int i) {
        this.p = i;
        this.q = settingsActivity;
        this.r = msVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence[]] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        ms msVar = this.r;
        SettingsActivity settingsActivity = this.q;
        switch (i) {
            case 0:
                int i2 = SettingsActivity.s;
                fu1.G(settingsActivity, msVar, new p4(23, settingsActivity, msVar));
                break;
            case 1:
                int i3 = SettingsActivity.s;
                String[] strArr = TapeeApp.s;
                var r8 = new CharSequence[strArr.length];
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    var r0 = TapeeApp.b(strArr[i4]) + " (" + SettingsActivity.l(strArr[i4]) + ")";
                    if (!"sd".equals(strArr[i4]) && !dy0.h("high_resolution")) {
                        r0 = ey0.a(settingsActivity, r0);
                    }
                    r8[i4] = r0;
                }
                kr1.J(settingsActivity, "Resolution", r8, kr1.A(TapeeApp.v.D(), strArr), new oh(new w31(settingsActivity, 5), strArr, new l4(10, settingsActivity, msVar), null, new n4(settingsActivity, 20), r8));
                break;
            default:
                int i5 = SettingsActivity.s;
                fu1.G(settingsActivity, msVar, new p4(23, settingsActivity, msVar));
                break;
        }
    }
}
