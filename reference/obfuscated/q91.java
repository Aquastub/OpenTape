package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class q91 extends k31 implements s80 {
    public Object q;
    public Iterator r;
    public int s;
    public int t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Iterator w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(Iterator it, rn rnVar) {
        super(2, rnVar);
        this.w = it;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        q91 q91Var = new q91(this.w, rnVar);
        q91Var.v = obj;
        return q91Var;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((q91) create((v61) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        int i;
        int i2;
        Iterator it;
        int i3;
        v61 v61Var = (v61) this.v;
        int i4 = this.u;
        vo voVar = vo.p;
        if (i4 == 0) {
            kr1.K(obj);
            arrayList = new ArrayList(8);
            i = 0;
            i2 = 0;
            it = this.w;
            i3 = 8;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        int i5 = this.t;
                        int i6 = this.s;
                        Iterator it2 = this.r;
                        r31 r31Var = (r31) this.q;
                        kr1.K(obj);
                        r31Var.d();
                        while (true) {
                            int i7 = r31Var.q;
                            Object[] objArr = r31Var.p;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (r31Var.b() == i7) {
                                t0.o("ring buffer is full");
                                return null;
                            }
                            int i8 = r31Var.r;
                            int i9 = r31Var.s;
                            objArr[(i8 + i9) % i7] = next;
                            r31Var.s = i9 + 1;
                            if (r31Var.b() == i7) {
                                if (r31Var.s >= 8) {
                                    ArrayList arrayList2 = new ArrayList(r31Var);
                                    this.v = v61Var;
                                    this.q = r31Var;
                                    this.r = it2;
                                    this.s = i6;
                                    this.t = i5;
                                    this.u = 3;
                                    v61Var.d(arrayList2, this);
                                    return voVar;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 8) {
                                    i10 = 8;
                                }
                                r31Var = new r31(r31Var.s, r31Var.r == 0 ? Arrays.copyOf(objArr, i10) : r31Var.toArray(new Object[i10]));
                            }
                        }
                    } else if (i4 == 4) {
                        int i11 = this.t;
                        int i12 = this.s;
                        r31 r31Var2 = (r31) this.q;
                        kr1.K(obj);
                        r31Var2.d();
                        if (r31Var2.s > 8) {
                            ArrayList arrayList3 = new ArrayList(r31Var2);
                            this.v = v61Var;
                            this.q = r31Var2;
                            this.r = null;
                            this.s = i12;
                            this.t = i11;
                            this.u = 4;
                            v61Var.d(arrayList3, this);
                            return voVar;
                        }
                        if (!r31Var2.isEmpty()) {
                            this.v = null;
                            this.q = null;
                            this.r = null;
                            this.s = i12;
                            this.t = i11;
                            this.u = 5;
                            v61Var.d(r31Var2, this);
                            return voVar;
                        }
                    } else {
                        if (i4 != 5) {
                            t0.o("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    return ak1.a;
                }
                kr1.K(obj);
                return ak1.a;
            }
            i = this.t;
            int i13 = this.s;
            Iterator it3 = this.r;
            kr1.K(obj);
            arrayList = new ArrayList(8);
            it = it3;
            i3 = i13;
            i2 = i;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 8) {
                    this.v = v61Var;
                    this.q = arrayList;
                    this.r = it;
                    this.s = i3;
                    this.t = i2;
                    this.u = 1;
                    v61Var.d(arrayList, this);
                    return voVar;
                }
            }
        }
        if (!arrayList.isEmpty() && arrayList.size() == 8) {
            this.v = null;
            this.q = null;
            this.r = null;
            this.s = i3;
            this.t = i2;
            this.u = 2;
            v61Var.d(arrayList, this);
            return voVar;
        }
        return ak1.a;
    }
}
