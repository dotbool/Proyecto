package martinezruiz.javier.teatrocallejero.ui;

import android.os.Bundle;

import androidx.preference.PreferenceFragmentCompat;

import martinezruiz.javier.teatrocallejero.R;

public class SettingsFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey);
    }
}