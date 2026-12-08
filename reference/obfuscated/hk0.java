package defpackage;

import android.view.View;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.g;
import com.google.protobuf.DescriptorProtos;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hk0 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.k.size();
        View view2 = null;
        int i = DescriptorProtos.Edition.EDITION_MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((g) this.k.get(i2)).itemView;
            c11 c11Var = (c11) view3.getLayoutParams();
            if (view3 != view && !c11Var.a.isRemoved() && (layoutPosition = (c11Var.a.getLayoutPosition() - this.d) * this.e) >= 0 && layoutPosition < i) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((c11) view2.getLayoutParams()).a.getLayoutPosition();
        }
    }

    public final View b(f fVar) {
        List list = this.k;
        if (list == null) {
            View view = fVar.k(this.d, Long.MAX_VALUE).itemView;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((g) this.k.get(i)).itemView;
            c11 c11Var = (c11) view2.getLayoutParams();
            if (!c11Var.a.isRemoved() && this.d == c11Var.a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
