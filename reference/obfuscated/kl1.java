package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kl1 extends ll1 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    /* JADX WARN: Multi-variable type inference failed */
    public kl1(kl1 kl1Var, ja jaVar) {
        il1 il1Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = kl1Var.c;
        this.d = kl1Var.d;
        this.e = kl1Var.e;
        this.f = kl1Var.f;
        this.g = kl1Var.g;
        this.h = kl1Var.h;
        this.i = kl1Var.i;
        String str = kl1Var.k;
        this.k = str;
        if (str != null) {
            jaVar.put(str, this);
        }
        matrix.set(kl1Var.j);
        ArrayList arrayList = kl1Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof kl1) {
                this.b.add(new kl1((kl1) obj, jaVar));
            } else {
                if (obj instanceof jl1) {
                    jl1 jl1Var = (jl1) obj;
                    jl1 jl1Var2 = new jl1(jl1Var);
                    jl1Var2.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    jl1Var2.g = 1.0f;
                    jl1Var2.h = 1.0f;
                    jl1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    jl1Var2.j = 1.0f;
                    jl1Var2.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    jl1Var2.l = Paint.Cap.BUTT;
                    jl1Var2.m = Paint.Join.MITER;
                    jl1Var2.n = 4.0f;
                    jl1Var2.d = jl1Var.d;
                    jl1Var2.e = jl1Var.e;
                    jl1Var2.g = jl1Var.g;
                    jl1Var2.f = jl1Var.f;
                    jl1Var2.c = jl1Var.c;
                    jl1Var2.h = jl1Var.h;
                    jl1Var2.i = jl1Var.i;
                    jl1Var2.j = jl1Var.j;
                    jl1Var2.k = jl1Var.k;
                    jl1Var2.l = jl1Var.l;
                    jl1Var2.m = jl1Var.m;
                    jl1Var2.n = jl1Var.n;
                    il1Var = jl1Var2;
                } else {
                    if (!(obj instanceof il1)) {
                        t0.o("Unknown object in the tree!");
                        throw null;
                    }
                    il1Var = new il1((il1) obj);
                }
                this.b.add(il1Var);
                Object obj2 = il1Var.b;
                if (obj2 != null) {
                    jaVar.put(obj2, il1Var);
                }
            }
        }
    }

    @Override // defpackage.ll1
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ll1) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.ll1
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((ll1) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public kl1() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.j = new Matrix();
        this.k = null;
    }
}
