package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hn implements gn, in {
    public final /* synthetic */ int p = 0;
    public ClipData q;
    public int r;
    public int s;
    public Uri t;
    public Bundle u;

    public hn(hn hnVar) {
        ClipData clipData = hnVar.q;
        clipData.getClass();
        this.q = clipData;
        int i = hnVar.r;
        if (i < 0) {
            Locale locale = Locale.US;
            t0.k("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            t0.k("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.r = i;
        int i2 = hnVar.s;
        if ((i2 & 1) != i2) {
            te0.x("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.s = i2;
        this.t = hnVar.t;
        this.u = hnVar.u;
    }

    @Override // defpackage.in
    public int a() {
        return this.r;
    }

    @Override // defpackage.gn
    public jn build() {
        return new jn(new hn(this));
    }

    @Override // defpackage.gn
    public void d(Uri uri) {
        this.t = uri;
    }

    @Override // defpackage.in
    public ContentInfo g() {
        return null;
    }

    @Override // defpackage.in
    public ClipData l() {
        return this.q;
    }

    @Override // defpackage.gn
    public void o(int i) {
        this.s = i;
    }

    @Override // defpackage.in
    public int r() {
        return this.s;
    }

    @Override // defpackage.gn
    public void setExtras(Bundle bundle) {
        this.u = bundle;
    }

    public String toString() {
        String str;
        switch (this.p) {
            case 1:
                Uri uri = this.t;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.q.getDescription());
                sb.append(", source=");
                int i = this.r;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.s;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return fo.s(sb, this.u != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ hn() {
    }
}
