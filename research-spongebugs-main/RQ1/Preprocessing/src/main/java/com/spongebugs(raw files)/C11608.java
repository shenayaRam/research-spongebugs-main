package com.sorald;
public class C11608{
// subclasses should override this if they want onEvent to be supported
public boolean isOnEventSupported() {
    return false;
}

public final void onEvent() {
    if (!isOnEventSupported()) {
        throw new UnsupportedOperationException("onEvent is not supported");
    }
    doOnEvent();
}

protected void doOnEvent() {
    // do nothing : subclasses should override this if they want onEvent to do something useful
}

}
