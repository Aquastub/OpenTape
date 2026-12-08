package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ql1 extends hl1 {
    public static final PorterDuff.Mode y = PorterDuff.Mode.SRC_IN;
    public ol1 q;
    public PorterDuffColorFilter r;
    public ColorFilter s;
    public boolean t;
    public boolean u;
    public final float[] v;
    public final Matrix w;
    public final Rect x;

    public ql1() {
        this.u = true;
        this.v = new float[9];
        this.w = new Matrix();
        this.x = new Rect();
        ol1 ol1Var = new ol1();
        ol1Var.c = null;
        ol1Var.d = y;
        ol1Var.b = new nl1();
        this.q = ol1Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.p;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.x;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.s;
        if (colorFilter == null) {
            colorFilter = this.r;
        }
        Matrix matrix = this.w;
        canvas.getMatrix(matrix);
        float[] fArr = this.v;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || abs4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        ol1 ol1Var = this.q;
        Bitmap bitmap = ol1Var.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != ol1Var.f.getHeight()) {
            ol1Var.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            ol1Var.k = true;
        }
        boolean z = this.u;
        ol1 ol1Var2 = this.q;
        if (!z) {
            ol1Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(ol1Var2.f);
            nl1 nl1Var = ol1Var2.b;
            nl1Var.a(nl1Var.g, nl1.p, canvas2, min, min2);
        } else if (ol1Var2.k || ol1Var2.g != ol1Var2.c || ol1Var2.h != ol1Var2.d || ol1Var2.j != ol1Var2.e || ol1Var2.i != ol1Var2.b.getRootAlpha()) {
            ol1 ol1Var3 = this.q;
            ol1Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ol1Var3.f);
            nl1 nl1Var2 = ol1Var3.b;
            nl1Var2.a(nl1Var2.g, nl1.p, canvas3, min, min2);
            ol1 ol1Var4 = this.q;
            ol1Var4.g = ol1Var4.c;
            ol1Var4.h = ol1Var4.d;
            ol1Var4.i = ol1Var4.b.getRootAlpha();
            ol1Var4.j = ol1Var4.e;
            ol1Var4.k = false;
        }
        ol1 ol1Var5 = this.q;
        if (ol1Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (ol1Var5.l == null) {
                Paint paint2 = new Paint();
                ol1Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ol1Var5.l.setAlpha(ol1Var5.b.getRootAlpha());
            ol1Var5.l.setColorFilter(colorFilter);
            paint = ol1Var5.l;
        }
        canvas.drawBitmap(ol1Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.p;
        return drawable != null ? drawable.getAlpha() : this.q.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.p;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.q.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.p;
        return drawable != null ? drawable.getColorFilter() : this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.p != null) {
            return new pl1(this.p.getConstantState());
        }
        this.q.a = getChangingConfigurations();
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.p;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.q.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.p;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.q.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.p;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        char c;
        int i2;
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        ol1 ol1Var = this.q;
        ol1Var.b = new nl1();
        TypedArray M = xc.M(resources, theme, attributeSet, qd.a);
        ol1 ol1Var2 = this.q;
        nl1 nl1Var = ol1Var2.b;
        int i3 = !xc.C(xmlPullParser, "tintMode") ? -1 : M.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        ol1Var2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            M.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = M.getResources();
                int resourceId = M.getResourceId(1, 0);
                ThreadLocal threadLocal = oj.a;
                try {
                    colorStateList = oj.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ol1Var2.c = colorStateList2;
        }
        boolean z = ol1Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = M.getBoolean(5, z);
        }
        ol1Var2.e = z;
        float f = nl1Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = M.getFloat(7, f);
        }
        nl1Var.j = f;
        float f2 = nl1Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = M.getFloat(8, f2);
        }
        nl1Var.k = f2;
        if (nl1Var.j <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new XmlPullParserException(M.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new XmlPullParserException(M.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        nl1Var.h = M.getDimension(3, nl1Var.h);
        float dimension = M.getDimension(2, nl1Var.i);
        nl1Var.i = dimension;
        if (nl1Var.h <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new XmlPullParserException(M.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new XmlPullParserException(M.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = nl1Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = M.getFloat(4, alpha);
        }
        nl1Var.setAlpha(alpha);
        String string = M.getString(0);
        if (string != null) {
            nl1Var.m = string;
            nl1Var.o.put(string, nl1Var);
        }
        M.recycle();
        ol1Var.a = getChangingConfigurations();
        ol1Var.k = true;
        ol1 ol1Var3 = this.q;
        nl1 nl1Var2 = ol1Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        kl1 kl1Var = nl1Var2.g;
        ja jaVar = nl1Var2.o;
        arrayDeque.push(kl1Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                kl1 kl1Var2 = (kl1) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    jl1 jl1Var = new jl1();
                    jl1Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    jl1Var.g = 1.0f;
                    jl1Var.h = 1.0f;
                    jl1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    jl1Var.j = 1.0f;
                    jl1Var.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    jl1Var.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    jl1Var.m = join;
                    jl1Var.n = 4.0f;
                    TypedArray M2 = xc.M(resources, theme, attributeSet, qd.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = M2.getString(0);
                        if (string2 != null) {
                            jl1Var.b = string2;
                        }
                        String string3 = M2.getString(2);
                        if (string3 != null) {
                            jl1Var.a = fu1.j(string3);
                        }
                        jl1Var.f = xc.A(M2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = jl1Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = M2.getFloat(12, f3);
                        }
                        jl1Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? M2.getInt(8, -1) : -1;
                        jl1Var.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? jl1Var.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? M2.getInt(9, -1) : -1;
                        jl1Var.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? jl1Var.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = jl1Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = M2.getFloat(10, f4);
                        }
                        jl1Var.n = f4;
                        jl1Var.d = xc.A(M2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = jl1Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = M2.getFloat(11, f5);
                        }
                        jl1Var.g = f5;
                        float f6 = jl1Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = M2.getFloat(4, f6);
                        }
                        jl1Var.e = f6;
                        float f7 = jl1Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = M2.getFloat(6, f7);
                        }
                        jl1Var.j = f7;
                        float f8 = jl1Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = M2.getFloat(7, f8);
                        }
                        jl1Var.k = f8;
                        float f9 = jl1Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = M2.getFloat(5, f9);
                        }
                        jl1Var.i = f9;
                        int i8 = jl1Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = M2.getInt(13, i8);
                        }
                        jl1Var.c = i8;
                    }
                    M2.recycle();
                    kl1Var2.b.add(jl1Var);
                    if (jl1Var.getPathName() != null) {
                        jaVar.put(jl1Var.getPathName(), jl1Var);
                    }
                    ol1Var3.a = ol1Var3.a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        il1 il1Var = new il1();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray M3 = xc.M(resources, theme, attributeSet, qd.d);
                            String string4 = M3.getString(0);
                            if (string4 != null) {
                                il1Var.b = string4;
                            }
                            String string5 = M3.getString(1);
                            if (string5 != null) {
                                il1Var.a = fu1.j(string5);
                            }
                            il1Var.c = !xc.C(xmlPullParser, "fillType") ? 0 : M3.getInt(2, 0);
                            M3.recycle();
                        }
                        kl1Var2.b.add(il1Var);
                        if (il1Var.getPathName() != null) {
                            jaVar.put(il1Var.getPathName(), il1Var);
                        }
                        ol1Var3.a = ol1Var3.a;
                    } else if ("group".equals(name)) {
                        kl1 kl1Var3 = new kl1();
                        TypedArray M4 = xc.M(resources, theme, attributeSet, qd.b);
                        float f10 = kl1Var3.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = M4.getFloat(5, f10);
                        }
                        kl1Var3.c = f10;
                        kl1Var3.d = M4.getFloat(1, kl1Var3.d);
                        kl1Var3.e = M4.getFloat(2, kl1Var3.e);
                        float f11 = kl1Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = M4.getFloat(3, f11);
                        }
                        kl1Var3.f = f11;
                        float f12 = kl1Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = M4.getFloat(4, f12);
                        }
                        kl1Var3.g = f12;
                        float f13 = kl1Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = M4.getFloat(6, f13);
                        }
                        kl1Var3.h = f13;
                        float f14 = kl1Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = M4.getFloat(7, f14);
                        }
                        kl1Var3.i = f14;
                        String string6 = M4.getString(0);
                        if (string6 != null) {
                            kl1Var3.k = string6;
                        }
                        kl1Var3.c();
                        M4.recycle();
                        kl1Var2.b.add(kl1Var3);
                        arrayDeque.push(kl1Var3);
                        if (kl1Var3.getGroupName() != null) {
                            jaVar.put(kl1Var3.getGroupName(), kl1Var3);
                        }
                        ol1Var3.a = ol1Var3.a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.r = a(ol1Var.c, ol1Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.p;
        return drawable != null ? drawable.isAutoMirrored() : this.q.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.p;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        ol1 ol1Var = this.q;
        if (ol1Var == null) {
            return false;
        }
        nl1 nl1Var = ol1Var.b;
        if (nl1Var.n == null) {
            nl1Var.n = Boolean.valueOf(nl1Var.g.a());
        }
        if (nl1Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.q.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.t && super.mutate() == this) {
            ol1 ol1Var = this.q;
            ol1 ol1Var2 = new ol1();
            ol1Var2.c = null;
            ol1Var2.d = y;
            if (ol1Var != null) {
                ol1Var2.a = ol1Var.a;
                nl1 nl1Var = new nl1(ol1Var.b);
                ol1Var2.b = nl1Var;
                if (ol1Var.b.e != null) {
                    nl1Var.e = new Paint(ol1Var.b.e);
                }
                if (ol1Var.b.d != null) {
                    ol1Var2.b.d = new Paint(ol1Var.b.d);
                }
                ol1Var2.c = ol1Var.c;
                ol1Var2.d = ol1Var.d;
                ol1Var2.e = ol1Var.e;
            }
            this.q = ol1Var2;
            this.t = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.p;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        ol1 ol1Var = this.q;
        ColorStateList colorStateList = ol1Var.c;
        if (colorStateList == null || (mode = ol1Var.d) == null) {
            z = false;
        } else {
            this.r = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        nl1 nl1Var = ol1Var.b;
        if (nl1Var.n == null) {
            nl1Var.n = Boolean.valueOf(nl1Var.g.a());
        }
        if (nl1Var.n.booleanValue()) {
            boolean b = ol1Var.b.g.b(iArr);
            ol1Var.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.q.b.getRootAlpha() != i) {
            this.q.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.q.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.s = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        ol1 ol1Var = this.q;
        if (ol1Var.c != colorStateList) {
            ol1Var.c = colorStateList;
            this.r = a(colorStateList, ol1Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        ol1 ol1Var = this.q;
        if (ol1Var.d != mode) {
            ol1Var.d = mode;
            this.r = a(ol1Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.p;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public ql1(ol1 ol1Var) {
        this.u = true;
        this.v = new float[9];
        this.w = new Matrix();
        this.x = new Rect();
        this.q = ol1Var;
        this.r = a(ol1Var.c, ol1Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
