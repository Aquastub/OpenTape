package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class py extends ef0 {
    public final oy k;

    public py(TextView textView) {
        this.k = new oy(textView);
    }

    @Override // defpackage.ef0
    public final void B0(boolean z) {
        if (ay.k != null) {
            this.k.B0(z);
        }
    }

    @Override // defpackage.ef0
    public final void C0(boolean z) {
        boolean z2 = ay.k != null;
        oy oyVar = this.k;
        if (z2) {
            oyVar.C0(z);
        } else {
            oyVar.m = z;
        }
    }

    @Override // defpackage.ef0
    public final TransformationMethod O0(TransformationMethod transformationMethod) {
        return !(ay.k != null) ? transformationMethod : this.k.O0(transformationMethod);
    }

    @Override // defpackage.ef0
    public final InputFilter[] k0(InputFilter[] inputFilterArr) {
        return !(ay.k != null) ? inputFilterArr : this.k.k0(inputFilterArr);
    }

    @Override // defpackage.ef0
    public final boolean p0() {
        return this.k.m;
    }
}
