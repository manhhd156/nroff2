/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.SocketConnection
 */
package a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

public final class aC {
    SocketConnection a;

    public aC(String string, int n2) {
        try {
            this.a = (SocketConnection)Connector.open((String)("socket://" + string + ":" + n2));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public final void dl() {
        try {
            this.a.close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public final DataOutputStream java_io_DataOutputStream_b() {
        try {
            return this.a.openDataOutputStream();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public final DataInputStream java_io_DataInputStream_b() {
        try {
            return this.a.openDataInputStream();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }
}

