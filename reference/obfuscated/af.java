package defpackage;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageReader;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import com.google.protobuf.DescriptorProtos;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class af extends t00 implements SurfaceTexture.OnFrameAvailableListener {
    public final int A0;
    public final Range[] B0;
    public final Size[] C0;
    public final boolean D0;
    public final boolean F0;
    public volatile boolean H0;
    public final boolean I0;
    public final int J0;
    public final boolean K0;
    public final float N0;
    public final float O0;
    public final boolean R0;
    public volatile o4 U0;
    public final CameraDevice W;
    public int W0;
    public SurfaceTexture X;
    public Surface Y;
    public int Z;
    public int a1;
    public int b1;
    public int d0;
    public volatile float e0;
    public volatile float f0;
    public volatile long g1;
    public volatile boolean i1;
    public volatile fn0 j1;
    public final SurfaceFitView k0;
    public volatile ze k1;
    public final Size l0;
    public Handler m0;
    public volatile long m1;
    public HandlerThread n0;
    public CaptureRequest.Builder o0;
    public Range p0;
    public CameraCaptureSession r0;
    public ImageReader s0;
    public final boolean t0;
    public final boolean u0;
    public final Rect y0;
    public final int z0;
    public final float[] a0 = new float[16];
    public final float[] b0 = new float[16];
    public final float[] c0 = new float[16];
    public float g0 = 1.3333334f;
    public boolean h0 = false;
    public int i0 = 90;
    public int j0 = 90;
    public boolean q0 = false;
    public volatile boolean v0 = false;
    public int w0 = 0;
    public volatile boolean x0 = false;
    public volatile boolean E0 = true;
    public final o4 G0 = new o4(this, 4);
    public int L0 = 0;
    public int M0 = 0;
    public float P0 = Float.MAX_VALUE;
    public float Q0 = 1.0f;
    public volatile float S0 = 1.0f;
    public volatile float T0 = 1.0f;
    public volatile float V0 = 1.0f;
    public final Object X0 = new Object();
    public final long[] Y0 = new long[32];
    public final float[] Z0 = new float[32];
    public float c1 = 1.0f;
    public float d1 = -1.0f;
    public float e1 = -1.0f;
    public float f1 = -1.0f;
    public final xe h1 = new xe(this);
    public volatile long l1 = 100000000;
    public volatile float n1 = -1.0f;
    public final ye o1 = new ye(this);

    public af(SurfaceFitView surfaceFitView, CameraDevice cameraDevice, Size size, Range range) {
        Float f;
        CameraCharacteristics.Key key;
        int i = 0;
        int i2 = 90;
        this.t0 = false;
        this.u0 = false;
        this.z0 = 90;
        this.A0 = 0;
        this.D0 = true;
        this.F0 = false;
        this.J0 = -1;
        this.N0 = 1.0f;
        this.O0 = 1.0f;
        this.R0 = false;
        this.k0 = surfaceFitView;
        this.W = cameraDevice;
        this.l0 = size;
        this.p0 = range;
        if (surfaceFitView != null) {
            try {
                CameraCharacteristics cameraCharacteristics = ((CameraManager) surfaceFitView.getContext().getSystemService("camera")).getCameraCharacteristics(cameraDevice.getId());
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                this.t0 = num != null && num.intValue() == 0;
                this.u0 = num != null && num.intValue() == 2;
                Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                if (num2 != null) {
                    i2 = num2.intValue();
                } else if (this.t0) {
                    i2 = 270;
                }
                this.z0 = i2;
                this.y0 = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                this.A0 = num3 != null ? num3.intValue() : 0;
                this.B0 = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                this.C0 = streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(Function.MAX_NARGS) : null;
                this.I0 = J((int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION), 1);
                int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                this.J0 = -1;
                if (Build.VERSION.SDK_INT >= 33 && J(iArr, 2)) {
                    this.J0 = 2;
                } else if (J(iArr, 1)) {
                    this.J0 = 1;
                }
                this.K0 = J((int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES), 3);
                int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                if (iArr2 != null) {
                    boolean z = false;
                    boolean z2 = false;
                    for (int i3 : iArr2) {
                        if (i3 == 1) {
                            z = true;
                        } else if (i3 == 3) {
                            z2 = true;
                        }
                    }
                    this.D0 = z;
                    this.F0 = z2;
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                    Range range2 = (Range) cameraCharacteristics.get(key);
                    if (range2 != null && ((Float) range2.getUpper()).floatValue() > 1.0f) {
                        this.N0 = ((Float) range2.getUpper()).floatValue();
                        this.R0 = true;
                    }
                    if (this.R0 && range2 != null && ((Float) range2.getLower()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && ((Float) range2.getLower()).floatValue() < 1.0f) {
                        this.O0 = ((Float) range2.getLower()).floatValue();
                    }
                }
                if (!this.R0 && (f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)) != null && f.floatValue() > 1.0f) {
                    this.N0 = f.floatValue();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        R();
        H();
        this.p = "uniform mat4 u_Matrix;\nuniform vec2 u_CropScale;\nuniform float u_ZoomScale;\nattribute vec4 position;\nattribute vec2 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main() {\n   vec4 texPos = u_Matrix * vec4(inputTextureCoordinate, 1, 1);\n   const vec2 center = vec2(0.5);\n   vec2 offsetCoords = texPos.xy - center;\n   vec2 scaledCoords = offsetCoords * u_CropScale / u_ZoomScale;\n   textureCoordinate = scaledCoords + center;\n   gl_Position = position;\n}\n";
        this.q = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES inputImageTexture;\nvarying vec2 textureCoordinate;\nvoid main() {\n   gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}\n";
        Size size2 = new Size(size.getHeight(), size.getWidth());
        Size[] sizeArr = this.C0;
        if (sizeArr != null && sizeArr.length != 0) {
            int length = sizeArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    Size size3 = this.C0[0];
                    long width = size.getWidth() * size.getHeight();
                    Size[] sizeArr2 = this.C0;
                    int length2 = sizeArr2.length;
                    long j = Long.MAX_VALUE;
                    while (i < length2) {
                        Size size4 = sizeArr2[i];
                        long j2 = width;
                        long abs = Math.abs((size4.getWidth() * size4.getHeight()) - j2);
                        if (abs < j) {
                            j = abs;
                            size3 = size4;
                        }
                        i++;
                        width = j2;
                    }
                    Log.w("Camera2Input", "Swapped JPEG size " + size2 + " not advertised, using " + size3);
                    size2 = size3;
                } else if (sizeArr[i4].equals(size2)) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        ImageReader newInstance = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), Function.MAX_NARGS, 1);
        this.s0 = newInstance;
        newInstance.setOnImageAvailableListener(new we(this), this.m0);
    }

    public static void C(af afVar, CameraCaptureSession cameraCaptureSession, String str) {
        if (afVar.v0 || afVar.x0 || cameraCaptureSession == null || afVar.W == null || afVar.Y == null) {
            return;
        }
        afVar.x0 = true;
        try {
            CaptureRequest.Builder createCaptureRequest = afVar.W.createCaptureRequest(1);
            createCaptureRequest.addTarget(afVar.Y);
            afVar.W(createCaptureRequest);
            createCaptureRequest.set(CaptureRequest.FLASH_MODE, Integer.valueOf(afVar.q0 ? 2 : 0));
            afVar.o0 = createCaptureRequest;
            float M = afVar.M();
            if (M > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && afVar.Y(M)) {
                afVar.T0 = M;
            }
            cameraCaptureSession.setRepeatingRequest(createCaptureRequest.build(), afVar.o1, afVar.m0);
            if (!afVar.c0()) {
                afVar.O(0.5f, 0.5f);
            }
            Log.w("Camera2Input", "Preview request fallback (minimal) applied: " + str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void D(af afVar, long j, float f) {
        synchronized (afVar.X0) {
            try {
                long[] jArr = afVar.Y0;
                int i = afVar.a1;
                jArr[i] = j;
                afVar.Z0[i] = f;
                afVar.a1 = (i + 1) % 32;
                int i2 = afVar.b1;
                if (i2 < 32) {
                    afVar.b1 = i2 + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static float E(af afVar, Float f, Rect rect) {
        if (afVar.R0) {
            if (f == null || f.floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return -1.0f;
            }
            return f.floatValue();
        }
        if (afVar.y0 == null || rect == null || rect.width() <= 0) {
            return -1.0f;
        }
        return afVar.y0.width() / rect.width();
    }

    public static boolean J(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Size K(Size size, float f) {
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 1.0f;
        }
        int height = size.getHeight();
        int width = size.getWidth();
        if (f < 1.0f) {
            f = 1.0f / f;
        }
        float f2 = height * f;
        float f3 = width;
        if (f2 <= 1.0f + f3) {
            width = Math.min(Math.max(2, Math.round(f2 / 2.0f) * 2), Math.max(width, height));
        } else {
            height = Math.max(2, Math.round((f3 / f) / 2.0f) * 2);
        }
        return f >= 1.0f ? new Size(width, height) : new Size(height, width);
    }

    public static long T(long j) {
        if (j <= 0) {
            return -1L;
        }
        long nanoTime = System.nanoTime();
        long j2 = nanoTime - j;
        if (j2 >= 0 && j2 <= 500000000) {
            return j;
        }
        long elapsedRealtimeNanos = j - (SystemClock.elapsedRealtimeNanos() - nanoTime);
        long j3 = nanoTime - elapsedRealtimeNanos;
        if (j3 < 0 || j3 > 500000000) {
            return -1L;
        }
        return elapsedRealtimeNanos;
    }

    public final void F() {
        Size size = this.l0;
        if (size == null) {
            return;
        }
        if (this.L0 <= 0 || this.M0 <= 0) {
            m(size.getWidth(), size.getHeight());
        } else {
            Size K = K(new Size(this.L0, this.M0), this.g0);
            m(K.getWidth(), K.getHeight());
        }
    }

    public final void G(CaptureRequest.Builder builder) {
        int i;
        boolean z = this.H0;
        int i2 = 0;
        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf((z && this.I0) ? 1 : 0));
        CaptureRequest.Key key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
        if (z && (i = this.J0) >= 0) {
            i2 = i;
        }
        builder.set(key, Integer.valueOf(i2));
    }

    public final void H() {
        boolean z = this.j0 % 180 != 0;
        Size size = this.l0;
        float height = !z ? size.getHeight() : size.getWidth();
        Size size2 = this.l0;
        float width = !z ? size2.getWidth() : size2.getHeight();
        float f = this.g0;
        float f2 = height / width;
        if (f2 > f) {
            this.e0 = f / f2;
            this.f0 = 1.0f;
        } else {
            this.e0 = 1.0f;
            this.f0 = f2 / f;
        }
    }

    public final float I() {
        return Math.min(Math.max(this.O0, this.Q0), Math.max(this.N0, this.O0));
    }

    public final Rect L(float f) {
        int width = (int) (this.y0.width() / f);
        int height = (int) (this.y0.height() / f);
        Rect rect = this.y0;
        int width2 = ((rect.width() - width) / 2) + rect.left;
        Rect rect2 = this.y0;
        int height2 = ((rect2.height() - height) / 2) + rect2.top;
        return new Rect(width2, height2, width + width2, height + height2);
    }

    public final float M() {
        if (!Q()) {
            return -1.0f;
        }
        float I = I();
        float max = Math.max(Math.min(this.N0, this.P0), I);
        ze zeVar = this.k1;
        return Math.max(I, Math.min(max, (zeVar != null ? zeVar.a(System.nanoTime() + this.l1) : this.S0) / 1.15f));
    }

    public final float N() {
        ze zeVar = this.k1;
        if (zeVar == null) {
            return this.S0;
        }
        long nanoTime = System.nanoTime();
        if (zeVar.b == Long.MAX_VALUE) {
            zeVar = new ze(zeVar.a, nanoTime, zeVar.c, zeVar.f, zeVar.d, zeVar.e);
            this.k1 = zeVar;
        }
        this.S0 = zeVar.a(nanoTime);
        a0(true);
        return this.S0;
    }

    public final boolean O(float f, float f2) {
        float f3;
        float f4;
        CaptureRequest.Builder builder = this.o0;
        CameraCaptureSession cameraCaptureSession = this.r0;
        if (builder != null && cameraCaptureSession != null && this.D0) {
            Handler handler = this.m0;
            if (handler != null) {
                handler.removeCallbacks(this.G0);
            }
            try {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                Rect rect = this.y0;
                if (rect != null && this.A0 > 0) {
                    int i = (((this.j0 + (this.h0 ? 270 : 0)) % 360) + 360) % 360;
                    if (i == 90) {
                        f3 = 1.0f - f;
                        f4 = f2;
                    } else if (i == 180) {
                        f4 = 1.0f - f;
                        f3 = 1.0f - f2;
                    } else if (i != 270) {
                        f4 = f;
                        f3 = f2;
                    } else {
                        f4 = 1.0f - f2;
                        f3 = f;
                    }
                    float max = Math.max(1.0f, this.V0);
                    float f5 = (((f4 - 0.5f) * this.e0) / max) + 0.5f;
                    float f6 = (((f3 - 0.5f) * this.f0) / max) + 0.5f;
                    if (this.t0) {
                        f5 = 1.0f - f5;
                    }
                    if (!this.R0 && this.T0 > 1.0f) {
                        rect = L(this.T0);
                    }
                    int width = rect.left + ((int) (f5 * rect.width()));
                    int height = rect.top + ((int) (f6 * rect.height()));
                    int max2 = Math.max(1, (int) (rect.width() * 0.06f));
                    int min = Math.min(Math.max(width - max2, rect.left), rect.right - 1);
                    int min2 = Math.min(Math.max(height - max2, rect.top), rect.bottom - 1);
                    int i2 = max2 * 2;
                    MeteringRectangle[] meteringRectangleArr = {new MeteringRectangle(min, min2, Math.min(i2, rect.right - min), Math.min(i2, rect.bottom - min2), 1000)};
                    builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
                    builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
                }
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
                builder.set(key, 2);
                cameraCaptureSession.capture(builder.build(), null, this.m0);
                builder.set(key, 1);
                cameraCaptureSession.capture(builder.build(), null, this.m0);
                builder.set(key, 0);
                cameraCaptureSession.setRepeatingRequest(builder.build(), this.o1, this.m0);
                if (c0() && handler != null) {
                    handler.postDelayed(this.G0, 4000L);
                }
                return true;
            } catch (CameraAccessException e) {
                e = e;
                e.printStackTrace();
                return false;
            } catch (RuntimeException e2) {
                e = e2;
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    public final void P() {
        if (this.v0) {
            return;
        }
        if (!this.i1 && this.W != null && this.Y != null) {
            this.i1 = true;
            Log.w("Camera2Input", "Sessione preview+JPEG rifiutata: riprovo con la sola preview");
            try {
                this.W.createCaptureSession(Collections.singletonList(this.Y), this.h1, this.m0);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        fn0 fn0Var = this.j1;
        if (fn0Var != null) {
            fn0Var.run();
        }
    }

    public final boolean Q() {
        return Math.min(this.N0, this.P0) > 1.0f || I() < 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x002b, code lost:
    
        if (r23.h0 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r23.h0 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        r1 = 270;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af.R():void");
    }

    public final void S() {
        CaptureRequest.Builder builder = this.o0;
        CameraCaptureSession cameraCaptureSession = this.r0;
        if (this.v0 || builder == null || cameraCaptureSession == null || !c0()) {
            return;
        }
        try {
            if (this.A0 > 0) {
                MeteringRectangle[] meteringRectangleArr = {new MeteringRectangle(0, 0, 0, 0, 0)};
                builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
                builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
            }
            builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            cameraCaptureSession.setRepeatingRequest(builder.build(), this.o1, this.m0);
        } catch (CameraAccessException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    public final void U(int i) {
        ue ueVar = new ue(((i % 360) + 360) % 360, 0, this);
        synchronized (this.G) {
            this.G.add(ueVar);
        }
    }

    public final void V(boolean z) {
        Log.d("Camera2Input", "setFlashMode called: " + z);
        this.q0 = z;
        StringBuilder sb = new StringBuilder("updateFlashMode: enabled=");
        sb.append(this.q0);
        sb.append(", builder=");
        sb.append(this.o0 != null);
        sb.append(", session=");
        sb.append(this.r0 != null);
        Log.d("Camera2Input", sb.toString());
        CaptureRequest.Builder builder = this.o0;
        CameraCaptureSession cameraCaptureSession = this.r0;
        if (builder == null || cameraCaptureSession == null) {
            Log.w("Camera2Input", "Cannot update flash - builder or session is null");
            return;
        }
        try {
            if (this.q0) {
                builder.set(CaptureRequest.FLASH_MODE, 2);
                Log.d("Camera2Input", "Flash set to TORCH mode");
            } else {
                builder.set(CaptureRequest.FLASH_MODE, 0);
                Log.d("Camera2Input", "Flash set to OFF mode");
            }
            cameraCaptureSession.setRepeatingRequest(builder.build(), this.o1, this.m0);
            Log.d("Camera2Input", "Flash mode applied to capture session");
        } catch (CameraAccessException e) {
            e = e;
            Log.e("Camera2Input", "Error updating flash mode", e);
        } catch (RuntimeException e2) {
            e = e2;
            Log.e("Camera2Input", "Error updating flash mode", e);
        }
    }

    public final void W(CaptureRequest.Builder builder) {
        if (c0()) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
        } else if (this.D0) {
            builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        }
    }

    public final void X(Range range) {
        Range Z = Z(range);
        if (Z == null || Z.equals(this.p0)) {
            return;
        }
        this.p0 = Z;
        CameraCaptureSession cameraCaptureSession = this.r0;
        CaptureRequest.Builder builder = this.o0;
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        try {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, Z);
            cameraCaptureSession.setRepeatingRequest(builder.build(), this.o1, this.m0);
        } catch (CameraAccessException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    public final boolean Y(float f) {
        CaptureRequest.Key key;
        CaptureRequest.Builder builder = this.o0;
        if (builder == null) {
            return false;
        }
        if (this.R0 && Build.VERSION.SDK_INT >= 30) {
            key = CaptureRequest.CONTROL_ZOOM_RATIO;
            builder.set(key, Float.valueOf(f));
            return true;
        }
        if (this.y0 == null) {
            return false;
        }
        builder.set(CaptureRequest.SCALER_CROP_REGION, L(f));
        return true;
    }

    public final Range Z(Range range) {
        Range range2 = null;
        if (range == null) {
            return null;
        }
        Range[] rangeArr = this.B0;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range3 : rangeArr) {
                if (!range3.equals(range)) {
                }
            }
            Integer num = (Integer) range.getUpper();
            int intValue = num.intValue();
            int i = DescriptorProtos.Edition.EDITION_MAX_VALUE;
            for (Range range4 : rangeArr) {
                int abs = Math.abs(((Integer) range4.getUpper()).intValue() - intValue);
                boolean z = true;
                boolean z2 = abs < i;
                if (!z2 && abs == i && range2 != null) {
                    boolean contains = range4.contains((Range) num);
                    boolean contains2 = range2.contains((Range) num);
                    if ((!contains || contains2) && (contains != contains2 || ((Integer) range4.getUpper()).intValue() - ((Integer) range4.getLower()).intValue() >= ((Integer) range2.getUpper()).intValue() - ((Integer) range2.getLower()).intValue())) {
                        z = false;
                    }
                    z2 = z;
                }
                if (z2) {
                    range2 = range4;
                    i = abs;
                }
            }
            Log.w("Camera2Input", "FPS range " + range + " not advertised, using " + range2);
            return range2;
        }
        return range;
    }

    public final void a0(boolean z) {
        float M = M();
        if (M < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        float I = I();
        float max = Math.max(Math.min(this.N0, this.P0), I);
        if (M == this.T0) {
            return;
        }
        boolean z2 = M <= I || M >= max;
        float f = this.T0;
        float f2 = this.T0;
        float f3 = M > f ? M / f2 : f2 / M;
        if (z || z2 || f3 >= 1.04f) {
            CameraCaptureSession cameraCaptureSession = this.r0;
            CaptureRequest.Builder builder = this.o0;
            if (cameraCaptureSession == null || builder == null || !Y(M)) {
                return;
            }
            try {
                cameraCaptureSession.setRepeatingRequest(builder.build(), this.o1, this.m0);
                this.T0 = M;
                this.m1 = System.nanoTime();
                this.n1 = M;
                synchronized (this.X0) {
                    try {
                        if (this.b1 == 0) {
                            this.c1 = M;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (CameraAccessException | RuntimeException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // defpackage.g90
    public final void b() {
        c();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.A);
        GLES20.glUniform1i(this.x, 0);
        GLES20.glUniformMatrix4fv(this.Z, 1, false, this.c0, 0);
        if (this.d1 != this.e0 || this.e1 != this.f0) {
            GLES20.glUniform2f(this.d0, this.e0, this.f0);
            this.d1 = this.e0;
            this.e1 = this.f0;
        }
        if (this.f1 != this.V0) {
            GLES20.glUniform1f(this.W0, this.V0);
            this.f1 = this.V0;
        }
    }

    public final void b0(long j) {
        float f;
        boolean z = false;
        if (Q()) {
            synchronized (this.X0) {
                try {
                    f = this.c1;
                    int i = 0;
                    while (true) {
                        if (i >= this.b1) {
                            break;
                        }
                        int i2 = ((((this.a1 - 1) - i) % 32) + 32) % 32;
                        if (this.Y0[i2] == j) {
                            f = this.Z0[i2];
                            this.c1 = f;
                            z = true;
                            break;
                        }
                        i++;
                    }
                } finally {
                }
            }
        } else {
            f = 1.0f;
        }
        long T = T(j);
        if (T < 0) {
            T = System.nanoTime();
        }
        float f2 = this.n1;
        if (z && f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Math.abs(f - f2) <= f2 * 0.002f) {
            this.n1 = -1.0f;
            long j2 = T - this.m1;
            if (j2 > 0) {
                this.l1 = Math.max(30000000L, Math.min(250000000L, ((this.l1 * 3) + j2) / 4));
            }
        }
        ze zeVar = this.k1;
        this.V0 = Math.max(1.0f, (zeVar != null ? zeVar.a(T) : this.S0) / Math.max(0.001f, f));
        o4 o4Var = this.U0;
        if (o4Var == null) {
            return;
        }
        float M = M();
        if (M > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Math.abs(f - M) <= M * 0.05f) {
            this.U0 = null;
            o4Var.run();
        }
    }

    public final boolean c0() {
        return this.E0 && this.F0;
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        this.v0 = true;
        this.j1 = null;
        super.d();
        this.U0 = null;
        CameraCaptureSession cameraCaptureSession = this.r0;
        this.r0 = null;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
            } catch (CameraAccessException | RuntimeException e) {
                e.printStackTrace();
            }
            try {
                cameraCaptureSession.close();
            } catch (RuntimeException e2) {
                e2.printStackTrace();
            }
        }
        ImageReader imageReader = this.s0;
        if (imageReader != null) {
            imageReader.close();
            this.s0 = null;
        }
        Surface surface = this.Y;
        if (surface != null) {
            surface.release();
            this.Y = null;
        }
        SurfaceTexture surfaceTexture = this.X;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.X = null;
        }
        int i = this.A;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.A = 0;
        }
        Handler handler = this.m0;
        if (handler != null) {
            handler.removeCallbacks(this.G0);
        }
        HandlerThread handlerThread = this.n0;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.n0.join(500L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            this.n0 = null;
        }
        this.m0 = null;
    }

    @Override // defpackage.t00, defpackage.g90
    public final void e() {
        try {
            this.X.updateTexImage();
            this.X.getTransformMatrix(this.a0);
            Matrix.multiplyMM(this.c0, 0, this.b0, 0, this.a0, 0);
            long timestamp = this.X.getTimestamp();
            this.g1 = timestamp;
            b0(timestamp);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.e();
    }

    @Override // defpackage.g90
    public final void f() {
        this.v0 = false;
        this.w0 = 0;
        this.x0 = false;
        super.f();
        int i = this.A;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.A = 0;
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        this.A = iArr[0];
        HandlerThread handlerThread = this.n0;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.n0 = null;
        }
        HandlerThread handlerThread2 = new HandlerThread("Camera2", -8);
        this.n0 = handlerThread2;
        handlerThread2.start();
        this.m0 = new Handler(this.n0.getLooper());
        SurfaceTexture surfaceTexture = this.X;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.X = null;
        }
        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.A);
        this.X = surfaceTexture2;
        surfaceTexture2.setDefaultBufferSize(this.l0.getWidth(), this.l0.getHeight());
        this.X.setOnFrameAvailableListener(this, this.m0);
        this.T0 = 1.0f;
        synchronized (this.X0) {
            this.a1 = 0;
            this.b1 = 0;
            this.c1 = 1.0f;
        }
        try {
            Surface surface = this.Y;
            if (surface != null) {
                surface.release();
            }
            this.Y = new Surface(this.X);
            CaptureRequest.Builder createCaptureRequest = this.W.createCaptureRequest(1);
            this.o0 = createCaptureRequest;
            createCaptureRequest.addTarget(this.Y);
            this.i1 = false;
            this.W.createCaptureSession(Arrays.asList(this.Y, this.s0.getSurface()), this.h1, this.m0);
        } catch (Exception e) {
            e.printStackTrace();
            P();
        }
        F();
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.Z = GLES20.glGetUniformLocation(this.u, "u_Matrix");
        this.d0 = GLES20.glGetUniformLocation(this.u, "u_CropScale");
        this.W0 = GLES20.glGetUniformLocation(this.u, "u_ZoomScale");
        this.d1 = -1.0f;
        this.e1 = -1.0f;
        this.f1 = -1.0f;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceFitView surfaceFitView = this.k0;
        if (surfaceFitView.getRenderMode() == 0) {
            surfaceFitView.c();
        }
    }
}
