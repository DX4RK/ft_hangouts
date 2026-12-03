package com.example.ft_hangouts;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.ft_hangouts.db.DatabaseHelper;
import com.example.ft_hangouts.model.Contact;

public class ContactDetailActivity extends Activity {
    private DatabaseHelper db;
    private TextView contactName;
    private TextView phone;
    private TextView email;
    private TextView address;
    private ImageView avatar;
    private TextView avatarLetter;
    private int contactId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.contact);

        db = DatabaseHelper.getInstance(this);
        contactId = getIntent().getIntExtra(MainActivity.EXTRA_CONTACT_ID, -1);

        contactName = findViewById(R.id.contactName);
        phone = findViewById(R.id.contactPhone);
        email = findViewById(R.id.contactEmail);
        address = findViewById(R.id.contactAddress);
        avatar = findViewById(R.id.avatarImage);
        avatarLetter = findViewById(R.id.avatar);

        findViewById(R.id.closeButton).setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        HeaderColor.apply(this);

        Contact existing = db.getContact(contactId);
        if (existing == null) {
            finish();
            return;
        }

        contactName.setText(ContactViews.fullName(this, existing));
        phone.setText(existing.getPhone());
        email.setText(existing.getEmail());
        address.setText(existing.getAddress());
        ContactViews.bindAvatar(existing, avatarLetter, avatar);
    }
}
