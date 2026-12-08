package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ge0 implements he0 {
    public final InputContentInfo a;

    public ge0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.he0
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.he0
    public final Uri b() {
        return this.a.getContentUri();
    }

    @Override // defpackage.he0
    public final void c() {
        this.a.requestPermission();
    }

    @Override // defpackage.he0
    public final Uri d() {
        return this.a.getLinkUri();
    }

    @Override // defpackage.he0
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public ge0(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
