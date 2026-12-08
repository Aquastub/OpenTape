package defpackage;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y10 extends c {
    public final String[] a;
    public final int[] b;
    public final int[] c;
    public final int[] d;
    public final boolean[] e;
    public final boolean[] f;
    public final zm0 g;
    public int h;
    public boolean i;
    public RecyclerView j;
    public final yf k = new yf(this, 1);

    public y10(MainActivity mainActivity, zm0 zm0Var) {
        this.g = zm0Var;
        String[] strArr = j20.a;
        this.a = strArr;
        this.b = new int[strArr.length];
        this.c = new int[strArr.length];
        this.d = new int[strArr.length];
        this.e = new boolean[strArr.length];
        this.f = new boolean[strArr.length];
        List asList = Arrays.asList(j20.d);
        Resources resources = mainActivity.getResources();
        String packageName = mainActivity.getPackageName();
        for (int i = 0; i < this.a.length; i++) {
            this.b[i] = resources.getIdentifier("thumb_" + this.a[i], "drawable", packageName);
            this.c[i] = resources.getIdentifier(fo.s(new StringBuilder("thumb_"), this.a[i], "_port"), "drawable", packageName);
            this.d[i] = resources.getIdentifier("title_" + this.a[i], "drawable", packageName);
            this.e[i] = asList.contains(this.a[i]);
            this.f[i] = fz.b(this.a[i]);
        }
    }

    public final void a() {
        int i = 0;
        boolean z = false;
        while (true) {
            String[] strArr = this.a;
            if (i >= strArr.length) {
                break;
            }
            boolean b = fz.b(strArr[i]);
            boolean[] zArr = this.f;
            if (b != zArr[i]) {
                zArr[i] = b;
                z = true;
            }
            i++;
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return j20.a.length;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.j = recyclerView;
        recyclerView.addOnLayoutChangeListener(this.k);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        int i2;
        int width;
        int round;
        RecyclerView recyclerView;
        x10 x10Var = (x10) gVar;
        if (!this.i || (i2 = this.c[i]) == 0) {
            i2 = this.b[i];
        }
        ImageView imageView = x10Var.a;
        TextView textView = x10Var.c;
        ImageView imageView2 = x10Var.d;
        if (i2 == 0) {
            i2 = R.drawable.thumb_placeholder;
        }
        imageView.setImageResource(i2);
        String str = j20.b[i];
        int i3 = this.d[i];
        boolean z = i3 != 0;
        if (z) {
            imageView2.setImageResource(i3);
        }
        int i4 = 8;
        imageView2.setVisibility(z ? 0 : 8);
        textView.setText(str);
        textView.setVisibility(z ? 8 : 0);
        x10Var.itemView.setContentDescription(str);
        View view = x10Var.b;
        if (this.e[i] && !this.f[i]) {
            i4 = 0;
        }
        view.setVisibility(i4);
        x10Var.itemView.setBackgroundResource(i == this.h ? R.drawable.filter_item_selected : 0);
        View view2 = x10Var.itemView;
        c11 c11Var = (c11) view2.getLayoutParams();
        float f = view2.getResources().getDisplayMetrics().density;
        int round2 = Math.round(3.0f * f);
        View view3 = x10Var.e;
        dm dmVar = (dm) view3.getLayoutParams();
        if (!this.i || (recyclerView = this.j) == null) {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                width = 0;
            } else {
                int width2 = recyclerView2.getWidth();
                RecyclerView recyclerView3 = this.j;
                width = width2 > 0 ? recyclerView3.getWidth() : recyclerView3.getMeasuredWidth();
            }
            RecyclerView recyclerView4 = this.j;
            int paddingRight = ((width - (recyclerView4 == null ? 0 : this.j.getPaddingRight() + recyclerView4.getPaddingLeft())) - view2.getPaddingLeft()) - view2.getPaddingRight();
            round = paddingRight > 0 ? (paddingRight * 3) / 4 : Math.round(f * 80.0f);
            ((ViewGroup.MarginLayoutParams) c11Var).width = -1;
            ((ViewGroup.MarginLayoutParams) c11Var).height = -2;
            c11Var.setMargins(0, round2, 0, round2);
            dmVar.G = "H,4:3";
        } else {
            int height = recyclerView.getHeight();
            RecyclerView recyclerView5 = this.j;
            round = ((((height > 0 ? recyclerView5.getHeight() : recyclerView5.getMeasuredHeight()) - this.j.getPaddingTop()) - this.j.getPaddingBottom()) - view2.getPaddingTop()) - view2.getPaddingBottom();
            if (round <= 0) {
                round = Math.round(f * 120.0f);
            }
            ((ViewGroup.MarginLayoutParams) c11Var).width = view2.getPaddingRight() + view2.getPaddingLeft() + ((round * 3) / 4);
            ((ViewGroup.MarginLayoutParams) c11Var).height = -1;
            c11Var.setMargins(round2, 0, round2, 0);
            dmVar.G = "W,3:4";
        }
        view3.setLayoutParams(dmVar);
        view2.setLayoutParams(c11Var);
        imageView2.setMaxHeight(Math.max(1, round / 3));
        x10Var.itemView.setOnClickListener(new hq(2, this, x10Var));
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new x10(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_filter, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.c
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.k);
        this.j = null;
    }
}
