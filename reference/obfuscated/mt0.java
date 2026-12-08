package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mt0 implements Handler.Callback, ServiceConnection {
    public final Context p;
    public final Handler q;
    public final HashMap r = new HashMap();
    public HashSet s = new HashSet();

    public mt0(Context context) {
        this.p = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.q = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(lt0 lt0Var) {
        boolean z;
        ArrayDeque arrayDeque = lt0Var.d;
        ComponentName componentName = lt0Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (lt0Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.p;
            boolean bindService = context.bindService(component, this, 33);
            lt0Var.b = bindService;
            if (bindService) {
                lt0Var.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = lt0Var.b;
        }
        if (!z || lt0Var.c == null) {
            b(lt0Var);
            return;
        }
        while (true) {
            jt0 jt0Var = (jt0) arrayDeque.peek();
            if (jt0Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + jt0Var);
                }
                jt0Var.a(lt0Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(lt0Var);
    }

    public final void b(lt0 lt0Var) {
        ComponentName componentName = lt0Var.a;
        ArrayDeque arrayDeque = lt0Var.d;
        Handler handler = this.q;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = lt0Var.e;
        int i2 = i + 1;
        lt0Var.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + lt0Var.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        ed0 ed0Var = null;
        if (i == 0) {
            jt0 jt0Var = (jt0) message.obj;
            String string = Settings.Secure.getString(this.p.getContentResolver(), "enabled_notification_listeners");
            synchronized (nt0.b) {
                if (string != null) {
                    try {
                        if (!string.equals(nt0.c)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            nt0.d = hashSet2;
                            nt0.c = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = nt0.d;
            }
            if (!hashSet.equals(this.s)) {
                this.s = hashSet;
                List<ResolveInfo> queryIntentServices = this.p.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.r.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.r.put(componentName2, new lt0(componentName2));
                    }
                }
                Iterator it2 = this.r.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        lt0 lt0Var = (lt0) entry.getValue();
                        if (lt0Var.b) {
                            this.p.unbindService(this);
                            lt0Var.b = false;
                        }
                        lt0Var.c = null;
                        it2.remove();
                    }
                }
            }
            for (lt0 lt0Var2 : this.r.values()) {
                lt0Var2.d.add(jt0Var);
                a(lt0Var2);
            }
        } else if (i == 1) {
            kt0 kt0Var = (kt0) message.obj;
            ComponentName componentName3 = kt0Var.a;
            IBinder iBinder = kt0Var.b;
            lt0 lt0Var3 = (lt0) this.r.get(componentName3);
            if (lt0Var3 != null) {
                int i2 = dd0.p;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(ed0.d);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ed0)) {
                        cd0 cd0Var = new cd0();
                        cd0Var.p = iBinder;
                        ed0Var = cd0Var;
                    } else {
                        ed0Var = (ed0) queryLocalInterface;
                    }
                }
                lt0Var3.c = ed0Var;
                lt0Var3.e = 0;
                a(lt0Var3);
                return true;
            }
        } else if (i == 2) {
            lt0 lt0Var4 = (lt0) this.r.get((ComponentName) message.obj);
            if (lt0Var4 != null) {
                if (lt0Var4.b) {
                    this.p.unbindService(this);
                    lt0Var4.b = false;
                }
                lt0Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            lt0 lt0Var5 = (lt0) this.r.get((ComponentName) message.obj);
            if (lt0Var5 != null) {
                a(lt0Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.q.obtainMessage(1, new kt0(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.q.obtainMessage(2, componentName).sendToTarget();
    }
}
