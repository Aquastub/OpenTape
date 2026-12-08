package defpackage;

import defpackage.a71;
import defpackage.bz;
import defpackage.da;
import defpackage.dj0;
import defpackage.qw0;
import defpackage.vi0;
import defpackage.w31;
import defpackage.xk;
import defpackage.yk;
import defpackage.zs;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ha1 {
    public final <T> vi0 serializer(final vi0 vi0Var) {
        vi0Var.getClass();
        return new z90() { // from class: androidx.savedstate.serialization.serializers.b
            private final a71 descriptor;

            {
                qw0 qw0Var = new qw0("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
                qw0Var.j("keys", false);
                qw0Var.j("values", false);
                this.descriptor = qw0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.z90
            public final vi0[] childSerializers() {
                return new vi0[]{SparseArraySerializer$SparseArraySurrogate.c[0].getValue(), new da(vi0Var, 0)};
            }

            @Override // defpackage.vi0
            public final Object deserialize(zs zsVar) {
                a71 a71Var = this.descriptor;
                xk b = zsVar.b(a71Var);
                dj0[] dj0VarArr = SparseArraySerializer$SparseArraySurrogate.c;
                boolean z = true;
                int i = 0;
                List list = null;
                List list2 = null;
                while (z) {
                    int w = b.w(a71Var);
                    if (w == -1) {
                        z = false;
                    } else if (w == 0) {
                        list = (List) b.y(a71Var, 0, (vi0) dj0VarArr[0].getValue(), list);
                        i |= 1;
                    } else {
                        if (w != 1) {
                            w31.e(w);
                            return null;
                        }
                        list2 = (List) b.y(a71Var, 1, new da(vi0Var, 0), list2);
                        i |= 2;
                    }
                }
                b.a(a71Var);
                return new SparseArraySerializer$SparseArraySurrogate(i, list, list2);
            }

            @Override // defpackage.vi0
            public final a71 getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.vi0
            public final void serialize(bz bzVar, Object obj) {
                SparseArraySerializer$SparseArraySurrogate sparseArraySerializer$SparseArraySurrogate = (SparseArraySerializer$SparseArraySurrogate) obj;
                sparseArraySerializer$SparseArraySurrogate.getClass();
                a71 a71Var = this.descriptor;
                yk b = bzVar.b(a71Var);
                b.k(a71Var, 0, (vi0) SparseArraySerializer$SparseArraySurrogate.c[0].getValue(), sparseArraySerializer$SparseArraySurrogate.a);
                b.k(a71Var, 1, new da(vi0Var, 0), sparseArraySerializer$SparseArraySurrogate.b);
                b.a(a71Var);
            }

            @Override // defpackage.z90
            public final vi0[] typeParametersSerializers() {
                return new vi0[]{vi0Var};
            }
        };
    }
}
