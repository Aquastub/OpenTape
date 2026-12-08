package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class aq0 extends ww {
    public final int B;
    public final int C;
    public rp0 D;
    public sp0 E;

    public aq0(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.B = 21;
            this.C = 22;
        } else {
            this.B = 22;
            this.C = 21;
        }
    }

    @Override // defpackage.ww, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        jp0 jp0Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.D != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                jp0Var = (jp0) headerViewListAdapter.getWrappedAdapter();
            } else {
                jp0Var = (jp0) adapter;
                i = 0;
            }
            sp0 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= jp0Var.getCount()) ? null : jp0Var.getItem(i2);
            sp0 sp0Var = this.E;
            if (sp0Var != item) {
                mp0 mp0Var = jp0Var.a;
                if (sp0Var != null) {
                    this.D.c(mp0Var, sp0Var);
                }
                this.E = item;
                if (item != null) {
                    this.D.h(mp0Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.B) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.C) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (jp0) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (jp0) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(rp0 rp0Var) {
        this.D = rp0Var;
    }

    @Override // defpackage.ww, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
