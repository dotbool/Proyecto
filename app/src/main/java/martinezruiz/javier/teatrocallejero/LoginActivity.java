package martinezruiz.javier.teatrocallejero;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL;

import androidx.appcompat.widget.AppCompatButton;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.GetCredentialException;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;

import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;

import java.util.Objects;
import java.util.concurrent.Executors;

import martinezruiz.javier.teatrocallejero.databinding.ActivityLoginBinding;

//https://github.com/firebase/snippets-android/blob/2f665118f1adb437549a66b2b5c2cc427fbadddc/auth/app/src/main/java/com/google/firebase/quickstart/auth/GoogleSignInActivity.java#L88-L97
public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

//        Bundle extras = getIntent().getExtras();
        binding = ActivityLoginBinding.inflate(getLayoutInflater());

        mAuth = FirebaseAuth.getInstance();
        credentialManager = CredentialManager.create(getBaseContext());

//        if (extras != null) {
//            isLogin = extras.getBoolean("login"); //La actividad login nos trae el email del user
//            if (isLogin) {
//                signOut();
//                resultLogoutActivity();
//            }
//        }


        setContentView(binding.getRoot());
        userEmail = binding.etUsername;
        userPassword = binding.editTextPassword;
        buttonCreateAccount = binding.buttonCreateAccount;
        buttonLogin = binding.buttonLogin;




        //CREATE ACCOUNT

        buttonCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                enableModal();
                email = userEmail.getText().toString();
                String password = userPassword.getText().toString();

                if (!email.isEmpty() && !password.isEmpty()) {

                        sendEmailLink();
                        disableModal();
//                    mAuth.createUserWithEmailAndPassword(email, password)
//                            .addOnCompleteListener(LoginActivity.this, new OnCompleteListener<AuthResult>() {
//                                @Override
//                                public void onComplete(@NonNull Task<AuthResult> task) {
//                                    if (task.isSuccessful()) {
//                                        // Sign in success, update UI with the signed-in user's information
//                                        Log.d(TAG, "createUserWithEmail:success");
//                                        currentUser = mAuth.getCurrentUser();
//                                        mAuth.sendSignInLinkToEmail(email, actionCodeSettings)
//                                                .addOnCompleteListener(new OnCompleteListener<Void>() {
//                                                    @Override
//                                                    public void onComplete(@NonNull Task<Void> task) {
//                                                        if (task.isSuccessful()) {
//                                                            Log.d(TAG, "Email sent.");
//                                                            Snackbar.make(binding.getRoot(), "Revisa tu email", Snackbar.LENGTH_SHORT).show();
//                                                            disableModal();
//                                                            getSharedPreferences("prefs", MODE_PRIVATE)
//                                                                    .edit()
//                                                                    .putString("email", email)
//                                                                    .apply();
//
//                                                        }
//                                                        else{
//                                                            Log.d(TAG, "Email NOSENT.");
//                                                            disableModal();
//
//
//                                                        }
//                                                    }
//                                                });
//
//                                    } else {
//                                        // If sign in fails, display a message to the user.
//                                        Log.w(TAG, "createUserWithEmail:failure", task.getException());
//                                        Snackbar.make(binding.getRoot(), Objects.requireNonNull(Objects.requireNonNull(task.getException()).getMessage()), Snackbar.LENGTH_SHORT).show();
//                                        disableModal();
//
//
//                                    }
//                                }
//                            });
                }
            }
        });



        buttonLogin.setOnClickListener(v -> {
            enableModal();
            email = userEmail.getText().toString();
            String password = userPassword.getText().toString();
            if(!email.isEmpty() && !password.isEmpty()) {

                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    // Sign in success, update UI with the signed-in user's information
                                    Log.d(TAG, "signInWithEmail:success");
                                    currentUser = mAuth.getCurrentUser();
                                    if(currentUser!=null){
                                        if(currentUser.isEmailVerified()) {
                                            resultLoginActivity();

                                        }
                                        else{
                                            Snackbar.make(binding.getRoot(), "Debe verificar su emaiil", Snackbar.LENGTH_SHORT).show();
                                            disableModal();
                                        }
                                    }

                                } else {
                                    // If sign in fails, display a message to the user.
                                    Log.w(TAG, "signInWithEmail:failure", task.getException());
                                    Snackbar.make(binding.getRoot(), Objects.requireNonNull(Objects.requireNonNull(task.getException()).getMessage()), Snackbar.LENGTH_SHORT).show();
                                    disableModal();
                                }
                            }
                        });
            }

        });

        binding.buttonGoogleLogin.setOnClickListener(v -> {
            launchCredentialManager();
        });
    }

    private void sendEmailLink(){

        email = userEmail.getText().toString();
        String password = userPassword.getText().toString();
        if(!email.isEmpty() && !password.isEmpty()) {

            ActionCodeSettings actionCodeSettings =
                    ActionCodeSettings.newBuilder()
                            // URL you want to redirect back to. The domain (www.example.com) for this
                            // URL must be whitelisted in the Firebase Console.
//                    .setUrl("https://www.example.com/finishSignUp?cartId=1234")
                            .setHandleCodeInApp(true)
                            .setUrl("https://teatrocallejero.firebaseapp.com")
                            // This must be true
                            .setAndroidPackageName(
                                    "martinezruiz.javier.teatrocallejero",
                                    true, /* installIfNotAvailable */
                                    "12"    /* minimumVersion */)
                            .build();

            mAuth.sendSignInLinkToEmail(email, actionCodeSettings)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            getSharedPreferences("prefs", MODE_PRIVATE)
                                    .edit()
                                    .putString("email", email)
                                    .apply();
                            Snackbar.make(binding.getRoot(), "Correo enviado. Revisa tu email.", Snackbar.LENGTH_LONG).show();
                        } else {
                            Snackbar.make(binding.getRoot(), "Error al enviar email.", Toast.LENGTH_SHORT).show();
                        }
                    });
        }

    }


    private void launchCredentialManager() {
        // [START create_credential_manager_request]
        // Instantiate a Google sign-in request

        //esta ui es la del botón
        GetSignInWithGoogleOption googleIdOption =
                new GetSignInWithGoogleOption.Builder(getString(R.string.default_web_client_id))
                        .build();
//        GetGoogleIdOption googleIdOption = new GetGoogleIdOption.Builder()
//                .setFilterByAuthorizedAccounts(true)
//                .setServerClientId(getString(R.string.default_web_client_id))
////                .setAutoSelectEnabled(true)
//                .build();


        // Create the Credential Manager request
        //Atención con el import, es androidx aunque en la doc oficial no viene
//        https://stackoverflow.com/questions/78952933/google-credential-manager-for-api-26
        GetCredentialRequest request = new GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build();
        // [END create_credential_manager_request]

        // Launch Credential Manager UI
        credentialManager.getCredentialAsync(
                getBaseContext(),
                request,
                new CancellationSignal(),
                Executors.newSingleThreadExecutor(),
                new CredentialManagerCallback<>() {
                    @Override
                    public void onError(@NonNull GetCredentialException e) {

                        //Aqui para cuando pulsamos fuera
                        Log.e(TAG, "Couldn't retrieve user's credentials: " + e.getLocalizedMessage());

                    }

                    @Override
                    public void onResult(GetCredentialResponse result) {
                        // Extract credential from the result returned by Credential Manager
                        handleSignIn(result.getCredential());
                    }


                }
        );
    }

    // [START handle_sign_in]
    private void handleSignIn(Credential credential) {
        // Check if credential is of type Google ID
        //cuidado el 11 no lo soporta, el instance of con variable declarada
        if (credential instanceof CustomCredential customCredential
                && credential.getType().equals(TYPE_GOOGLE_ID_TOKEN_CREDENTIAL)) {
            // Create Google ID Token
            Bundle credentialData = customCredential.getData();
            GoogleIdTokenCredential googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credentialData);

            // Sign in to Firebase with using the token
            firebaseAuthWithGoogle(googleIdTokenCredential.getIdToken());
        } else {
            Log.w(TAG, "Credential is not of type Google ID!");
        }
    }

    // [START auth_with_google]
    private void firebaseAuthWithGoogle(String idToken) {
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, update UI with the signed-in user's information
                        Log.d(TAG, "signInWithCredential:success");
                        currentUser = mAuth.getCurrentUser();
                        resultLoginActivity();
                    } else {
                        Log.w(TAG, "signInWithCredential:failure", task.getException());
                    }
                });
    }

    private void signInWithEmailLink(String emailLink){
        mAuth.signInWithEmailLink(email, emailLink)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "Successfully signed in with email link!");
                            AuthResult result = task.getResult();
                            // You can access the new user via result.getUser()
                            // Additional user info profile *not* available via:
                            // result.getAdditionalUserInfo().getProfile() == null
                            // You can check if the user is new or existing:
                            // result.getAdditionalUserInfo().isNewUser()
                        } else {
                            Log.e(TAG, "Error signing in with email link", task.getException());
                        }
                    }
                });
    }



    // [START sign_out]
    private void signOut() {
        // Firebase sign out

        // When a user signs out, clear the current user credential state from all credential providers.
        ClearCredentialStateRequest clearRequest = new ClearCredentialStateRequest();
        credentialManager.clearCredentialStateAsync(
                clearRequest,
                new CancellationSignal(),
                Executors.newSingleThreadExecutor(),
                new CredentialManagerCallback<>() {
                    @Override
                    public void onResult(@NonNull Void result) {
                        //aqui hay que deslogarse
                        Log.d(TAG, "onResult: Nos deslogamos");
                        mAuth.signOut();

                    }

                    @Override
                    public void onError(@NonNull ClearCredentialException e) {
                        Log.e(TAG, "Couldn't clear user credentials: " + e.getLocalizedMessage());
                    }
                });
    }
    // [END sign_out]

    private void resultLoginActivity() {
        Intent resultEmail = new Intent();
        resultEmail.putExtra("currentUser", currentUser.getEmail());
        setResult(Activity.RESULT_OK, resultEmail);
        finish();
    }

    private void resultLogoutActivity() {
        Intent resultLogout = new Intent();
        resultLogout.putExtra("login", false);
        setResult(Activity.RESULT_OK, resultLogout);
        finish();
    }

    private void enableModal() {
        Log.d(TAG, "run: " +binding.modal.getVisibility());

        binding.modal.setVisibility(VISIBLE);
        binding.modal.bringToFront();
        binding.buttonGoogleLogin.setEnabled(false);

    }

    private void disableModal() {
        binding.modal.setVisibility(GONE);
        binding.buttonGoogleLogin.setEnabled(true);


    }

    @Override
    protected void onStart() {
        super.onStart();
        // Esto es para si se inicia la actividad desde el link de verificación
        //Hay que configurar el manifest para redirigir los aintent a esta actividad

    }





    private CredentialManager credentialManager;
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private static final String TAG = "LoginActivity";

    ActivityLoginBinding binding;
    private EditText userEmail;
    private EditText userPassword;
    private Button buttonLogin;
    private Button buttonCreateAccount;
    private AppCompatButton buttonGoggleLogin;

    private boolean isLogin;

    private String email;


}
