package com.example.itassetmanager.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DataBaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "ITAssetManager.db";
    public static final int DATABASE_VERSION = 2;

    // Table names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_ASSETS = "Assets";
    private static final String TABLE_ASSIGNMENTS = "Assignments";
    private static final String TABLE_REQUESTS = "Requests";

    // User columns
    private static final String COL_USER_EMAIL = "email";
    private static final String COL_USER_PASSWORD = "password";
    private static final String COL_USER_ROLE = "role";

    // Asset columns
    private static final String COL_ASSET_ID = "AssetID";
    private static final String COL_ASSET_NAME = "AssetName";
    private static final String COL_ASSET_TYPE = "AssetType";
    private static final String COL_ASSET_DESC = "AssetDescription";

    // Assignment columns
    private static final String COL_ASSIGN_ID = "AssignID";
    private static final String COL_ASSET_ASSIGNED_NAME = "AssetName";
    private static final String COL_ASSIGNED_TO = "AssignedTo";
    private static final String COL_ASSIGN_DATE = "AssignDate";

    // Request columns
    private static final String COL_REQUEST_ID = "RequestID";
    private static final String COL_REQUEST_ASSET_NAME = "AssetName";
    private static final String COL_REQUEST_ASSET_TYPE = "AssetType";
    private static final String COL_REQUEST_REASON = "Reason";
    private static final String COL_REQUESTED_BY = "RequestedBy";

    public DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users table
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_EMAIL + " TEXT PRIMARY KEY, " +
                COL_USER_PASSWORD + " TEXT NOT NULL, " +
                COL_USER_ROLE + " TEXT NOT NULL)");

        // Default admins
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('sinchana@gmail.com', 'admin123', 'admin')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('sahana@gmail.com', 'admin456', 'admin')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('keerthana@gmail.com', 'admin789', 'admin')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('harshita@gmail.com', 'pass1234', 'admin')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('yashaswini@gmail.com', 'secure567', 'admin')");

        // Default user
        db.execSQL("INSERT INTO " + TABLE_USERS + " VALUES ('user@gmail.com', 'user123', 'user')");

        // Assets table
        db.execSQL("CREATE TABLE " + TABLE_ASSETS + " (" +
                COL_ASSET_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ASSET_NAME + " TEXT NOT NULL, " +
                COL_ASSET_TYPE + " TEXT NOT NULL, " +
                COL_ASSET_DESC + " TEXT)");

        // Assignments table
        db.execSQL("CREATE TABLE " + TABLE_ASSIGNMENTS + " (" +
                COL_ASSIGN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ASSET_ASSIGNED_NAME + " TEXT NOT NULL, " +
                COL_ASSIGNED_TO + " TEXT NOT NULL, " +
                COL_ASSIGN_DATE + " TEXT NOT NULL)");

        // Requests table
        db.execSQL("CREATE TABLE " + TABLE_REQUESTS + " (" +
                COL_REQUEST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_REQUEST_ASSET_NAME + " TEXT NOT NULL, " +
                COL_REQUEST_ASSET_TYPE + " TEXT NOT NULL, " +
                COL_REQUEST_REASON + " TEXT NOT NULL, " +
                COL_REQUESTED_BY + " TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSETS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSIGNMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUESTS);
        onCreate(db);
    }

    // Login check
    public Cursor loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE email=? AND password=?", new String[]{email, password});
    }

    // Insert Asset
    public boolean insertAsset(String name, String type, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ASSET_NAME, name);
        values.put(COL_ASSET_TYPE, type);
        values.put(COL_ASSET_DESC, description);
        return db.insert(TABLE_ASSETS, null, values) != -1;
    }

    // Get All Assets
    public ArrayList<String> getAllAssets() {
        ArrayList<String> assets = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ASSETS, null);
        while (cursor.moveToNext()) {
            String asset = "ID: " + cursor.getInt(0) + "\n"
                    + "Name: " + cursor.getString(1) + "\n"
                    + "Type: " + cursor.getString(2) + "\n"
                    + "Description: " + cursor.getString(3);
            assets.add(asset);
        }
        cursor.close();
        return assets;
    }

    // Insert Assignment
    public boolean insertAssignment(String assetName, String assignedTo, String assignDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ASSET_ASSIGNED_NAME, assetName);
        values.put(COL_ASSIGNED_TO, assignedTo);
        values.put(COL_ASSIGN_DATE, assignDate);
        return db.insert(TABLE_ASSIGNMENTS, null, values) != -1;
    }

    // Delete Asset by Name
    public boolean deleteAssetByName(String assetName) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_ASSETS, COL_ASSET_NAME + " = ?", new String[]{assetName}) > 0;
    }

    // Insert Request with email
    // Insert Request with email (updated version)
    public boolean insertRequest(String assetName, String assetType, String reason, String requestedBy) {
        SQLiteDatabase db = null;
        long result = -1;
        try {
            db = this.getWritableDatabase();
            db.beginTransaction();

            ContentValues values = new ContentValues();
            values.put(COL_REQUEST_ASSET_NAME, assetName);
            values.put(COL_REQUEST_ASSET_TYPE, assetType);
            values.put(COL_REQUEST_REASON, reason);
            values.put(COL_REQUESTED_BY, requestedBy);

            result = db.insert(TABLE_REQUESTS, null, values);
            if (result != -1) {
                db.setTransactionSuccessful();
                android.util.Log.d("DB_REQUEST_INSERT", "Insert successful ID=" + result);
            } else {
                android.util.Log.e("DB_REQUEST_INSERT", "Insert failed: " + values.toString());
            }
        } catch (Exception e) {
            android.util.Log.e("DB_REQUEST_INSERT", "Exception during insert: " + e.getMessage(), e);
        } finally {
            if (db != null) {
                db.endTransaction();
                db.close();
            }
        }
        return result != -1;
    }



    // Get All Requests (admin view)
    public ArrayList<String> getAllRequests() {
        ArrayList<String> requests = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_REQUESTS, null);
        while (cursor.moveToNext()) {
            String request = "Request ID: " + cursor.getInt(0) + "\n"
                    + "Asset Name: " + cursor.getString(1) + "\n"
                    + "Asset Type: " + cursor.getString(2) + "\n"
                    + "Reason: " + cursor.getString(3);
            requests.add(request);
        }
        cursor.close();
        return requests;
    }

    // Get Requests by User (user view)
    public ArrayList<String> getRequestsByUser(String email) {
        ArrayList<String> requests = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_REQUESTS + " WHERE " + COL_REQUESTED_BY + " = ?", new String[]{email});
        while (cursor.moveToNext()) {
            String request = "Request ID: " + cursor.getInt(0) + "\n"
                    + "Asset Name: " + cursor.getString(1) + "\n"
                    + "Asset Type: " + cursor.getString(2) + "\n"
                    + "Reason: " + cursor.getString(3);
            requests.add(request);
        }
        cursor.close();
        return requests;
    }
    // ✅ Insert user during registration (called from RegisterActivity)
    public boolean insertUser(String email, String password, String role) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Check if user already exists
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COL_USER_EMAIL + " = ?", new String[]{email});
        if (cursor.moveToFirst()) {
            cursor.close();
            return false; // user already exists
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(COL_USER_EMAIL, email);
        values.put(COL_USER_PASSWORD, password);
        values.put(COL_USER_ROLE, role);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }


}
