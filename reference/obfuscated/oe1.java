package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.ads.AdError;
import com.gun0912.tedpermission.TedPermissionActivity;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oe1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ TedPermissionActivity q;

    public /* synthetic */ oe1(TedPermissionActivity tedPermissionActivity, int i) {
        this.p = i;
        this.q = tedPermissionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.p;
        TedPermissionActivity tedPermissionActivity = this.q;
        switch (i2) {
            case 0:
                Context context = pe1.a;
                tedPermissionActivity.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.parse("package:" + pe1.a.getPackageName())), AdError.SERVER_ERROR_CODE);
                break;
            case 1:
                ArrayDeque arrayDeque = TedPermissionActivity.B;
                tedPermissionActivity.e(false);
                break;
            default:
                tedPermissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.fromParts("package", tedPermissionActivity.u, null)), 31);
                break;
        }
    }
}
