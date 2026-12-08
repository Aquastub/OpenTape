package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.view.SurfaceHolder;
import com.owner.tapee.R;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d8 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public static boolean a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i) {
        int c = hf1.c(context, R.attr.colorControlHighlight);
        int b = hf1.b(context, R.attr.colorButtonNormal);
        int[] iArr = hf1.b;
        int[] iArr2 = hf1.d;
        int c2 = pj.c(c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, hf1.c, hf1.f}, new int[]{b, c2, pj.c(c, i), i});
    }

    public static String e(int i, String str) {
        String str2;
        StringBuilder w = ev.w(str, " failed: ");
        switch (i) {
            case 12288:
                str2 = "EGL_SUCCESS";
                break;
            case 12289:
                str2 = "EGL_NOT_INITIALIZED";
                break;
            case 12290:
                str2 = "EGL_BAD_ACCESS";
                break;
            case 12291:
                str2 = "EGL_BAD_ALLOC";
                break;
            case 12292:
                str2 = "EGL_BAD_ATTRIBUTE";
                break;
            case 12293:
                str2 = "EGL_BAD_CONFIG";
                break;
            case 12294:
                str2 = "EGL_BAD_CONTEXT";
                break;
            case 12295:
                str2 = "EGL_BAD_CURRENT_SURFACE";
                break;
            case 12296:
                str2 = "EGL_BAD_DISPLAY";
                break;
            case 12297:
                str2 = "EGL_BAD_MATCH";
                break;
            case 12298:
                str2 = "EGL_BAD_NATIVE_PIXMAP";
                break;
            case 12299:
                str2 = "EGL_BAD_NATIVE_WINDOW";
                break;
            case 12300:
                str2 = "EGL_BAD_PARAMETER";
                break;
            case 12301:
                str2 = "EGL_BAD_SURFACE";
                break;
            case 12302:
                str2 = "EGL_CONTEXT_LOST";
                break;
            default:
                str2 = "0x" + Integer.toHexString(i);
                break;
        }
        w.append(str2);
        return w.toString();
    }

    public static LayerDrawable f(b31 b31Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable c = b31Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable c2 = b31Var.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c instanceof BitmapDrawable) && c.getIntrinsicWidth() == dimensionPixelSize && c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c2 instanceof BitmapDrawable) && c2.getIntrinsicWidth() == dimensionPixelSize && c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void h(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = e8.b;
        }
        mutate.setColorFilter(e8.c(i, mode));
    }

    public boolean c() {
        if (((EGL10) this.b) == null) {
            t0.r("egl not initialized");
            return false;
        }
        if (((EGLDisplay) this.c) == null) {
            t0.r("eglDisplay not initialized");
            return false;
        }
        if (((EGLConfig) this.e) == null) {
            t0.r("mEglConfig not initialized");
            return false;
        }
        d();
        r90 r90Var = (r90) ((WeakReference) this.a).get();
        EGLSurface eGLSurface = null;
        if (r90Var != null) {
            l90 l90Var = r90Var.w;
            EGL10 egl10 = (EGL10) this.b;
            EGLDisplay eGLDisplay = (EGLDisplay) this.c;
            EGLConfig eGLConfig = (EGLConfig) this.e;
            SurfaceHolder holder = r90Var.getHolder();
            ((po) l90Var).getClass();
            try {
                eGLSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, holder, null);
            } catch (IllegalArgumentException e) {
                Log.e("GLSurfaceView", "eglCreateWindowSurface", e);
            }
            this.d = eGLSurface;
        } else {
            this.d = null;
        }
        EGLSurface eGLSurface2 = (EGLSurface) this.d;
        if (eGLSurface2 == null || eGLSurface2 == EGL10.EGL_NO_SURFACE) {
            if (((EGL10) this.b).eglGetError() == 12299) {
                Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
            }
            return false;
        }
        if (((EGL10) this.b).eglMakeCurrent((EGLDisplay) this.c, eGLSurface2, eGLSurface2, (EGLContext) this.f)) {
            return true;
        }
        Log.w("EGLHelper", e(((EGL10) this.b).eglGetError(), "eglMakeCurrent"));
        return false;
    }

    public void d() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = (EGLSurface) this.d;
        if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            return;
        }
        ((EGL10) this.b).eglMakeCurrent((EGLDisplay) this.c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        r90 r90Var = (r90) ((WeakReference) this.a).get();
        if (r90Var != null) {
            l90 l90Var = r90Var.w;
            EGL10 egl10 = (EGL10) this.b;
            EGLDisplay eGLDisplay = (EGLDisplay) this.c;
            EGLSurface eGLSurface3 = (EGLSurface) this.d;
            ((po) l90Var).getClass();
            egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
        }
        this.d = null;
    }

    public ColorStateList g(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return kr1.u(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return kr1.u(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, hf1.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return b(context, hf1.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return kr1.u(context, R.color.abc_tint_spinner);
            }
            if (a((int[]) this.b, i)) {
                return hf1.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.e, i)) {
                return kr1.u(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.f, i)) {
                return kr1.u(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return kr1.u(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = hf1.d(context, R.attr.colorSwitchThumbNormal);
        if (d == null || !d.isStateful()) {
            iArr[0] = hf1.b;
            iArr2[0] = hf1.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = hf1.e;
            iArr2[1] = hf1.c(context, R.attr.colorControlActivated);
            iArr[2] = hf1.f;
            iArr2[2] = hf1.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = hf1.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = hf1.e;
            iArr2[1] = hf1.c(context, R.attr.colorControlActivated);
            iArr[2] = hf1.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void i() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.b = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c = eglGetDisplay;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            t0.r("eglGetDisplay failed");
            return;
        }
        if (!((EGL10) this.b).eglInitialize(eglGetDisplay, new int[2])) {
            t0.r("eglInitialize failed");
            return;
        }
        r90 r90Var = (r90) ((WeakReference) this.a).get();
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        if (r90Var == null) {
            this.e = null;
            this.f = null;
        } else {
            EGLConfig a = r90Var.u.a((EGL10) this.b, (EGLDisplay) this.c);
            this.e = a;
            k90 k90Var = r90Var.v;
            EGL10 egl102 = (EGL10) this.b;
            EGLDisplay eGLDisplay = (EGLDisplay) this.c;
            i90 i90Var = (i90) k90Var;
            i90Var.getClass();
            int i = i90Var.a.y;
            int[] iArr = {12440, i, 12344};
            if (i == 0) {
                iArr = null;
            }
            this.f = egl102.eglCreateContext(eGLDisplay, a, eGLContext, iArr);
        }
        EGLContext eGLContext2 = (EGLContext) this.f;
        if (eGLContext2 != null && eGLContext2 != eGLContext) {
            this.d = null;
        } else {
            this.f = null;
            t0.r(e(((EGL10) this.b).eglGetError(), "createContext"));
        }
    }
}
