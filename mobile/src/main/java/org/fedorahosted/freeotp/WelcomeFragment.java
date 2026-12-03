package org.fedorahosted.freeotp;

import static org.fedorahosted.freeotp.OnBoardingActivity.COMPLETED_ONBOARDING;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class WelcomeFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_welcome, container, false);
        Button startButton = view.findViewById(R.id.button_get_started);
        startButton.setOnClickListener(v -> {
            SharedPreferences.Editor editor =
                    PreferenceManager.getDefaultSharedPreferences(requireContext()).edit();
            editor.putBoolean(COMPLETED_ONBOARDING, true).apply();
            requireActivity().finish();
        });
        return view;
    }
}
