package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n20 implements View.OnClickListener {
    public final /* synthetic */ int p = 0;
    public final /* synthetic */ String q;
    public final /* synthetic */ String r;
    public final /* synthetic */ String[] s;
    public final /* synthetic */ String[] t;
    public final /* synthetic */ TextView u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Serializable w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n20(a30 a30Var, CharSequence[] charSequenceArr, String[] strArr, String str, String str2, String[] strArr2, TextView textView) {
        this.v = a30Var;
        this.w = charSequenceArr;
        this.s = strArr;
        this.q = str;
        this.r = str2;
        this.t = strArr2;
        this.u = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        Object obj = this.w;
        String str = this.q;
        Object obj2 = this.v;
        switch (i) {
            case 0:
                a30 a30Var = (a30) obj2;
                CharSequence[] charSequenceArr = (CharSequence[]) obj;
                MainActivity mainActivity = a30Var.a;
                String str2 = this.r;
                n4 n4Var = new n4(str2, 12);
                String[] strArr = this.t;
                hl hlVar = new hl(3, a30Var, strArr, str2);
                TextView textView = this.u;
                String[] strArr2 = this.s;
                kr1.J(mainActivity, "OSD layout", charSequenceArr, kr1.A(str, strArr2), new oh(n4Var, strArr2, hlVar, null, new i4(a30Var, str2, textView, strArr, strArr2), charSequenceArr));
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj2;
                int i2 = SettingsActivity.s;
                TextView textView2 = this.u;
                String str3 = this.r;
                hl hlVar2 = new hl(7, settingsActivity, textView2, str3);
                String string = ((SharedPreferences) TapeeApp.v.q).getString(str3, (String) obj);
                String[] strArr3 = this.t;
                String[] strArr4 = this.s;
                kr1.J(settingsActivity, str, strArr4, kr1.A(string, strArr3), new ph(str3, strArr3, hlVar2, strArr4));
                break;
        }
    }

    public /* synthetic */ n20(SettingsActivity settingsActivity, String str, String str2, String[] strArr, String[] strArr2, String str3, TextView textView) {
        this.v = settingsActivity;
        this.q = str;
        this.r = str2;
        this.s = strArr;
        this.t = strArr2;
        this.w = str3;
        this.u = textView;
    }
}
