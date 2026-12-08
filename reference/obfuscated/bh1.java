package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bh1 extends TouchDelegate {
    public final ArrayList a;
    public final ArrayList b;
    public TouchDelegate c;

    public bh1(ViewGroup viewGroup) {
        super(new Rect(), viewGroup);
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.c = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b;
                if (i >= arrayList.size()) {
                    break;
                }
                View view = (View) this.a.get(i);
                if (view.getVisibility() == 0 && view.isEnabled()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    boolean onTouchEvent = ((TouchDelegate) arrayList.get(i)).onTouchEvent(obtain);
                    obtain.recycle();
                    if (onTouchEvent) {
                        this.c = (TouchDelegate) arrayList.get(i);
                        return true;
                    }
                }
                i++;
            }
        } else {
            TouchDelegate touchDelegate = this.c;
            if (touchDelegate != null) {
                boolean onTouchEvent2 = touchDelegate.onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1 && actionMasked != 3) {
                    return onTouchEvent2;
                }
                this.c = null;
                return onTouchEvent2;
            }
        }
        return false;
    }
}
