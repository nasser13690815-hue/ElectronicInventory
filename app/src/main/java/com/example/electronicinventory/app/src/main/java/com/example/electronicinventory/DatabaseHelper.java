
package com.example.electronicinventory;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "ElectronicInventory.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "parts";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "value TEXT," +
                "type TEXT," +
                "power TEXT," +
                "voltage TEXT," +
                "current TEXT," +
                "tolerance TEXT," +
                "packageType TEXT," +
                "workingTemperature TEXT," +
                "description TEXT," +
                "imagePath TEXT)";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertPart(Part part) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", part.name);
        values.put("value", part.value);
        values.put("type", part.type);
        values.put("power", part.power);
        values.put("voltage", part.voltage);
        values.put("current", part.current);
        values.put("tolerance", part.tolerance);
        values.put("packageType", part.packageType);
        values.put("workingTemperature", part.workingTemperature);
        values.put("description", part.description);
        values.put("imagePath", part.imagePath);

        return db.insert(TABLE, null, values);
    }

    public ArrayList<Part> getAllParts() {

        ArrayList<Part> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE + " ORDER BY id DESC",
                null);

        if (cursor.moveToFirst()) {
            do {
                Part part = new Part();

                part.id = cursor.getInt(0);
                part.name = cursor.getString(1);
                part.value = cursor.getString(2);
                part.type = cursor.getString(3);
                part.power = cursor.getString(4);
                part.voltage = cursor.getString(5);
                part.current = cursor.getString(6);
                part.tolerance = cursor.getString(7);
                part.packageType = cursor.getString(8);
                part.workingTemperature = cursor.getString(9);
                part.description = cursor.getString(10);
                part.imagePath = cursor.getString(11);

                list.add(part);

            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    public int updatePart(Part part) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", part.name);
        values.put("value", part.value);
        values.put("type", part.type);
        values.put("power", part.power);
        values.put("voltage", part.voltage);
        values.put("current", part.current);
        values.put("tolerance", part.tolerance);
        values.put("packageType", part.packageType);
        values.put("workingTemperature", part.workingTemperature);
        values.put("description", part.description);
        values.put("imagePath", part.imagePath);

        return db.update(TABLE, values, "id=?",
                new String[]{String.valueOf(part.id)});
    }

    public int deletePart(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(TABLE, "id=?",
                new String[]{String.valueOf(id)});
    }
}
