package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class x31 {
    public final int version;

    public x31(int i) {
        this.version = i;
    }

    public abstract void createAllTables(uc1 uc1Var);

    public abstract void dropAllTables(uc1 uc1Var);

    public abstract void onCreate(uc1 uc1Var);

    public abstract void onOpen(uc1 uc1Var);

    public abstract void onPostMigrate(uc1 uc1Var);

    public abstract void onPreMigrate(uc1 uc1Var);

    public abstract y31 onValidateSchema(uc1 uc1Var);

    public void validateMigration(uc1 uc1Var) {
        uc1Var.getClass();
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
