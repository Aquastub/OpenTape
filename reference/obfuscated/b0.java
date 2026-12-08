package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class b0 implements Iterator, mi0 {
    public final /* synthetic */ int p;
    public int q;
    public final Object r;

    public b0(jz jzVar) {
        this.p = 2;
        this.r = jzVar;
        this.q = jzVar.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.p;
        Object obj = this.r;
        switch (i) {
            case 0:
                if (this.q < ((e0) obj).b()) {
                    break;
                }
                break;
            case 1:
                if (this.q < ((Object[]) obj).length) {
                    break;
                }
                break;
            case 2:
                if (this.q > 0) {
                    break;
                }
                break;
            case 3:
                if (this.q < ((byte[]) obj).length) {
                    break;
                }
                break;
            case 4:
                if (this.q < ((int[]) obj).length) {
                    break;
                }
                break;
            case 5:
                if (this.q < ((long[]) obj).length) {
                    break;
                }
                break;
            case 6:
                if (this.q < ((short[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.q < ((ViewGroup) obj).getChildCount()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        Object obj = this.r;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    te0.p();
                    return null;
                }
                int i2 = this.q;
                this.q = i2 + 1;
                return ((e0) obj).get(i2);
            case 1:
                try {
                    int i3 = this.q;
                    this.q = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.q--;
                    w31.k(e.getMessage());
                    return null;
                }
            case 2:
                jz jzVar = (jz) obj;
                int i4 = jzVar.c;
                int i5 = this.q;
                this.q = i5 - 1;
                return jzVar.e[i4 - i5];
            case 3:
                int i6 = this.q;
                byte[] bArr = (byte[]) obj;
                if (i6 < bArr.length) {
                    this.q = i6 + 1;
                    return new aj1(bArr[i6]);
                }
                w31.k(String.valueOf(i6));
                return null;
            case 4:
                int i7 = this.q;
                int[] iArr = (int[]) obj;
                if (i7 < iArr.length) {
                    this.q = i7 + 1;
                    return new fj1(iArr[i7]);
                }
                w31.k(String.valueOf(i7));
                return null;
            case 5:
                int i8 = this.q;
                long[] jArr = (long[]) obj;
                if (i8 < jArr.length) {
                    this.q = i8 + 1;
                    return new kj1(jArr[i8]);
                }
                w31.k(String.valueOf(i8));
                return null;
            case 6:
                int i9 = this.q;
                short[] sArr = (short[]) obj;
                if (i9 < sArr.length) {
                    this.q = i9 + 1;
                    return new pj1(sArr[i9]);
                }
                w31.k(String.valueOf(i9));
                return null;
            default:
                int i10 = this.q;
                this.q = i10 + 1;
                View childAt = ((ViewGroup) obj).getChildAt(i10);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.p) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ViewGroup viewGroup = (ViewGroup) this.r;
                int i = this.q - 1;
                this.q = i;
                viewGroup.removeViewAt(i);
                return;
        }
    }

    public b0(Object[] objArr) {
        this.p = 1;
        objArr.getClass();
        this.r = objArr;
    }

    public /* synthetic */ b0(Object obj, int i) {
        this.p = i;
        this.r = obj;
    }
}
