package defpackage;

import java.util.Iterator;

public final class tu implements u61 {
    public final Object b;
    public final Object c;

    public tu(CharSequence charSequence, s80 mapper) {
        if (charSequence == null) throw new NullPointerException("charSequence");
        this.b = charSequence;
        this.c = mapper;
    }

    @Override
    public Iterator iterator() {
        return new s10(this);
    }
}
