package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jp0 extends BaseAdapter {
    public final mp0 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public jp0(mp0 mp0Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = mp0Var;
        this.f = i;
        a();
    }

    public final void a() {
        mp0 mp0Var = this.a;
        sp0 sp0Var = mp0Var.v;
        if (sp0Var != null) {
            mp0Var.i();
            ArrayList arrayList = mp0Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((sp0) arrayList.get(i)) == sp0Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final sp0 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        mp0 mp0Var = this.a;
        if (z) {
            mp0Var.i();
            l = mp0Var.j;
        } else {
            l = mp0Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (sp0) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        mp0 mp0Var = this.a;
        if (z) {
            mp0Var.i();
            l = mp0Var.j;
        } else {
            l = mp0Var.l();
        }
        return this.b < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        fq0 fq0Var = (fq0) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        fq0Var.b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
