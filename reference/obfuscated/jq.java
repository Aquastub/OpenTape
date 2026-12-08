package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.customercenter.CustomerCenterActivity;
import com.superwall.sdk.customercenter.CustomerCenterConfiguration;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ jq(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        Object obj = this.t;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (i) {
            case 0:
                CustomerCenterActivity.surveyDialog$lambda$61$lambda$60((s11) obj4, (BottomSheetDialog) obj3, (CustomerCenterActivity) obj2, (CustomerCenterConfiguration.FeedbackSurvey.Option) obj, view);
                break;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj4;
                String[] strArr = (String[]) obj3;
                String[] strArr2 = (String[]) obj2;
                int i2 = SettingsActivity.s;
                String string = ((SharedPreferences) TapeeApp.v.q).getString("camera_framerate", null);
                kr1.J(settingsActivity, "Camera Framerate", strArr, kr1.A(string, strArr2), new ph("camera_framerate", strArr2, new l4(11, settingsActivity, (TextView) obj), strArr));
                break;
        }
    }
}
