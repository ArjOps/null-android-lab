package com.nullx.app;
public class NativeBridge {
    static { System.loadLibrary("nullapp"); }
    public static native String keyPartA();
    public static native String getNativeFlag();
}
