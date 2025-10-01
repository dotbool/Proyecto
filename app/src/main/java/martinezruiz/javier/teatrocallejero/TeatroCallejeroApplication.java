package martinezruiz.javier.teatrocallejero;

import android.app.Application;
import android.os.Bundle;
import android.os.PersistableBundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class TeatroCallejeroApplication extends Application {

    @Override
    public void onCreate() {
        appContainer = new AppContainer(this);
        super.onCreate();

    }

    public AppContainer appContainer;

}
