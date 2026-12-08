package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tj extends hd1 implements s80 {
    public mg p;
    public byte[] q;
    public int r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ t30[] v;
    public final /* synthetic */ d80 w;
    public final /* synthetic */ t80 x;
    public final /* synthetic */ v30 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(t30[] t30VarArr, d80 d80Var, t80 t80Var, v30 v30Var, rn rnVar) {
        super(2, rnVar);
        this.v = t30VarArr;
        this.w = d80Var;
        this.x = t80Var;
        this.y = v30Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        tj tjVar = new tj(this.v, this.w, this.x, this.y, rnVar);
        tjVar.u = obj;
        return tjVar;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((tj) create((uo) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00da, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dc, code lost:
    
        r13 = (java.lang.Object[]) r19.w.invoke();
        r14 = r19.y;
        r15 = r19.x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e8, code lost:
    
        if (r13 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ea, code lost:
    
        r19.u = r10;
        r19.p = r11;
        r19.q = r2;
        r19.r = r9;
        r19.s = r12;
        r19.t = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fa, code lost:
    
        if (r15.invoke(r14, r10, r19) != r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fd, code lost:
    
        defpackage.na.e0(0, 0, 14, r10, r13);
        r19.u = r10;
        r19.p = r11;
        r19.q = r2;
        r19.r = r9;
        r19.s = r12;
        r19.t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0112, code lost:
    
        if (r15.invoke(r14, r13, r19) != r8) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00a9, code lost:
    
        if (r13 == r8) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fa -> B:8:0x0097). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0112 -> B:7:0x0115). Please report as a decompilation issue!!! */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
