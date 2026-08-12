package com.example.lab3_comp1786;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "contact_details";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_CONTACTS = "contacts";

    private static final String COLUMN_ID = "person_id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_DOB = "dob";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_AVATAR = "avatar";

    private static final String CREATE_CONTACT_TABLE =
            "CREATE TABLE " + TABLE_CONTACTS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAME + " TEXT, " +
                    COLUMN_DOB + " TEXT, " +
                    COLUMN_EMAIL + " TEXT, " +
                    COLUMN_AVATAR + " TEXT" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_CONTACT_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    public long insertDetails(String name, String dob, String email, String avatar) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_DOB, dob);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_AVATAR, avatar);

        return db.insert(TABLE_CONTACTS, null, values);
    }

    public String[][] getAllDetailsArray() {
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_CONTACTS,
                new String[]{COLUMN_NAME, COLUMN_DOB, COLUMN_EMAIL, COLUMN_AVATAR},
                null,
                null,
                null,
                null,
                COLUMN_NAME + " ASC"
        );

        String[][] contacts = new String[cursor.getCount()][4];
        int index = 0;

        while (cursor.moveToNext()) {
            contacts[index][0] = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
            contacts[index][1] = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DOB));
            contacts[index][2] = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            contacts[index][3] = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_AVATAR));
            index++;
        }

        cursor.close();
        return contacts;
    }

    public boolean deleteContactByEmail(String email) {
        SQLiteDatabase db = getWritableDatabase();

        int deletedRows = db.delete(
                TABLE_CONTACTS,
                COLUMN_EMAIL + " = ?",
                new String[]{email}
        );

        return deletedRows > 0;
    }
}