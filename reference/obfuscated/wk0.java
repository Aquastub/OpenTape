package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.owner.tapee.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wk0 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ xk0 b;

    public wk0(xk0 xk0Var) {
        this.b = xk0Var;
        a();
    }

    public final void a() {
        mp0 mp0Var = this.b.r;
        sp0 sp0Var = mp0Var.v;
        if (sp0Var != null) {
            mp0Var.i();
            ArrayList arrayList = mp0Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((sp0) arrayList.get(i)) == sp0Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final sp0 getItem(int i) {
        xk0 xk0Var = this.b;
        mp0 mp0Var = xk0Var.r;
        mp0Var.i();
        ArrayList arrayList = mp0Var.j;
        xk0Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (sp0) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        xk0 xk0Var = this.b;
        mp0 mp0Var = xk0Var.r;
        mp0Var.i();
        int size = mp0Var.j.size();
        xk0Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.q.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((fq0) view).b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
