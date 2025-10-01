package martinezruiz.javier.teatrocallejero;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class EmailLinkActivity extends AppCompatActivity {


        private FirebaseAuth auth;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_email_link);
            auth = FirebaseAuth.getInstance();

            handleSignInLink();
        }

        private void handleSignInLink() {
            Intent intent = getIntent();
            Uri deepLink = intent.getData();

            if (deepLink != null && auth.isSignInWithEmailLink(deepLink.toString())) {
                SharedPreferences prefs = getSharedPreferences("prefs", MODE_PRIVATE);
                String email = prefs.getString("email", null);

                if (email == null) {
                    askForEmail(deepLink.toString());
                } else {
                    signInWithLink(email, deepLink.toString());
                }
            } else {
                Toast.makeText(this, "Link inválido o expirado.", Toast.LENGTH_SHORT).show();
            }
        }

        private void askForEmail(String link) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Introduce tu email");

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
            builder.setView(input);

            builder.setPositiveButton("Confirmar", (dialog, which) -> {
                String email = input.getText().toString().trim();
                if (!email.isEmpty()) {
                    signInWithLink(email, link);
                } else {
                    Toast.makeText(this, "Email requerido", Toast.LENGTH_SHORT).show();
                }
            });

            builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());

            builder.show();
        }

        private void signInWithLink(String email, String link) {
            auth.signInWithEmailLink(email, link)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            FirebaseUser user = task.getResult().getUser();
                            Toast.makeText(this, "Sesión iniciada: " + user.getEmail(), Toast.LENGTH_LONG).show();

                            // Continúa a tu actividad principal
                            startActivity(new Intent(this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        }
    }

