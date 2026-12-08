package defpackage;

import android.media.ImageReader;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class we implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ af a;

    public we(af afVar) {
        this.a = afVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        new ve(this, imageReader).start();
    }
}
