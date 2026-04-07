package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ViewContactsActivity extends AppCompatActivity {

    private static final String TAG = "ViewContacts";

    private ListView contactsListView;
    private DatabaseReference databaseReference;
    private ArrayList<String> contactsList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_contacts);

        contactsListView = findViewById(R.id.contactsListView);
        if (contactsListView == null) {
            Toast.makeText(this, "ListView not found in layout (contactsListView)", Toast.LENGTH_LONG).show();
            Log.e(TAG, "contactsListView is null");
            return;
        }

        databaseReference = FirebaseDatabase.getInstance().getReference("contacts");
        contactsList = new ArrayList<>();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactsList);
        contactsListView.setAdapter(adapter);

        displayContacts();
    }

    private void displayContacts() {
        Log.d(TAG, "displayContacts called");

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                contactsList.clear();
                Log.d(TAG, "onDataChange: children count = " + dataSnapshot.getChildrenCount());

                if (!dataSnapshot.exists() || !dataSnapshot.hasChildren()) {
                    Toast.makeText(ViewContactsActivity.this,
                            "No contacts found. Please add a contact number first.",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                for (DataSnapshot contactSnapshot : dataSnapshot.getChildren()) {
                    Object nameObj = contactSnapshot.child("name").getValue();
                    Object numberObj = contactSnapshot.child("number").getValue();

                    Log.d(TAG, "Raw contact: name=" + nameObj + " (" +
                            (nameObj != null ? nameObj.getClass().getSimpleName() : "null") + "), " +
                            "number=" + numberObj + " (" +
                            (numberObj != null ? numberObj.getClass().getSimpleName() : "null") + ")");

                    if (nameObj != null && numberObj != null) {
                        String name = nameObj.toString();     // works for String OR Long
                        String number = numberObj.toString(); // works for String OR Long
                        contactsList.add(name + " - " + number);
                    }
                }

                if (contactsList.isEmpty()) {
                    Toast.makeText(ViewContactsActivity.this,
                            "No valid contacts found. Please add a contact number first.",
                            Toast.LENGTH_SHORT).show();
                } else {
                    adapter.notifyDataSetChanged();
                    Log.d(TAG, "Contacts displayed: " + contactsList.size());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e(TAG, "Failed to load contacts: " + databaseError.getMessage());
                Toast.makeText(ViewContactsActivity.this,
                        "Failed to load contacts: " + databaseError.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
