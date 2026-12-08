package defpackage;

import android.content.ClipData;
import android.content.pm.ApkChecksum;
import android.graphics.fonts.Font;
import android.util.ArrayMap;
import android.view.ContentInfo;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class h6 {
    public static /* bridge */ /* synthetic */ ApkChecksum g(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* synthetic */ Font.Builder i(Font font) {
        return new Font.Builder(font);
    }

    public static /* synthetic */ ContentInfo.Builder m(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    public static /* bridge */ /* synthetic */ ContentInfo o(Object obj) {
        return (ContentInfo) obj;
    }

    public static /* synthetic */ RemoteViews r(ArrayMap arrayMap) {
        return new RemoteViews(arrayMap);
    }
}
