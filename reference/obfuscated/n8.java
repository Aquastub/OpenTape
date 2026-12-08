package defpackage;

import android.R;
import android.animation.Animator;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.opengl.EGL14;
import android.opengl.EGL15;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.EGLSync;
import android.opengl.GLES20;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.recyclerview.widget.g;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.firebase.perf.application.FragmentStateMonitor;
import com.google.firebase.perf.application.FrameMetricsRecorder;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.Optional;
import com.google.firebase.perf.util.ScreenTraceUtil;
import com.unity3d.services.UnityAdsConstants;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class n8 implements q2, uf, zu, ly, bx0, yc1 {
    public static final int[] s = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final long[] t = {12344};
    public static volatile boolean u;
    public static final dv0 v;
    public static final cv0 w;
    public final /* synthetic */ int p;
    public Object q;
    public Object r;

    static {
        int i = 18;
        v = new dv0(i);
        w = new cv0(i);
    }

    public n8(Map map) {
        this.p = 23;
        this.q = map;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (ef1 ef1Var : map.keySet()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : ((Map) map.get(ef1Var)).entrySet()) {
                Object value = entry.getValue();
                Object value2 = entry.getValue();
                Object key = entry.getKey();
                bi biVar = k91.a;
                hashMap2.put(value, new AbstractMap.SimpleImmutableEntry(value2, key));
            }
            ArrayList arrayList2 = new ArrayList(hashMap2.values());
            Collections.sort(arrayList2, k91.a);
            hashMap.put(ef1Var, arrayList2);
            arrayList.addAll(arrayList2);
            hashMap.put(null, arrayList);
        }
        Collections.sort(arrayList, k91.a);
        this.r = hashMap;
    }

    public static int F(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public static n8 l() {
        EGLSync eglCreateSync;
        long nativeHandle;
        if (!u && Build.VERSION.SDK_INT >= 29) {
            int i = 1;
            try {
                EGLDisplay eglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
                if (eglGetCurrentDisplay != null && eglGetCurrentDisplay != EGL14.EGL_NO_DISPLAY) {
                    eglCreateSync = EGL15.eglCreateSync(eglGetCurrentDisplay, 12537, t, 0);
                    if (eglCreateSync != null) {
                        nativeHandle = eglCreateSync.getNativeHandle();
                        if (nativeHandle != 0) {
                            GLES20.glFlush();
                            return new n8(i, eglGetCurrentDisplay, eglCreateSync);
                        }
                    }
                    u = true;
                    Log.w("GpuFence", "eglCreateSync failed (0x" + Integer.toHexString(EGL14.eglGetError()) + "), falling back to glFinish");
                    return null;
                }
            } catch (Throwable th) {
                u = true;
                Log.w("GpuFence", "EGL fence unavailable, falling back to glFinish", th);
            }
        }
        return null;
    }

    public void A(int i) {
        int[] iArr = (int[]) this.q;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.q = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.q = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.q;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View B(int i, int i2, int i3, int i4) {
        View u2;
        bm1 bm1Var = (bm1) this.r;
        a11 a11Var = (a11) this.q;
        int d = a11Var.d();
        int c = a11Var.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            switch (a11Var.a) {
                case 0:
                    u2 = a11Var.b.u(i);
                    break;
                default:
                    u2 = a11Var.b.u(i);
                    break;
            }
            int b = a11Var.b(u2);
            int a = a11Var.a(u2);
            bm1Var.b = d;
            bm1Var.c = c;
            bm1Var.d = b;
            bm1Var.e = a;
            if (i3 != 0) {
                bm1Var.a = i3;
                if (bm1Var.a()) {
                    return u2;
                }
            }
            if (i4 != 0) {
                bm1Var.a = i4;
                if (bm1Var.a()) {
                    view = u2;
                }
            }
            i += i5;
        }
        return view;
    }

    public ArrayList C(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.q;
        z31 j = z31.j(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            j.y0(1);
        } else {
            j.a0(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.isNull(0) ? null : query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            j.k();
        }
    }

    public KeyListener D(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((n8) ((io1) this.r).q).getClass();
        if (keyListener instanceof ky) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ky(keyListener);
    }

    public Long E(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.q;
        z31 j = z31.j(1, "SELECT long_value FROM Preference where `key`=?");
        j.a0(1, str);
        workDatabase_Impl.assertNotSuspendingTransaction();
        Long l = null;
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            if (query.moveToFirst() && !query.isNull(0)) {
                l = Long.valueOf(query.getLong(0));
            }
            return l;
        } finally {
            query.close();
            j.k();
        }
    }

    public void G(ax0 ax0Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.q;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((av) this.r).insert(ax0Var);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public void H() {
        ((SparseIntArray) this.q).clear();
    }

    public boolean I(View view) {
        bm1 bm1Var = (bm1) this.r;
        a11 a11Var = (a11) this.q;
        int d = a11Var.d();
        int c = a11Var.c();
        int b = a11Var.b(view);
        int a = a11Var.a(view);
        bm1Var.b = d;
        bm1Var.c = c;
        bm1Var.d = b;
        bm1Var.e = a;
        bm1Var.a = 24579;
        return bm1Var.a();
    }

    public void J(AttributeSet attributeSet, int i) {
        switch (this.p) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.q;
                t9 q = t9.q(absSeekBar.getContext(), attributeSet, s, i);
                Drawable l = q.l(0);
                if (l != null) {
                    if (l instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) l;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable Y = Y(animationDrawable.getFrame(i2), true);
                            Y.setLevel(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                            animationDrawable2.addFrame(Y, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                        l = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(l);
                }
                Drawable l2 = q.l(1);
                if (l2 != null) {
                    absSeekBar.setProgressDrawable(Y(l2, false));
                }
                q.t();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.q).getContext().obtainStyledAttributes(attributeSet, sz0.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    W(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public void K() {
        y4 y4Var = (y4) this.q;
        EGLSurface eGLSurface = (EGLSurface) this.r;
        y4Var.getClass();
        if (eGLSurface == null || eGLSurface == EGL14.EGL_NO_SURFACE) {
            if (EGL14.eglGetError() == 12299) {
                Log.e("EGLEnvironment", "makeCurrent:returned EGL_BAD_NATIVE_WINDOW.");
            }
        } else {
            if (EGL14.eglMakeCurrent((EGLDisplay) y4Var.r, eGLSurface, eGLSurface, (EGLContext) y4Var.q)) {
                EGL14.eglSwapInterval((EGLDisplay) y4Var.r, 0);
                return;
            }
            Log.w("EGLEnvironment", "eglMakeCurrent:" + EGL14.eglGetError());
        }
    }

    public void L(zu0 zu0Var) {
        boolean z;
        pr0 pr0Var = (pr0) this.q;
        synchronized (pr0Var.a) {
            z = pr0Var.f == pr0.k;
            pr0Var.f = zu0Var;
        }
        if (z) {
            y9 M = y9.M();
            ab abVar = pr0Var.j;
            hu huVar = M.g;
            if (huVar.i == null) {
                synchronized (huVar.g) {
                    try {
                        if (huVar.i == null) {
                            huVar.i = hu.M(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            huVar.i.post(abVar);
        }
        if (zu0Var instanceof dv0) {
            ((f81) this.r).h((dv0) zu0Var);
        } else if (zu0Var instanceof bv0) {
            ((f81) this.r).i(((bv0) zu0Var).s);
        }
    }

    public void M(int i, int i2) {
        int[] iArr = (int[]) this.q;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        A(i3);
        int[] iArr2 = (int[]) this.q;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.q, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.r;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qa1 qa1Var = (qa1) ((ArrayList) this.r).get(size);
            int i4 = qa1Var.p;
            if (i4 >= i) {
                qa1Var.p = i4 + i2;
            }
        }
    }

    public void N(int i, int i2) {
        int[] iArr = (int[]) this.q;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        A(i3);
        int[] iArr2 = (int[]) this.q;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.q;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.r;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qa1 qa1Var = (qa1) ((ArrayList) this.r).get(size);
            int i4 = qa1Var.p;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.r).remove(size);
                } else {
                    qa1Var.p = i4 - i2;
                }
            }
        }
    }

    public hy O(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        io1 io1Var = (io1) this.r;
        if (inputConnection == null) {
            io1Var.getClass();
            inputConnection2 = null;
        } else {
            n8 n8Var = (n8) io1Var.q;
            n8Var.getClass();
            if (!(inputConnection instanceof hy)) {
                inputConnection = new hy(editorInfo, inputConnection, (EditText) n8Var.q);
            }
            inputConnection2 = inputConnection;
        }
        return (hy) inputConnection2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void P(s50 s50Var) {
        v21 v21Var = (v21) this.r;
        u70 u70Var = (u70) this.q;
        int i = s50Var.b;
        boolean z = false;
        Object[] objArr = 0;
        if (i != 0) {
            v21Var.execute(new ne(i, (int) (objArr == true ? 1 : 0), (Object) u70Var));
        } else {
            v21Var.execute(new k2(4, u70Var, s50Var.a, z));
        }
    }

    public hs0 Q(g gVar, int i) {
        vm1 vm1Var;
        hs0 hs0Var;
        j91 j91Var = (j91) this.q;
        int d = j91Var.d(gVar);
        if (d >= 0 && (vm1Var = (vm1) j91Var.i(d)) != null) {
            int i2 = vm1Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                vm1Var.a = i3;
                if (i == 4) {
                    hs0Var = vm1Var.b;
                } else if (i == 8) {
                    hs0Var = vm1Var.c;
                } else {
                    t0.k("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    j91Var.g(d);
                    vm1Var.a = 0;
                    vm1Var.b = null;
                    vm1Var.c = null;
                    vm1.d.c(vm1Var);
                }
                return hs0Var;
            }
        }
        return null;
    }

    public void R() {
        try {
            EGL15.eglDestroySync((EGLDisplay) this.q, (EGLSync) this.r);
        } catch (Throwable unused) {
        }
    }

    public xa1 S(cr1 cr1Var) {
        xa1 xa1Var;
        synchronized (this.q) {
            xa1Var = (xa1) ((LinkedHashMap) this.r).remove(cr1Var);
        }
        return xa1Var;
    }

    public List T(String str) {
        List Z0;
        str.getClass();
        synchronized (this.q) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.r;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (ef0.J(((cr1) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.r).remove((cr1) it.next());
                }
                Z0 = fj.Z0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return Z0;
    }

    public void U(g gVar) {
        vm1 vm1Var = (vm1) ((j91) this.q).get(gVar);
        if (vm1Var == null) {
            return;
        }
        vm1Var.a &= -2;
    }

    public void V(g gVar) {
        im0 im0Var = (im0) this.r;
        int e = im0Var.e() - 1;
        while (true) {
            if (e < 0) {
                break;
            }
            if (gVar == im0Var.f(e)) {
                Object[] objArr = im0Var.r;
                Object obj = objArr[e];
                Object obj2 = qd.h;
                if (obj != obj2) {
                    objArr[e] = obj2;
                    im0Var.p = true;
                }
            } else {
                e--;
            }
        }
        vm1 vm1Var = (vm1) ((j91) this.q).remove(gVar);
        if (vm1Var != null) {
            vm1Var.a = 0;
            vm1Var.b = null;
            vm1Var.c = null;
            vm1.d.c(vm1Var);
        }
    }

    public void W(boolean z) {
        ry ryVar = (ry) ((n8) ((io1) this.r).q).r;
        if (ryVar.r != z) {
            if (ryVar.q != null) {
                ay a = ay.a();
                qy qyVar = ryVar.q;
                a.getClass();
                kr1.j(qyVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(qyVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            ryVar.r = z;
            if (z) {
                ry.a(ryVar.p, ay.a().b());
            }
        }
    }

    public void X(int i, int i2, int i3, int i4) {
        xf xfVar = (xf) this.r;
        xfVar.s.set(i, i2, i3, i4);
        Rect rect = xfVar.r;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public Drawable Y(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.r) == null) {
                this.r = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = Y(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public xa1 Z(cr1 cr1Var) {
        xa1 xa1Var;
        synchronized (this.q) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.r;
                Object obj = linkedHashMap.get(cr1Var);
                if (obj == null) {
                    obj = new xa1(cr1Var);
                    linkedHashMap.put(cr1Var, obj);
                }
                xa1Var = (xa1) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xa1Var;
    }

    @Override // defpackage.q2
    public boolean a(r2 r2Var, MenuItem menuItem) {
        return ((q2) this.q).a(r2Var, menuItem);
    }

    public void a0() {
        int eglClientWaitSync;
        try {
            eglClientWaitSync = EGL15.eglClientWaitSync((EGLDisplay) this.q, (EGLSync) this.r, 0, 250000000L);
            if (eglClientWaitSync != 12534) {
                u = true;
                Log.w("GpuFence", "eglClientWaitSync returned 0x" + Integer.toHexString(eglClientWaitSync) + ", falling back to glFinish");
            }
        } catch (Throwable th) {
            u = true;
            Log.w("GpuFence", "EGL fence wait failed, falling back to glFinish", th);
        }
        R();
    }

    @Override // defpackage.q2
    public void b(r2 r2Var) {
        ((q2) this.q).b(r2Var);
        z7 z7Var = (z7) this.r;
        if (z7Var.L != null) {
            z7Var.A.getDecorView().removeCallbacks(z7Var.M);
        }
        if (z7Var.K != null) {
            gn1 gn1Var = z7Var.N;
            if (gn1Var != null) {
                gn1Var.b();
            }
            gn1 a = pm1.a(z7Var.K);
            a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            z7Var.N = a;
            a.d(new r7(this, 2));
        }
        z7Var.C.onSupportActionModeFinished(z7Var.J);
        z7Var.J = null;
        ViewGroup viewGroup = z7Var.P;
        WeakHashMap weakHashMap = pm1.a;
        viewGroup.requestApplyInsets();
        z7Var.J();
    }

    @Override // defpackage.ly
    public Object c() {
        return (kk1) this.q;
    }

    @Override // defpackage.q2
    public boolean d(r2 r2Var, Menu menu) {
        return ((q2) this.q).d(r2Var, menu);
    }

    @Override // defpackage.q2
    public boolean e(r2 r2Var, Menu menu) {
        ViewGroup viewGroup = ((z7) this.r).P;
        WeakHashMap weakHashMap = pm1.a;
        viewGroup.requestApplyInsets();
        return ((q2) this.q).e(r2Var, menu);
    }

    @Override // defpackage.ly
    public boolean f(CharSequence charSequence, int i, int i2, wi1 wi1Var) {
        if ((wi1Var.c & 4) > 0) {
            return true;
        }
        if (((kk1) this.q) == null) {
            this.q = new kk1(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((po) this.r).getClass();
        ((kk1) this.q).setSpan(new xi1(wi1Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.yc1
    public String g() {
        return (String) this.q;
    }

    public void h(g gVar, hs0 hs0Var) {
        j91 j91Var = (j91) this.q;
        vm1 vm1Var = (vm1) j91Var.get(gVar);
        if (vm1Var == null) {
            vm1Var = vm1.a();
            j91Var.put(gVar, vm1Var);
        }
        vm1Var.c = hs0Var;
        vm1Var.a |= 8;
    }

    @Override // defpackage.yc1
    public void i(xc1 xc1Var) {
        us1.i(xc1Var, (Object[]) this.r);
    }

    public void j() {
        int[] iArr = (int[]) this.q;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.r = null;
    }

    public boolean k(cr1 cr1Var) {
        boolean containsKey;
        synchronized (this.q) {
            containsKey = ((LinkedHashMap) this.r).containsKey(cr1Var);
        }
        return containsKey;
    }

    public void m(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void n(boolean z) {
        c70 c70Var = (c70) this.r;
        g7 g7Var = c70Var.u.x;
        h60 h60Var = c70Var.w;
        if (h60Var != null) {
            h60Var.i().m.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void o(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    @Override // defpackage.uf
    public void onCancel() {
        ((Animator) this.q).end();
        if (c70.G(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((ja1) this.r) + " has been canceled.");
        }
    }

    public void p(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void q(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void r(h60 h60Var, boolean z) {
        Optional optional;
        h60 h60Var2 = ((c70) this.r).w;
        if (h60Var2 != null) {
            h60Var2.i().m.r(h60Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
            AndroidLogger androidLogger = FragmentStateMonitor.f;
            androidLogger.b("FragmentMonitor %s.onFragmentPaused ", h60Var.getClass().getSimpleName());
            WeakHashMap weakHashMap = fragmentStateMonitor.a;
            if (weakHashMap.containsKey(h60Var)) {
                Trace trace = (Trace) weakHashMap.get(h60Var);
                weakHashMap.remove(h60Var);
                FrameMetricsRecorder frameMetricsRecorder = fragmentStateMonitor.e;
                HashMap hashMap = frameMetricsRecorder.c;
                AndroidLogger androidLogger2 = FrameMetricsRecorder.e;
                if (!frameMetricsRecorder.d) {
                    androidLogger2.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
                    optional = new Optional();
                } else if (hashMap.containsKey(h60Var)) {
                    FrameMetricsCalculator.PerfFrameMetrics perfFrameMetrics = (FrameMetricsCalculator.PerfFrameMetrics) hashMap.remove(h60Var);
                    Optional a = frameMetricsRecorder.a();
                    if (a.b()) {
                        FrameMetricsCalculator.PerfFrameMetrics perfFrameMetrics2 = (FrameMetricsCalculator.PerfFrameMetrics) a.a();
                        optional = new Optional(new FrameMetricsCalculator.PerfFrameMetrics(perfFrameMetrics2.a - perfFrameMetrics.a, perfFrameMetrics2.b - perfFrameMetrics.b, perfFrameMetrics2.c - perfFrameMetrics.c));
                    } else {
                        androidLogger2.b("stopFragment(%s): snapshot() failed", h60Var.getClass().getSimpleName());
                        optional = new Optional();
                    }
                } else {
                    androidLogger2.b("Sub-recording associated with key %s was not started or does not exist", h60Var.getClass().getSimpleName());
                    optional = new Optional();
                }
                if (optional.b()) {
                    ScreenTraceUtil.a(trace, (FrameMetricsCalculator.PerfFrameMetrics) optional.a());
                    trace.stop();
                } else {
                    androidLogger.h("onFragmentPaused: recorder failed to trace %s", h60Var.getClass().getSimpleName());
                }
            } else {
                androidLogger.h("FragmentMonitor: missed a fragment trace from %s", h60Var.getClass().getSimpleName());
            }
        }
    }

    public void s(boolean z) {
        c70 c70Var = (c70) this.r;
        g7 g7Var = c70Var.u.x;
        h60 h60Var = c70Var.w;
        if (h60Var != null) {
            h60Var.i().m.s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void t(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.t(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public String toString() {
        switch (this.p) {
            case 22:
                String str = "[ ";
                if (((ba1) this.q) != null) {
                    for (int i = 0; i < 9; i++) {
                        StringBuilder u2 = fo.u(str);
                        u2.append(((ba1) this.q).w[i]);
                        u2.append(" ");
                        str = u2.toString();
                    }
                }
                StringBuilder w2 = ev.w(str, "] ");
                w2.append((ba1) this.q);
                return w2.toString();
            case 29:
                return "Bounds{lower=" + ((le0) this.q) + " upper=" + ((le0) this.r) + "}";
            default:
                return super.toString();
        }
    }

    public void u(h60 h60Var, boolean z) {
        h60 h60Var2 = ((c70) this.r).w;
        if (h60Var2 != null) {
            h60Var2.i().m.u(h60Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
            FragmentStateMonitor.f.b("FragmentMonitor %s.onFragmentResumed", h60Var.getClass().getSimpleName());
            Trace trace = new Trace("_st_".concat(h60Var.getClass().getSimpleName()), fragmentStateMonitor.c, fragmentStateMonitor.b, fragmentStateMonitor.d);
            trace.start();
            h60 h60Var3 = h60Var.K;
            trace.putAttribute("Parent_fragment", h60Var3 == null ? "No parent" : h60Var3.getClass().getSimpleName());
            if (h60Var.e() != null) {
                trace.putAttribute("Hosting_activity", h60Var.e().getClass().getSimpleName());
            }
            fragmentStateMonitor.a.put(h60Var, trace);
            FrameMetricsRecorder frameMetricsRecorder = fragmentStateMonitor.e;
            HashMap hashMap = frameMetricsRecorder.c;
            AndroidLogger androidLogger = FrameMetricsRecorder.e;
            if (!frameMetricsRecorder.d) {
                androidLogger.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            } else if (hashMap.containsKey(h60Var)) {
                androidLogger.b("Cannot start sub-recording because one is already ongoing with the key %s", h60Var.getClass().getSimpleName());
            } else {
                Optional a = frameMetricsRecorder.a();
                if (a.b()) {
                    hashMap.put(h60Var, (FrameMetricsCalculator.PerfFrameMetrics) a.a());
                } else {
                    androidLogger.b("startFragment(%s): snapshot() failed", h60Var.getClass().getSimpleName());
                }
            }
        }
    }

    public void v(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void w(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void x(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void y(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public void z(boolean z) {
        h60 h60Var = ((c70) this.r).w;
        if (h60Var != null) {
            h60Var.i().m.z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.q).iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (z) {
                r60Var.getClass();
            }
            FragmentStateMonitor fragmentStateMonitor = r60Var.a;
        }
    }

    public /* synthetic */ n8(int i, Object obj, Object obj2, boolean z) {
        this.p = i;
        this.r = obj;
        this.q = obj2;
    }

    public /* synthetic */ n8(int i, boolean z) {
        this.p = i;
    }

    public /* synthetic */ n8(Object obj, int i) {
        this.p = i;
        this.r = obj;
    }

    public n8(WorkDatabase_Impl workDatabase_Impl, int i) {
        this.p = i;
        switch (i) {
            case 21:
                this.q = workDatabase_Impl;
                this.r = new av(workDatabase_Impl, 1);
                break;
            default:
                this.q = workDatabase_Impl;
                this.r = new av(workDatabase_Impl, 0);
                break;
        }
    }

    public n8(y4 y4Var, Object obj) {
        this.p = 12;
        this.r = EGL14.EGL_NO_SURFACE;
        EGLSurface eGLSurface = null;
        if (!(obj instanceof SurfaceView) && !(obj instanceof Surface) && !(obj instanceof SurfaceHolder) && !(obj instanceof SurfaceTexture)) {
            t0.k("unsupported surface");
            throw null;
        }
        this.q = y4Var;
        try {
            eGLSurface = EGL14.eglCreateWindowSurface((EGLDisplay) y4Var.r, (EGLConfig) y4Var.p, obj, new int[]{12344}, 0);
        } catch (IllegalArgumentException e) {
            Log.e("EGLEnvironment", "eglCreateWindowSurface", e);
        }
        this.r = eGLSurface;
        EGL14.eglQuerySurface((EGLDisplay) ((y4) this.q).r, eGLSurface, 12375, new int[1], 0);
        EGL14.eglQuerySurface((EGLDisplay) ((y4) this.q).r, (EGLSurface) this.r, 12374, new int[1], 0);
    }

    public n8(int i) {
        this.p = i;
        switch (i) {
            case 18:
                this.q = new SparseIntArray();
                this.r = new SparseIntArray();
                break;
            case 26:
                this.q = new Object();
                this.r = new LinkedHashMap();
                break;
            case 28:
                this.q = new j91(0);
                this.r = new im0();
                break;
            default:
                this.q = new pr0();
                this.r = new f81();
                L(w);
                break;
        }
    }

    public n8(AbsSeekBar absSeekBar) {
        this.p = 0;
        this.q = absSeekBar;
    }

    public n8(EditText editText, int i) {
        this.p = i;
        switch (i) {
            case 13:
                this.q = editText;
                ry ryVar = new ry(editText);
                this.r = ryVar;
                editText.addTextChangedListener(ryVar);
                if (fy.b == null) {
                    synchronized (fy.a) {
                        try {
                            if (fy.b == null) {
                                fy fyVar = new fy();
                                try {
                                    fy.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, fy.class.getClassLoader());
                                } catch (Throwable unused) {
                                }
                                fy.b = fyVar;
                            }
                        } finally {
                        }
                    }
                }
                editText.setEditableFactory(fy.b);
                return;
            default:
                this.q = editText;
                this.r = new io1(editText);
                return;
        }
    }

    public n8(c70 c70Var) {
        this.p = 16;
        this.q = new CopyOnWriteArrayList();
        this.r = c70Var;
    }

    public n8(a11 a11Var) {
        this.p = 27;
        this.q = a11Var;
        bm1 bm1Var = new bm1();
        bm1Var.a = 0;
        this.r = bm1Var;
    }

    public n8(Animation animation) {
        this.p = 15;
        this.q = animation;
        this.r = null;
    }

    public n8(Animator animator) {
        this.p = 15;
        this.q = null;
        this.r = animator;
    }

    public n8(ArrayList arrayList, ArrayList arrayList2) {
        this.p = 17;
        int size = arrayList.size();
        this.q = new int[size];
        this.r = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.q)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.r)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public n8(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        this.p = 29;
        lowerBound = bounds.getLowerBound();
        this.q = le0.c(lowerBound);
        upperBound = bounds.getUpperBound();
        this.r = le0.c(upperBound);
    }

    public n8(int i, int i2) {
        this.p = 17;
        this.q = new int[]{i, i2};
        this.r = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
    }

    public n8(int i, int i2, int i3) {
        this.p = 17;
        this.q = new int[]{i, i2, i3};
        this.r = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};
    }

    public /* synthetic */ n8(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }
}
