/*
 * Decompiled with CFR 0.152.
 */
package a;

import java.util.Vector;

public class O
extends Vector {
    private String F;

    public O(String string) {
        this.F = string;
    }

    private O() {
    }

    public synchronized void aL() {
        super.removeAllElements();
    }

    public synchronized boolean a(Object object) {
        return super.removeElement(object);
    }

    public synchronized void o(int n2) {
        super.removeElementAt(n2);
    }

    public synchronized void b(Object object) {
        if (this.size() > 1000) {
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||" + this.F + " num= " + this.size());
        }
        super.addElement(object);
    }

    public synchronized void a(Object object, int n2) {
        if (this.size() > 1000) {
            System.out.println("||||||||||||||||||||||||||||||||||||||||||||" + this.F + " num= " + this.size());
        }
        super.insertElementAt(object, n2);
    }
}

