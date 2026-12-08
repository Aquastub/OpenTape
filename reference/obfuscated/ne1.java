package defpackage;

import android.content.DialogInterface;
import android.content.Intent;
import com.gun0912.tedpermission.TedPermissionActivity;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ne1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Cloneable q;
    public final /* synthetic */ TedPermissionActivity r;

    public /* synthetic */ ne1(TedPermissionActivity tedPermissionActivity, Cloneable cloneable, int i) {
        this.p = i;
        this.r = tedPermissionActivity;
        this.q = cloneable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.p;
        Cloneable cloneable = this.q;
        TedPermissionActivity tedPermissionActivity = this.r;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) cloneable;
                u2.M(tedPermissionActivity, (String[]) arrayList.toArray(new String[arrayList.size()]), 10);
                break;
            case 1:
                ArrayDeque arrayDeque = TedPermissionActivity.B;
                tedPermissionActivity.f((ArrayList) cloneable);
                break;
            default:
                tedPermissionActivity.startActivityForResult((Intent) cloneable, 30);
                break;
        }
    }
}
