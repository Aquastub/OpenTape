package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cb1 extends r0 implements vr0, t30, f90 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(cb1.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int s;

    public cb1(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.f90
    public final t30 a(jo joVar, int i, cd cdVar) {
        return (((i < 0 || i >= 2) && i != -2) || cdVar != cd.q) ? oi1.z(this, joVar, i, cdVar) : this;
    }

    @Override // defpackage.ur0
    public final boolean b(Object obj) {
        h(obj);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ab, code lost:
    
        r1 = r1;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (r0.equals(r11) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0113, code lost:
    
        if (r12 == r5) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        if (r11 != r5) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0041: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:66), block:B:64:0x0041 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009d A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:13:0x0095, B:15:0x009d, B:18:0x00a4, B:19:0x00a8, B:23:0x00ab, B:25:0x00d0, B:28:0x00e0, B:29:0x00fc, B:35:0x010c, B:31:0x0103, B:34:0x0109, B:44:0x00b1, B:47:0x00b8, B:11:0x005f, B:12:0x0087, B:68:0x0070, B:70:0x0074), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:13:0x0095, B:15:0x009d, B:18:0x00a4, B:19:0x00a8, B:23:0x00ab, B:25:0x00d0, B:28:0x00e0, B:29:0x00fc, B:35:0x010c, B:31:0x0103, B:34:0x0109, B:44:0x00b1, B:47:0x00b8, B:11:0x005f, B:12:0x0087, B:68:0x0070, B:70:0x0074), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r1v0, types: [cb1, r0] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [r0] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [cb1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [cb1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [db1] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [s0] */
    /* JADX WARN: Type inference failed for: r4v6, types: [db1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [db1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00df -> B:13:0x0095). Please report as a decompilation issue!!! */
    @Override // defpackage.t30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.v30 r17, defpackage.rn r18) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb1.collect(v30, rn):java.lang.Object");
    }

    @Override // defpackage.r0
    public final s0 d() {
        return new db1();
    }

    @Override // defpackage.r0
    public final s0[] e() {
        return new db1[2];
    }

    @Override // defpackage.ur0, defpackage.v30
    public final Object emit(Object obj, rn rnVar) {
        h(obj);
        return ak1.a;
    }

    public final boolean g(Object obj, Object obj2) {
        my myVar = zu0.g;
        if (obj == null) {
            obj = myVar;
        }
        if (obj2 == null) {
            obj2 = myVar;
        }
        return i(obj, obj2);
    }

    @Override // defpackage.ab1
    public final Object getValue() {
        my myVar = zu0.g;
        Object obj = t.get(this);
        if (obj == myVar) {
            return null;
        }
        return obj;
    }

    public final void h(Object obj) {
        if (obj == null) {
            obj = zu0.g;
        }
        i(null, obj);
    }

    public final boolean i(Object obj, Object obj2) {
        int i;
        s0[] s0VarArr;
        my myVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !ef0.J(obj3, obj)) {
                return false;
            }
            if (ef0.J(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.s;
            if ((i2 & 1) != 0) {
                this.s = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.s = i3;
            s0[] s0VarArr2 = this.p;
            while (true) {
                db1[] db1VarArr = (db1[]) s0VarArr2;
                if (db1VarArr != null) {
                    for (db1 db1Var : db1VarArr) {
                        if (db1Var != null) {
                            AtomicReference atomicReference = db1Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (myVar = us1.z)) {
                                    my myVar2 = us1.y;
                                    if (obj4 != myVar2) {
                                        while (!atomicReference.compareAndSet(obj4, myVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((tf) obj4).resumeWith(ak1.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, myVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.s;
                    if (i == i3) {
                        this.s = i3 + 1;
                        return true;
                    }
                    s0VarArr = this.p;
                }
                s0VarArr2 = s0VarArr;
                i3 = i;
            }
        }
    }
}
