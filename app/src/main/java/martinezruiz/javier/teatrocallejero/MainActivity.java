package martinezruiz.javier.teatrocallejero;

import static android.view.View.GONE;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.window.OnBackInvokedDispatcher;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import java.util.Date;
import java.util.Objects;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.CompletableObserver;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import martinezruiz.javier.teatrocallejero.databinding.ActivityMainBinding;
import martinezruiz.javier.teatrocallejero.models.Location;
import martinezruiz.javier.teatrocallejero.models.TheaterEvent;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

//        AppContainer appContainer = ((TeatroCallejeroApplication) getApplication()).appContainer;
//        appContainer.fireBaseRepository
//                .insertTheaterEvent(new TheaterEvent(
//                        new Location(1.0F, 0.2F, "evento"),
//                        new Date().getTime(),
//                        TheaterEvent.TheaterEventState.OPEN))
//                .observeOn(AndroidSchedulers.mainThread())
//                .subscribeOn(Schedulers.io())
//                .subscribe(new CompletableObserver() {
//                    @Override
//                    public void onSubscribe(@NonNull Disposable d) {
//                        Log.d(TAG, "onSubscribe: "+ "INSERTANDO");
//                    }
//
//                    @Override
//                    public void onComplete() {
//                        Log.d(TAG, "onComplete: "+"Sin errrores");
//                    }
//
//                    @Override
//                    public void onError(@NonNull Throwable e) {
//                        Log.d(TAG, "onError: "+e.getMessage());
//                    }
//                });

        OnBackPressedCallback backPressedCallback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {

                if(isLogin) {
                    Intent logoutIntent = new Intent(MainActivity.this, LoginActivity.class);
                    logoutIntent.putExtra("login", true);
                    mLogout.launch(logoutIntent);
                }
                else{}

            }
        };
        getOnBackPressedDispatcher().addCallback(this, backPressedCallback);

//        Intent loginIntent = new Intent(this, FireBaseUIActivity.class);
        Intent loginIntent = new Intent(this, LoginActivity.class);
        mLogin.launch(loginIntent);


//        ------------------------------NAVEGACIÓN-------------------------------------
        //Instanciamos el navHostFragment
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
        }
        NavigationUI.setupWithNavController(binding.navView, navController);
        if(getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE){
            binding.navView.setVisibility(GONE);
        }


    }

    ActivityResultLauncher<Intent> mLogin = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    Log.d("RESULT", Objects.requireNonNull(result.getData().getExtras().getString("currentUser")));
                    currentUser = result.getData().getExtras().getString("currentUser");
                    isLogin = currentUser != null;
                    Log.d(TAG, "onActivityResult: "+ isLogin);
                        mLogin.unregister();
                }
            }
    );


    ActivityResultLauncher<Intent> mLogout = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    Log.d(TAG, "onActivityResult: "+ result.getData().getExtras().getBoolean("login"));
                    isLogin = result.getData().getExtras().getBoolean("login");
                    mLogout.unregister();
                }
            }
    );

    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    @Override
    protected void onStart() {
        super.onStart();

    }

    private boolean isLogin;
    private static final String TAG = "MainActivity";
    private String currentUser;
    NavController navController;

}