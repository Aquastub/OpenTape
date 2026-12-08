package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class oy extends ef0 {
    public final TextView k;
    public final jy l;
    public boolean m = true;

    public oy(TextView textView) {
        this.k = textView;
        this.l = new jy(textView);
    }

    @Override // defpackage.ef0
    public final void B0(boolean z) {
        if (z) {
            TextView textView = this.k;
            textView.setTransformationMethod(O0(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.ef0
    public final void C0(boolean z) {
        this.m = z;
        TextView textView = this.k;
        textView.setTransformationMethod(O0(textView.getTransformationMethod()));
        textView.setFilters(k0(textView.getFilters()));
    }

    @Override // defpackage.ef0
    public final TransformationMethod O0(TransformationMethod transformationMethod) {
        return this.m ? transformationMethod instanceof sy ? transformationMethod : transformationMethod instanceof PasswordTransformationMethod ? transformationMethod : new sy(transformationMethod) : transformationMethod instanceof sy ? ((sy) transformationMethod).p : transformationMethod;
    }

    @Override // defpackage.ef0
    public final InputFilter[] k0(InputFilter[] inputFilterArr) {
        if (!this.m) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof jy) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            jy jyVar = this.l;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = jyVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == jyVar) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.ef0
    public final boolean p0() {
        return this.m;
    }
}
