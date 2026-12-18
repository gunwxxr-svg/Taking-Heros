package mf.org.apache.xerces.impl.xs.identity;

/* JADX INFO: loaded from: classes4.dex */
public class UniqueOrKey extends IdentityConstraint {
    public UniqueOrKey(String namespace, String identityConstraintName, String elemName, short type) {
        super(namespace, identityConstraintName, elemName);
        this.type = type;
    }
}
