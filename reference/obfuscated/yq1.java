package defpackage;

import android.database.sqlite.SQLiteDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yq1 extends x31 {
    public final /* synthetic */ WorkDatabase_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(WorkDatabase_Impl workDatabase_Impl) {
        super(20);
        this.a = workDatabase_Impl;
    }

    @Override // defpackage.x31
    public final void createAllTables(uc1 uc1Var) {
        SQLiteDatabase sQLiteDatabase = ((t70) uc1Var).p;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    @Override // defpackage.x31
    public final void dropAllTables(uc1 uc1Var) {
        List list;
        List list2;
        List list3;
        SQLiteDatabase sQLiteDatabase = ((t70) uc1Var).p;
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        list = workDatabase_Impl.mCallbacks;
        if (list != null) {
            list2 = workDatabase_Impl.mCallbacks;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                list3 = workDatabase_Impl.mCallbacks;
                ((oi) list3.get(i)).getClass();
            }
        }
    }

    @Override // defpackage.x31
    public final void onCreate(uc1 uc1Var) {
        List list;
        List list2;
        List list3;
        WorkDatabase_Impl workDatabase_Impl = this.a;
        list = workDatabase_Impl.mCallbacks;
        if (list != null) {
            list2 = workDatabase_Impl.mCallbacks;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                list3 = workDatabase_Impl.mCallbacks;
                ((oi) list3.get(i)).getClass();
            }
        }
    }

    @Override // defpackage.x31
    public final void onOpen(uc1 uc1Var) {
        List list;
        List list2;
        List list3;
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.mDatabase = uc1Var;
        ((t70) uc1Var).p.execSQL("PRAGMA foreign_keys = ON");
        workDatabase_Impl.internalInitInvalidationTracker(uc1Var);
        list = workDatabase_Impl.mCallbacks;
        if (list != null) {
            list2 = workDatabase_Impl.mCallbacks;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                list3 = workDatabase_Impl.mCallbacks;
                ((oi) list3.get(i)).a(uc1Var);
            }
        }
    }

    @Override // defpackage.x31
    public final void onPreMigrate(uc1 uc1Var) {
        fu1.n(uc1Var);
    }

    @Override // defpackage.x31
    public final y31 onValidateSchema(uc1 uc1Var) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new ae1(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap.put("prerequisite_id", new ae1(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        hashSet.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new de1("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new de1("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        ee1 ee1Var = new ee1("Dependency", hashMap, hashSet, hashSet2);
        ee1 a = ee1.a(uc1Var, "Dependency");
        if (!ee1Var.equals(a)) {
            return new y31(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + ee1Var + "\n Found:\n" + a);
        }
        HashMap hashMap2 = new HashMap(30);
        hashMap2.put(FacebookMediationAdapter.KEY_ID, new ae1(1, 1, FacebookMediationAdapter.KEY_ID, "TEXT", null, true));
        hashMap2.put("state", new ae1(0, 1, "state", "INTEGER", null, true));
        hashMap2.put("worker_class_name", new ae1(0, 1, "worker_class_name", "TEXT", null, true));
        hashMap2.put("input_merger_class_name", new ae1(0, 1, "input_merger_class_name", "TEXT", null, true));
        hashMap2.put("input", new ae1(0, 1, "input", "BLOB", null, true));
        hashMap2.put("output", new ae1(0, 1, "output", "BLOB", null, true));
        hashMap2.put("initial_delay", new ae1(0, 1, "initial_delay", "INTEGER", null, true));
        hashMap2.put("interval_duration", new ae1(0, 1, "interval_duration", "INTEGER", null, true));
        hashMap2.put("flex_duration", new ae1(0, 1, "flex_duration", "INTEGER", null, true));
        hashMap2.put("run_attempt_count", new ae1(0, 1, "run_attempt_count", "INTEGER", null, true));
        hashMap2.put("backoff_policy", new ae1(0, 1, "backoff_policy", "INTEGER", null, true));
        hashMap2.put("backoff_delay_duration", new ae1(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        hashMap2.put("last_enqueue_time", new ae1(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        hashMap2.put("minimum_retention_duration", new ae1(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        hashMap2.put("schedule_requested_at", new ae1(0, 1, "schedule_requested_at", "INTEGER", null, true));
        hashMap2.put("run_in_foreground", new ae1(0, 1, "run_in_foreground", "INTEGER", null, true));
        hashMap2.put("out_of_quota_policy", new ae1(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        hashMap2.put("period_count", new ae1(0, 1, "period_count", "INTEGER", "0", true));
        hashMap2.put("generation", new ae1(0, 1, "generation", "INTEGER", "0", true));
        hashMap2.put("next_schedule_time_override", new ae1(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        hashMap2.put("next_schedule_time_override_generation", new ae1(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        hashMap2.put("stop_reason", new ae1(0, 1, "stop_reason", "INTEGER", "-256", true));
        hashMap2.put("required_network_type", new ae1(0, 1, "required_network_type", "INTEGER", null, true));
        hashMap2.put("requires_charging", new ae1(0, 1, "requires_charging", "INTEGER", null, true));
        hashMap2.put("requires_device_idle", new ae1(0, 1, "requires_device_idle", "INTEGER", null, true));
        hashMap2.put("requires_battery_not_low", new ae1(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        hashMap2.put("requires_storage_not_low", new ae1(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        hashMap2.put("trigger_content_update_delay", new ae1(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        hashMap2.put("trigger_max_content_delay", new ae1(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        hashMap2.put("content_uri_triggers", new ae1(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new de1("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new de1("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        ee1 ee1Var2 = new ee1("WorkSpec", hashMap2, hashSet3, hashSet4);
        ee1 a2 = ee1.a(uc1Var, "WorkSpec");
        if (!ee1Var2.equals(a2)) {
            return new y31(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + ee1Var2 + "\n Found:\n" + a2);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new ae1(1, 1, "tag", "TEXT", null, true));
        hashMap3.put("work_spec_id", new ae1(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new de1("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        ee1 ee1Var3 = new ee1("WorkTag", hashMap3, hashSet5, hashSet6);
        ee1 a3 = ee1.a(uc1Var, "WorkTag");
        if (!ee1Var3.equals(a3)) {
            return new y31(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + ee1Var3 + "\n Found:\n" + a3);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new ae1(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap4.put("generation", new ae1(2, 1, "generation", "INTEGER", "0", true));
        hashMap4.put("system_id", new ae1(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        ee1 ee1Var4 = new ee1("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        ee1 a4 = ee1.a(uc1Var, "SystemIdInfo");
        if (!ee1Var4.equals(a4)) {
            return new y31(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + ee1Var4 + "\n Found:\n" + a4);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put(MediationMetaData.KEY_NAME, new ae1(1, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        hashMap5.put("work_spec_id", new ae1(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new de1("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        ee1 ee1Var5 = new ee1("WorkName", hashMap5, hashSet8, hashSet9);
        ee1 a5 = ee1.a(uc1Var, "WorkName");
        if (!ee1Var5.equals(a5)) {
            return new y31(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + ee1Var5 + "\n Found:\n" + a5);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new ae1(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap6.put("progress", new ae1(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new be1("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
        ee1 ee1Var6 = new ee1("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        ee1 a6 = ee1.a(uc1Var, "WorkProgress");
        if (!ee1Var6.equals(a6)) {
            return new y31(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + ee1Var6 + "\n Found:\n" + a6);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new ae1(1, 1, "key", "TEXT", null, true));
        hashMap7.put("long_value", new ae1(0, 1, "long_value", "INTEGER", null, false));
        ee1 ee1Var7 = new ee1("Preference", hashMap7, new HashSet(0), new HashSet(0));
        ee1 a7 = ee1.a(uc1Var, "Preference");
        if (ee1Var7.equals(a7)) {
            return new y31(true, null);
        }
        return new y31(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + ee1Var7 + "\n Found:\n" + a7);
    }

    @Override // defpackage.x31
    public final void onPostMigrate(uc1 uc1Var) {
    }
}
