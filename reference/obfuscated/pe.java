package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.button.MaterialButton;
import com.owner.tapee.MainActivity;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.customercenter.CustomerCenterActivity;
import com.superwall.sdk.customercenter.PurchasePresentation;
import com.superwall.sdk.customercenter.ResolvedPath;
import com.superwall.sdk.store.testmode.ui.TestModeAttributesViewer;
import java.util.Calendar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ pe(SettingsActivity settingsActivity, SwitchCompat switchCompat, io1 io1Var, TextView textView) {
        this.p = 8;
        this.r = switchCompat;
        this.s = io1Var;
        this.q = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String y;
        int i = this.p;
        Object obj = this.s;
        Object obj2 = this.q;
        Object obj3 = this.r;
        switch (i) {
            case 0:
                EditText editText = (EditText) obj3;
                editText.setText(ag1.b((yf1) obj, (String) obj2));
                editText.setSelection(editText.length());
                break;
            case 1:
                CustomerCenterActivity.addAccountDetails$lambda$52$lambda$51((CustomerCenterActivity) obj3, (String) obj2, (MaterialButton) obj, view);
                break;
            case 2:
                CustomerCenterActivity.pathRows$lambda$28$lambda$27((CustomerCenterActivity) obj3, (ResolvedPath) obj, (PurchasePresentation) obj2, view);
                break;
            case 3:
                fu1.G(((a30) obj3).a, (ms) obj, (Runnable) obj2);
                break;
            case 4:
                View view2 = (View) obj3;
                boolean z = !view2.isActivated();
                a30.w(view2, z);
                ((SharedPreferences) TapeeApp.v.q).edit().putBoolean((String) obj2, z).apply();
                ((Runnable) obj).run();
                break;
            case 5:
                View view3 = (View) obj;
                boolean z2 = !view3.isActivated();
                a30.w(view3, z2);
                MainActivity mainActivity = ((a30) obj3).a;
                String str = mainActivity.V0;
                String str2 = ((k20) obj2).a;
                if (str != null) {
                    TapeeApp.v.P(str, str2, z2);
                }
                mainActivity.k0();
                break;
            case 6:
                a30 a30Var = (a30) obj3;
                fu1.H(a30Var.a, new p20(a30Var, 3), (String) obj2, (String) obj);
                break;
            case 7:
                SwitchCompat switchCompat = (SwitchCompat) obj3;
                int i2 = SettingsActivity.s;
                boolean z3 = !switchCompat.isChecked();
                switchCompat.setChecked(z3);
                ((SharedPreferences) obj).edit().putBoolean((String) obj2, z3).apply();
                break;
            case 8:
                SwitchCompat switchCompat2 = (SwitchCompat) obj3;
                TextView textView = (TextView) obj2;
                int i3 = SettingsActivity.s;
                boolean isChecked = switchCompat2.isChecked();
                boolean z4 = !isChecked;
                switchCompat2.setChecked(z4);
                ((SharedPreferences) ((io1) obj).q).edit().putBoolean("change_year", z4).apply();
                if (isChecked) {
                    Calendar calendar = Calendar.getInstance();
                    y = us1.y(calendar.get(5), calendar.get(2) + 1, calendar.get(1));
                } else {
                    y = us1.N();
                }
                textView.setText(y);
                break;
            default:
                TestModeAttributesViewer.show$lambda$1((Context) obj3, (String) obj2, (String) obj, view);
                break;
        }
    }

    public /* synthetic */ pe(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.r = obj;
        this.s = obj2;
        this.q = obj3;
    }

    public /* synthetic */ pe(Object obj, String str, int i, Object obj2) {
        this.p = i;
        this.r = obj;
        this.q = str;
        this.s = obj2;
    }
}
