package com.example.icekool;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBIceKool extends SQLiteOpenHelper {
    public static final String DBName = "iceKoolDB";
    public static final String tblUser = "iceKoolUser";
    public static final String tblUserInfo = "iceKoolUserInfo";
    public static final String tblIcecreamInfo = "icecreamInfo";

    //userlogin TBL
    public static final String tblUsername = "UserName";
    public static final String tblUserpassword = "password";
    public static final String tblUserRole = "UserRole";

    //userInfo TBL
    public static final String tblinfoUsername = "UserinfoName";
    public static final String tblinfoUseraddress = "userAddress";
    public static final String tblinfoUserContact = "Contactnumber";

    //Icecream TBL
    public static final String tblicecreamID = "icecreamID";
    public static final String tblicecreamName = "icecreamName";
    public static final String tblicecreamFlavour = "icecreamFlavour";
    public static final String tblicecreamCategory = "icecreamcategory";
    public static final String tblicecreamqty = "icecreamqty";
    public static final String tblicecreamprice = "icecreamprice";


    public DBIceKool(@Nullable Context context)
    {
        super(context, DBName, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqlDB) {
        sqlDB.execSQL("CREATE TABLE " + tblUser + "(" + tblUsername + " TEXT PRIMARY KEY," + tblUserpassword + " TEXT," + tblUserRole + " TEXT)");

        sqlDB.execSQL("CREATE TABLE " + tblUserInfo + "(" + tblUsername + " TEXT PRIMARY KEY," + tblinfoUsername + " TEXT," + tblinfoUseraddress + " TEXT," + tblinfoUserContact + " TEXT)");

        sqlDB.execSQL("CREATE TABLE " + tblIcecreamInfo + "(" + tblicecreamID + " TEXT PRIMARY KEY," + tblicecreamName + " TEXT," + tblicecreamFlavour + " TEXT," + tblicecreamCategory + " TEXT,"+ tblicecreamqty +" TEXT,"+ tblicecreamprice +" Text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblUser);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblUserInfo);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + tblIcecreamInfo);
        onCreate(sqLiteDatabase);
    }

    public boolean newUserInfo(String username, String userAddress, String userContact, String userLoginName, String userPassword, String urole)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues tbluserData = new ContentValues();
        ContentValues tbluserInfoData = new ContentValues();

        //userInfo
        tbluserInfoData.put(tblUsername, userLoginName);
        tbluserInfoData.put(tblinfoUsername, username);
        tbluserInfoData.put(tblinfoUseraddress, userAddress);
        tbluserInfoData.put(tblinfoUserContact, userContact);

        long userConfirm = db.insert(tblUserInfo, null, tbluserInfoData);

        if (userConfirm == -1)
        {
            return false;
        }
        else
        {
            //userlogin
            tbluserData.put(tblUsername, userLoginName);
            tbluserData.put(tblUserpassword, userPassword);
            tbluserData.put(tblUserRole, urole);
            long loginConfirm = db.insert(tblUser, null, tbluserData);
            db.close(); // Close the database connection
            return true;
        }
    }

    public Cursor userCheckForLogin(String Lemail, String Lpassword)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        Cursor loginSerach=db.rawQuery("SELECT * FROM "+tblUser+" WHERE "+tblUsername+"='"+Lemail.toLowerCase()+"' AND "+tblUserpassword+"='"+Lpassword+"'",null);
        return loginSerach;

    }

    public boolean addnewIcecream(String IID,String IName,String IFlavour,String ICategory,String IQTY,String IPrice)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues tblicecreamAdd= new ContentValues();

        //userInfo
        tblicecreamAdd.put(tblicecreamID, IID);
        tblicecreamAdd.put(tblicecreamName, IName);
        tblicecreamAdd.put(tblicecreamFlavour, IFlavour);
        tblicecreamAdd.put(tblicecreamCategory, ICategory);
        tblicecreamAdd.put(tblicecreamqty, IQTY);
        tblicecreamAdd.put(tblicecreamprice, IPrice);

        long icecreamConfirm = db.insert(tblIcecreamInfo, null, tblicecreamAdd);

        if (icecreamConfirm == -1)
        {
            return false;
        }
        else
        {
            return true;
        }

    }

}
