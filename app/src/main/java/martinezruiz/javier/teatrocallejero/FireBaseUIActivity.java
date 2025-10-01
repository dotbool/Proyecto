package martinezruiz.javier.teatrocallejero;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

import com.firebase.ui.auth.AuthUI;
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract;
import com.firebase.ui.auth.data.model.FirebaseAuthUIAuthenticationResult;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Arrays;
import java.util.List;

public class FireBaseUIActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mAuth = FirebaseAuth.getInstance();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    private void signIn() {

        List<AuthUI.IdpConfig> providers = Arrays.asList(
                new AuthUI.IdpConfig.EmailBuilder().build(),
                new AuthUI.IdpConfig.GoogleBuilder().build()
        );

        Intent signInIntent = AuthUI.getInstance()
                .createSignInIntentBuilder()
                .setAvailableProviders(providers)
                .setLogo(R.drawable.login_img)     // Set logo drawable
                .setTheme(R.style.Base_Theme_TeatroCallejero)      // Set theme
                .build();
        signInLauncher.launch(signInIntent);
        //javiermaruiz@gmail.com

    }

    private final ActivityResultLauncher<Intent> signInLauncher = registerForActivityResult(
            new FirebaseAuthUIActivityResultContract(),
            new ActivityResultCallback<FirebaseAuthUIAuthenticationResult>() {
                @Override
                public void onActivityResult(FirebaseAuthUIAuthenticationResult result) {
                    onSignInResult(result);

                }
            }
    );

    private void onSignInResult(FirebaseAuthUIAuthenticationResult result){

        if(result.getResultCode() == RESULT_OK){

            user = mAuth.getCurrentUser();
            resultLoginActivity();

        }
        else{
            Snackbar snackLogin = Snackbar.make(this.findViewById(result.getResultCode()),
                    "Error en el logado",
                    3000);
            snackLogin.show();

        }
    }



    private void resultLoginActivity(){
        Intent resultEmail = new Intent();
        resultEmail.putExtra("login", user.getEmail());
        setResult(Activity.RESULT_OK, resultEmail);
        finish();
    }


    //Si la actividad es recreada porque vaya a segundo plano
    //hemos de asegurarnos que se recupera el login o se loguea
    @Override
    protected void onStart() {
        super.onStart();
        user = mAuth.getCurrentUser();

        if (user!=null) {
            resultLoginActivity();
        }
        else {
            signIn();
        }
    }

    private FirebaseAuth mAuth;
    private FirebaseUser user;


}
