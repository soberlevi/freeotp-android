package org.fedorahosted.freeotp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import org.fedorahosted.freeotp.databinding.ActivityManualAddBinding;
import org.fedorahosted.freeotp.main.Activity;
import org.fedorahosted.freeotp.utils.SystemBarInsets;
import org.fedorahosted.freeotp.utils.UserNotifier;

public class ManualAdd extends AppCompatActivity {
    ActivityManualAddBinding mBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mBinding = ActivityManualAddBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());
        SystemBarInsets.apply(this);

        /* Toolbar */
        setSupportActionBar(mBinding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        mBinding.add.setOnClickListener(v -> {
            if (!inputValid()) {
                return;
            }

            Intent intent = new Intent();
            intent.setData(makeUri());
            setResult(Activity.RESULT_OK, intent);
            finish();
        });
    }

    private Uri makeUri() {
        // Standard defaults used by most authenticators:
        // TOTP, SHA1, 6 digits, 30 second period.
        String issuer = mBinding.issuer.getText().toString().trim();
        String account = mBinding.account.getText().toString().trim();
        String secret = mBinding.secret.getText().toString()
                .replaceAll("[\\s-]", "").toUpperCase(java.util.Locale.US);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("otpauth")
                .authority("totp")
                .appendPath(issuer + ":" + account)
                .appendQueryParameter("secret", secret)
                .appendQueryParameter("issuer", issuer)
                .appendQueryParameter("algorithm", "SHA1")
                .appendQueryParameter("digits", "6")
                .appendQueryParameter("period", "30");
        return builder.build();
    }

    private boolean inputValid() {
        String issuer = mBinding.issuer.getText().toString().trim();
        String account = mBinding.account.getText().toString().trim();
        String secret = mBinding.secret.getText().toString();
        @StringRes int msgId = 0;

        if (TextUtils.isEmpty(issuer)) {
            msgId = R.string.manual_empty_issuer;
        } else if (TextUtils.isEmpty(account)) {
            msgId = R.string.manual_empty_account;
        } else if (TextUtils.isEmpty(secret.trim())) {
            msgId = R.string.manual_empty_secret;
        } else if (issuer.contains(":") || account.contains(":")) {
            msgId = R.string.manual_malformed_issuer_account;
        }

        if (msgId != 0) {
            UserNotifier.show(this, msgId);
            return false;
        } else {
            return true;
        }
    }
}
