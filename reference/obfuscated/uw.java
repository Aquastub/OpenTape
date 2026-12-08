package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class uw extends sw {
    public boolean q;

    @Override // defpackage.sw, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.q) {
            super.draw(canvas);
        }
    }

    @Override // defpackage.sw, android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        if (this.q) {
            super.setHotspot(f, f2);
        }
    }

    @Override // defpackage.sw, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i, int i2, int i3, int i4) {
        if (this.q) {
            super.setHotspotBounds(i, i2, i3, i4);
        }
    }

    @Override // defpackage.sw, android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (this.q) {
            return this.p.setState(iArr);
        }
        return false;
    }

    @Override // defpackage.sw, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (this.q) {
            return super.setVisible(z, z2);
        }
        return false;
    }
}
