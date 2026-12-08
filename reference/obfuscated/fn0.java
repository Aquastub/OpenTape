package defpackage;

import android.content.Intent;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ MainActivity q;

    public /* synthetic */ fn0(MainActivity mainActivity, int i) {
        this.p = i;
        this.q = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        boolean z;
        h21 h21Var;
        yt ytVar;
        o01 o01Var;
        int i3 = 0;
        int i4 = 1;
        switch (this.p) {
            case 0:
                MainActivity mainActivity = this.q;
                mainActivity.z.setIcon(R.drawable.ic_cam_switch);
                mainActivity.z.setLabel("SWITCH");
                mainActivity.z.setContentDescription("Switch camera front or back");
                boolean z2 = mainActivity.K0;
                mainActivity.H0 = z2;
                mainActivity.G.setVideo(z2);
                mainActivity.B0();
                mainActivity.D0();
                mainActivity.j0(0);
                return;
            case 1:
                MainActivity mainActivity2 = this.q;
                byte[] bArr = MainActivity.U1;
                TapeeApp.v.R("hd");
                mainActivity2.m();
                return;
            case 2:
                MainActivity mainActivity3 = this.q;
                byte[] bArr2 = MainActivity.U1;
                z4.c(mainActivity3);
                return;
            case 3:
                this.q.p0.setVisibility(4);
                return;
            case 4:
                MainActivity mainActivity4 = this.q;
                byte[] bArr3 = MainActivity.U1;
                mainActivity4.getClass();
                mainActivity4.runOnUiThread(new fn0(mainActivity4, 6));
                return;
            case 5:
                this.q.U.setVisibility(8);
                return;
            case 6:
                MainActivity mainActivity5 = this.q;
                byte[] bArr4 = MainActivity.U1;
                mainActivity5.getClass();
                p5.a("Capture session configure failed");
                mainActivity5.n0(false);
                return;
            case 7:
                MainActivity mainActivity6 = this.q;
                byte[] bArr5 = MainActivity.U1;
                mc1.b(mainActivity6, "time_limit", "Unlimited recording");
                return;
            case 8:
                MainActivity mainActivity7 = this.q;
                byte[] bArr6 = MainActivity.U1;
                z4.c(mainActivity7);
                mainActivity7.C0.e(true);
                return;
            case 9:
                this.q.C0.e(true);
                return;
            case 10:
                MainActivity mainActivity8 = this.q;
                byte[] bArr7 = MainActivity.U1;
                mainActivity8.a0();
                TapeeApp.u.b(null, "open_settings");
                mainActivity8.startActivity(new Intent(mainActivity8, (Class<?>) SettingsActivity.class));
                return;
            case 11:
                MainActivity mainActivity9 = this.q;
                if (mainActivity9.I0) {
                    mainActivity9.v();
                    return;
                }
                df dfVar = mainActivity9.E0;
                MainActivity mainActivity10 = dfVar.a;
                dfVar.f = !dfVar.f;
                if (dfVar.b == null) {
                    dfVar.b = (CameraManager) mainActivity10.getSystemService("camera");
                }
                ff e = hf.e(mainActivity10, dfVar.f, dfVar.j());
                String str = e != null ? e.a : null;
                if (str == null) {
                    Log.e("switchFacing", "Nessuna camera per facing=".concat(dfVar.f ? "front" : "back"));
                    dfVar.f = !dfVar.f;
                    p5.a("No camera for requested facing");
                    return;
                } else {
                    dfVar.c = str;
                    dfVar.i = e.b;
                    TapeeApp.u.b(tg1.i("camera_id", str), "camera_switch");
                    mainActivity10.W();
                    return;
                }
            case 12:
                MainActivity mainActivity11 = this.q;
                byte[] bArr8 = MainActivity.U1;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - mainActivity11.F1 < 600) {
                    return;
                }
                mainActivity11.F1 = elapsedRealtime;
                if (mainActivity11.F0.f) {
                    return;
                }
                boolean z3 = mainActivity11.H0 && (o01Var = mainActivity11.q1) != null && o01Var.D();
                if (!z3 && !mainActivity11.J()) {
                    if (mainActivity11.M1 > SystemClock.elapsedRealtime()) {
                        mainActivity11.M1 = 0L;
                        mainActivity11.r1.removeCallbacks(mainActivity11.N1);
                        mainActivity11.N1.run();
                        return;
                    } else if (fz.b(mainActivity11.V0) || !Arrays.asList(j20.c).contains(mainActivity11.V0)) {
                        mc1.b(mainActivity11, "record_locked", !fz.b(mainActivity11.V0) ? j20.b[mainActivity11.U0] : "Pro color grades");
                        return;
                    } else {
                        mainActivity11.A0();
                        return;
                    }
                }
                if (!z3) {
                    mainActivity11.p();
                }
                int i5 = 2;
                if (!mainActivity11.H0) {
                    if (mainActivity11.p1 == null || mainActivity11.y1) {
                        return;
                    }
                    mainActivity11.C(true);
                    mainActivity11.y1 = true;
                    zzbtp zzbtpVar = z4.a;
                    if (fz.e() && z4.c) {
                        z4.g(mainActivity11.getApplicationContext());
                    }
                    mainActivity11.runOnUiThread(new bf(mainActivity11, 15));
                    if (mainActivity11.B(false) == null) {
                        mainActivity11.y1 = false;
                        mainActivity11.s0(2, mainActivity11.m1);
                        return;
                    }
                    if (mainActivity11.I0) {
                        mainActivity11.p.b(new bf(mainActivity11, 29));
                    } else {
                        h21 h21Var2 = mainActivity11.o1;
                        zm0 zm0Var = new zm0(mainActivity11);
                        int[] l = h21Var2.l();
                        if (l != null) {
                            h21Var2.m(zm0Var, l[0], l[1]);
                        } else {
                            h21Var2.m(zm0Var, h21Var2.b, h21Var2.c);
                        }
                    }
                    TapeeApp.u.b(null, "photo_taken");
                    return;
                }
                if (mainActivity11.q1 != null) {
                    if (z3) {
                        mainActivity11.t0();
                        return;
                    }
                    mainActivity11.C(true);
                    if (!mainActivity11.u() || mainActivity11.q1 == null) {
                        return;
                    }
                    zzbtp zzbtpVar2 = z4.a;
                    if (fz.e() && z4.c) {
                        z4.g(mainActivity11.getApplicationContext());
                    }
                    if (mainActivity11.I0 && mainActivity11.J0 && !mainActivity11.F0.d) {
                        kr1.I(mainActivity11, "Loading video…", false);
                        return;
                    }
                    if (mainActivity11.B(true) == null) {
                        return;
                    }
                    mainActivity11.q1.c0 = mainActivity11.m1;
                    Log.d("Recording", "isImported: " + mainActivity11.I0 + ", isImportedVideo: " + mainActivity11.J0);
                    if (mainActivity11.I0 && mainActivity11.J0) {
                        try {
                            t00 t00Var = mainActivity11.o1.g;
                            Log.d("Recording", "startRender class: ".concat(t00Var != null ? t00Var.getClass().getName() : "null"));
                            if (t00Var instanceof am1) {
                                am1 am1Var = (am1) t00Var;
                                Uri uri = am1Var.Z;
                                Log.d("Recording", "videoUri: " + uri);
                                if (uri != null) {
                                    int D = am1Var.D();
                                    Log.d("Recording", "Current video position: " + D + "ms");
                                    o01 o01Var2 = mainActivity11.q1;
                                    if (o01Var2 != null) {
                                        o01Var2.h0 = mainActivity11;
                                        o01Var2.i0 = D;
                                        o01Var2.j0 = new cn0(am1Var, i3);
                                        o01Var2.l0 = new cn0(am1Var, i4);
                                        o01Var2.n0 = new cn0(am1Var, i5);
                                        int i6 = mainActivity11.F0.g;
                                        if (i6 > 0) {
                                            o01Var2.f0 = i6;
                                        }
                                        Log.d("Recording", "Set target FPS for imported video: " + i6);
                                    }
                                    mainActivity11.q1.g0 = uri;
                                    Log.d("Recording", "Using video audio track from URI: " + uri);
                                } else {
                                    Log.e("Recording", "Video URI is null");
                                }
                            }
                        } catch (Exception e2) {
                            oi1.L("Recording", "Setup della traccia audio del video importato fallito", e2);
                        }
                    } else {
                        Log.d("Recording", "Camera or image recording");
                        o01 o01Var3 = mainActivity11.q1;
                        o01Var3.g0 = null;
                        if (o01Var3 != null) {
                            if (!mainActivity11.I0 || mainActivity11.J0) {
                                int intValue = ((Integer) mainActivity11.S0.getUpper()).intValue();
                                if (intValue > 0) {
                                    o01Var3.f0 = intValue;
                                }
                            } else {
                                o01Var3.f0 = 60;
                            }
                            h21 h21Var3 = mainActivity11.o1;
                            t00 t00Var2 = h21Var3 != null ? h21Var3.g : null;
                            o01Var3.m0 = t00Var2 instanceof af ? new n4((af) t00Var2, 14) : null;
                        }
                    }
                    mainActivity11.q1.e0 = mainActivity11.N0;
                    synchronized (mainActivity11.n1) {
                        mainActivity11.n1.addLast(mainActivity11.m1);
                    }
                    o01 o01Var4 = mainActivity11.q1;
                    if (!o01Var4.D()) {
                        try {
                            Log.d("RecordableRender", "startRecording - mVideoSourceUri: " + o01Var4.g0 + ", mVideoSourcePath: null, mRecordAudio: " + o01Var4.b0);
                            i = o01Var4.B;
                            i2 = o01Var4.C;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        if (!o01Var4.a0 || (i > 0 && i2 > 0)) {
                            o01Var4.Y = 0;
                            o01Var4.p0 = -1L;
                            o01Var4.o0 = -1L;
                            o01Var4.q0 = null;
                            so0 so0Var = new so0(o01Var4.c0);
                            o01Var4.Z = so0Var;
                            if (o01Var4.a0) {
                                new gp0(so0Var, o01Var4.r0, i, i2, o01Var4.f0);
                            }
                            if (o01Var4.b0) {
                                if (o01Var4.g0 != null) {
                                    long j = o01Var4.i0 * 1000;
                                    StringBuilder sb = new StringBuilder("Using MediaVideoAudioEncoder for video audio (URI), start position: ");
                                    sb.append(o01Var4.i0);
                                    sb.append("ms, vintage audio: ");
                                    vn1 vn1Var = o01Var4.e0;
                                    sb.append(vn1Var == null ? "NONE" : tg1.B(vn1Var.a));
                                    Log.d("RecordableRender", sb.toString());
                                    o01Var4.k0 = new fp0(o01Var4.Z, o01Var4.r0, o01Var4.h0, o01Var4.g0, j, o01Var4.j0);
                                    o01Var4.k0.I = o01Var4.e0;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("Using MediaAudioEncoder for microphone, vintage audio: ");
                                    vn1 vn1Var2 = o01Var4.e0;
                                    sb2.append(vn1Var2 == null ? "NONE" : tg1.B(vn1Var2.a));
                                    Log.d("RecordableRender", sb2.toString());
                                    ko0 ko0Var = new ko0(o01Var4.Z, o01Var4.r0);
                                    ko0Var.G = o01Var4.e0;
                                    o01Var4.q0 = ko0Var;
                                }
                            }
                            so0 so0Var2 = o01Var4.Z;
                            so0Var2.j = o01Var4.d0;
                            so0Var2.d();
                            so0 so0Var3 = o01Var4.Z;
                            gp0 gp0Var = so0Var3.g;
                            if (gp0Var != null) {
                                gp0Var.h();
                                z = true;
                            } else {
                                z = false;
                            }
                            lo0 lo0Var = so0Var3.h;
                            if (lo0Var != null) {
                                z = z && lo0Var.h();
                            }
                            kn0 kn0Var = so0Var3.j;
                            if (kn0Var != null && z) {
                                Log.i("Recording", "Start recording");
                                kn0Var.a.runOnUiThread(new mn0(kn0Var, i4));
                            }
                            if (z) {
                                Handler handler = mainActivity11.r1;
                                ab abVar = mainActivity11.J1;
                                handler.removeCallbacks(abVar);
                                mainActivity11.G1.setVisibility(8);
                                mainActivity11.I1 = false;
                                if (!dy0.h("unlimited_recording")) {
                                    mainActivity11.H1 = SystemClock.elapsedRealtime();
                                    handler.postDelayed(abVar, 200L);
                                }
                                iv0 iv0Var = mainActivity11.W0;
                                if (iv0Var != null) {
                                    iv0Var.R(true);
                                }
                                if (mainActivity11.I0 && mainActivity11.J0 && (h21Var = mainActivity11.o1) != null) {
                                    t00 t00Var3 = h21Var.g;
                                    if (t00Var3 instanceof am1) {
                                        am1 am1Var2 = (am1) t00Var3;
                                        am1Var2.j0 = 1.0f;
                                        am1Var2.k0 = 1.0f;
                                        yt ytVar2 = am1Var2.W;
                                        if (ytVar2 != null) {
                                            ytVar2.setVolume(1.0f, 1.0f);
                                        }
                                        if (!am1Var2.i0 || (ytVar = am1Var2.W) == null) {
                                            am1Var2.h0 = true;
                                        } else {
                                            ytVar.start();
                                        }
                                        Uri uri2 = mainActivity11.F0.b;
                                        if (mainActivity11.N0.a != 1 && uri2 != null) {
                                            mainActivity11.u0(null);
                                            am1Var2.j0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                            am1Var2.k0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                            yt ytVar3 = am1Var2.W;
                                            if (ytVar3 != null) {
                                                ytVar3.setVolume(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                            }
                                            final tn1 tn1Var = new tn1(mainActivity11, uri2, mainActivity11.N0);
                                            mainActivity11.O0 = tn1Var;
                                            final long max = Math.max(0, am1Var2.D()) * 1000;
                                            final cn0 cn0Var = new cn0(am1Var2, 3);
                                            if (!tn1Var.d) {
                                                tn1Var.d = true;
                                                Thread thread = new Thread(new Runnable() { // from class: sn1
                                                    /* JADX WARN: Code restructure failed: missing block: B:150:0x01b8, code lost:
                                                    
                                                        r2.releaseOutputBuffer(r8, false);
                                                     */
                                                    /* JADX WARN: Removed duplicated region for block: B:127:0x024d A[Catch: all -> 0x01ac, Exception -> 0x01af, TryCatch #1 {Exception -> 0x01af, blocks: (B:106:0x017a, B:109:0x01b4, B:150:0x01b8, B:113:0x01c2, B:118:0x01d5, B:120:0x0203, B:125:0x0221, B:127:0x024d, B:129:0x0278, B:144:0x0212, B:152:0x0190, B:154:0x0194, B:159:0x01a8), top: B:105:0x017a }] */
                                                    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
                                                    /* JADX WARN: Removed duplicated region for block: B:134:0x027d A[EDGE_INSN: B:134:0x027d->B:135:0x027d BREAK  A[LOOP:1: B:33:0x00ac->B:133:0x00ac], SYNTHETIC] */
                                                    /* JADX WARN: Removed duplicated region for block: B:143:0x025b  */
                                                    /* JADX WARN: Removed duplicated region for block: B:55:0x02ba A[Catch: Exception -> 0x029b, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x029b, blocks: (B:55:0x02ba, B:56:0x0298, B:138:0x0295), top: B:2:0x0019 }] */
                                                    /* JADX WARN: Removed duplicated region for block: B:58:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                                    /* JADX WARN: Removed duplicated region for block: B:70:0x02c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                                    /* JADX WARN: Removed duplicated region for block: B:74:0x02c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                                    @Override // java.lang.Runnable
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                        To view partially-correct add '--show-bad-code' argument
                                                    */
                                                    public final void run() {
                                                        /*
                                                            Method dump skipped, instructions count: 722
                                                            To view this dump add '--comments-level debug' option
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn1.run():void");
                                                    }
                                                }, "VintageAudioPreview");
                                                tn1Var.e = thread;
                                                thread.start();
                                            }
                                        }
                                        Log.d("Recording", "Started video playback (encoder pre-allocated)");
                                    }
                                }
                                p5.a = SystemClock.elapsedRealtime();
                                TapeeApp.u.b(null, "recording_start");
                                return;
                            }
                            so0 so0Var4 = o01Var4.Z;
                            if (so0Var4 != null && so0Var4.c()) {
                                o01Var4.E();
                            }
                        } else {
                            Log.e("RecordableRender", "startRecording: size del contenuto non ancora nota (" + i + "x" + i2 + ")");
                        }
                    }
                    synchronized (mainActivity11.n1) {
                        mainActivity11.n1.pollLast();
                    }
                    kr1.I(mainActivity11, "Couldn't start recording, try again", false);
                    p5.a("Recording start failed");
                    return;
                }
                return;
            default:
                this.q.D0();
                return;
        }
    }
}
