package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sa0 extends View {
    public boolean p;

    public sa0(Context context) {
        super(context);
        this.p = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.p = z;
    }

    public void setGuidelineBegin(int i) {
        dm dmVar = (dm) getLayoutParams();
        if (this.p && dmVar.a == i) {
            return;
        }
        dmVar.a = i;
        setLayoutParams(dmVar);
    }

    public void setGuidelineEnd(int i) {
        dm dmVar = (dm) getLayoutParams();
        if (this.p && dmVar.b == i) {
            return;
        }
        dmVar.b = i;
        setLayoutParams(dmVar);
    }

    public void setGuidelinePercent(float f) {
        dm dmVar = (dm) getLayoutParams();
        if (this.p && dmVar.c == f) {
            return;
        }
        dmVar.c = f;
        setLayoutParams(dmVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
