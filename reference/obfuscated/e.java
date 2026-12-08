package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class e implements hn1 {
    public boolean p;
    public int q;
    public final Object r;

    public e(xg0 xg0Var, mh mhVar) {
        this.r = mhVar;
        this.p = xg0Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.e r9, defpackage.ct r10, defpackage.nb r11) {
        /*
            java.lang.Object r0 = r9.r
            mh r0 = (defpackage.mh) r0
            boolean r1 = r11 instanceof defpackage.gi0
            if (r1 == 0) goto L17
            r1 = r11
            gi0 r1 = (defpackage.gi0) r1
            int r2 = r1.v
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.v = r2
            goto L1c
        L17:
            gi0 r1 = new gi0
            r1.<init>(r9, r11)
        L1c:
            java.lang.Object r11 = r1.t
            int r2 = r1.v
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L5c
            if (r2 != r8) goto L56
            java.lang.String r9 = r1.s
            java.util.LinkedHashMap r10 = r1.r
            e r0 = r1.q
            ct r2 = r1.p
            defpackage.kr1.K(r11)
            kotlinx.serialization.json.JsonElement r11 = (kotlinx.serialization.json.JsonElement) r11
            r10.put(r9, r11)
            java.lang.Object r9 = r0.r
            mh r9 = (defpackage.mh) r9
            byte r9 = r9.g()
            if (r9 == r7) goto L51
            if (r9 != r6) goto L47
            goto L9e
        L47:
            java.lang.Object r9 = r0.r
            mh r9 = (defpackage.mh) r9
            java.lang.String r10 = "Expected end of the object or comma"
            defpackage.mh.q(r9, r10, r3, r4, r5)
            throw r4
        L51:
            r11 = r9
            r9 = r0
            r0 = r10
            r10 = r2
            goto L6e
        L56:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r9)
            return r4
        L5c:
            defpackage.kr1.K(r11)
            byte r11 = r0.h(r5)
            byte r2 = r0.D()
            if (r2 == r7) goto Lb6
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L6e:
            java.lang.Object r2 = r9.r
            mh r2 = (defpackage.mh) r2
            boolean r3 = r2.d()
            if (r3 == 0) goto L9b
            boolean r11 = r9.p
            if (r11 == 0) goto L81
            java.lang.String r11 = r2.l()
            goto L85
        L81:
            java.lang.String r11 = r2.k()
        L85:
            r3 = 5
            r2.h(r3)
            r1.p = r10
            r1.q = r9
            r1.r = r0
            r1.s = r11
            r1.v = r8
            r10.getClass()
            r10.q = r1
            vo r9 = defpackage.vo.p
            return r9
        L9b:
            r10 = r0
            r0 = r9
            r9 = r11
        L9e:
            java.lang.Object r11 = r0.r
            mh r11 = (defpackage.mh) r11
            if (r9 != r5) goto La8
            r11.h(r6)
            goto Laa
        La8:
            if (r9 == r7) goto Lb0
        Laa:
            kotlinx.serialization.json.JsonObject r9 = new kotlinx.serialization.json.JsonObject
            r9.<init>(r10)
            return r9
        Lb0:
            java.lang.String r9 = "object"
            defpackage.xc.F(r11, r9)
            throw r4
        Lb6:
            java.lang.String r9 = "Unexpected leading comma"
            defpackage.mh.q(r0, r9, r3, r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e.a(e, ct, nb):java.lang.Object");
    }

    public JsonElement b() {
        JsonElement jsonObject;
        Object obj;
        mh mhVar = (mh) this.r;
        byte D = mhVar.D();
        if (D == 1) {
            return d(true);
        }
        if (D == 0) {
            return d(false);
        }
        if (D != 6) {
            if (D == 8) {
                return c();
            }
            mh.q(mhVar, "Cannot read Json element because of unexpected ".concat(kr1.L(D)), 0, null, 6);
            throw null;
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 200) {
            fi0 fi0Var = new fi0(this, null);
            ct ctVar = new ct();
            ctVar.p = fi0Var;
            ctVar.q = ctVar;
            vo voVar = qd.g;
            ctVar.r = voVar;
            while (true) {
                obj = ctVar.r;
                rn rnVar = ctVar.q;
                if (rnVar == null) {
                    break;
                }
                if (ef0.J(voVar, obj)) {
                    try {
                        fi0 fi0Var2 = ctVar.p;
                        oi1.f(3, fi0Var2);
                        fi0 fi0Var3 = new fi0(fi0Var2.s, rnVar);
                        fi0Var3.r = ctVar;
                        Object invokeSuspend = fi0Var3.invokeSuspend(ak1.a);
                        if (invokeSuspend != vo.p) {
                            rnVar.resumeWith(invokeSuspend);
                        }
                    } catch (Throwable th) {
                        rnVar.resumeWith(new l31(th));
                    }
                } else {
                    ctVar.r = voVar;
                    rnVar.resumeWith(obj);
                }
            }
            kr1.K(obj);
            jsonObject = (JsonElement) obj;
        } else {
            byte h = mhVar.h((byte) 6);
            if (mhVar.D() == 4) {
                mh.q(mhVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!mhVar.d()) {
                    break;
                }
                String l = this.p ? mhVar.l() : mhVar.k();
                mhVar.h((byte) 5);
                linkedHashMap.put(l, b());
                h = mhVar.g();
                if (h != 4) {
                    if (h != 7) {
                        mh.q(mhVar, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (h == 6) {
                mhVar.h((byte) 7);
            } else if (h == 4) {
                xc.F(mhVar, "object");
                throw null;
            }
            jsonObject = new JsonObject(linkedHashMap);
        }
        this.q--;
        return jsonObject;
    }

    public JsonArray c() {
        mh mhVar = (mh) this.r;
        byte g = mhVar.g();
        if (mhVar.D() == 4) {
            mh.q(mhVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (mhVar.d()) {
            arrayList.add(b());
            g = mhVar.g();
            if (g != 4) {
                boolean z = g == 9;
                int i = mhVar.b;
                if (!z) {
                    mh.q(mhVar, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (g == 8) {
            mhVar.h((byte) 9);
        } else if (g == 4) {
            xc.F(mhVar, "array");
            throw null;
        }
        return new JsonArray(arrayList);
    }

    public JsonPrimitive d(boolean z) {
        mh mhVar = (mh) this.r;
        String l = (this.p || !z) ? mhVar.l() : mhVar.k();
        return (z || !ef0.J(l, "null")) ? new oh0(l, z, null) : JsonNull.INSTANCE;
    }

    @Override // defpackage.hn1
    public void k() {
        this.p = true;
    }

    @Override // defpackage.hn1
    public void p() {
        super/*android.view.View*/.setVisibility(0);
        this.p = false;
    }

    @Override // defpackage.hn1
    public void r() {
        if (this.p) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.r;
        actionBarContextView.u = null;
        super/*android.view.View*/.setVisibility(this.q);
    }

    public e(ActionBarContextView actionBarContextView) {
        this.r = actionBarContextView;
        this.p = false;
    }
}
