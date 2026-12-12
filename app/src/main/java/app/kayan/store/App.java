package app.kayan.store;

import android.app.Application;

public class App extends Application {
    public static App ctx;

    @Override public void onCreate() {
        super.onCreate();
        ctx = this;
        Store.init(this);
        Lang.init(this);
        Img.init(this);
    }
}
