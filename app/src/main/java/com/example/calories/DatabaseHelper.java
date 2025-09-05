package com.example.calories;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "CALORIESNEWNEW.db";
    private static final int DATABASE_VERSION = 12;

    public static final String TABLE_USERS = "users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_WEIGHT = "weight";
    public static final String COLUMN_HEIGHT = "height";
    public static final String COLUMN_AGE = "age";
    public static final String COLUMN_GOAL_ID = "goal_id";
    public static final String COLUMN_LIFESTYLE_ID = "lifestyle_id";
    public static final String COLUMN_SEX_ID = "sex_id";

    public static final String TABLE_GOAL = "goal";
    public static final String COLUMN_GOAL_NAME = "goalname";

    public static final String TABLE_LIFESTYLE = "lifestyle";
    public static final String COLUMN_TYPE_LIFE = "typelife";

    public static final String TABLE_SEX = "sex";
    public static final String COLUMN_GENDER = "gender";

    public static final String TABLE_PRODUCTS = "products";
    public static final String COLUMN_PRODUCTNAME = "productname";
    public static final String COLUMN_GRAMM = "gramm";
    public static final String COLUMN_KKAL = "kkal";
    public static final String COLUMN_PROTEIN = "protein";
    public static final String COLUMN_FAT = "fat";
    public static final String COLUMN_CARBOHYDRATES = "carbohydrates";

    public static final String TABLE_ADDPRODUCTS = "addedproducts";
    public static final String COLUMN_PRODUCTNAMEE = "productname";

    public static final String COLUMN_USER = "username";
    public static final String COLUMN_GRAMMS = "gramms";
    public static final String COLUMN_KKALL = "kkals";
    public static final String COLUMN_PROTEINS = "proteins";
    public static final String COLUMN_FATS = "fats";
    public static final String COLUMN_CARBOHYDRATESS = "carbohydratess";
    public static final String COLUMN_BLOCK = "blockid";


    public static final String TABLE_BLOCKS = "blocks";
    public static final String COLUMN_BLOCK_ID = "id";
    public static final String COLUMN_BLOCK_NAME = "block_name"; // например: "завтрак", "обед"
    public static final String COLUMN_BLOCK_USER_ID = "user_id"; // внешний ключ на пользователя

    public static final String TABLE_WATER = "water";
    public static final String COLUMN_WATER_ID = "id";
    public static final String COLUMN_TIME = "time";
    public static final String COLUMN_ML = "ml";

    public static final String COLUMN_WATER_USER_ID = "user_id"; // внешний ключ на пользователя

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Таблица целей
        db.execSQL("CREATE TABLE " + TABLE_GOAL + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_GOAL_NAME + " TEXT NOT NULL)");

        // Таблица образа жизни
        db.execSQL("CREATE TABLE " + TABLE_LIFESTYLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TYPE_LIFE + " TEXT NOT NULL)");

        // Таблица пола
        db.execSQL("CREATE TABLE " + TABLE_SEX + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_GENDER + " TEXT NOT NULL)");

        // Таблица продуктов
        db.execSQL("CREATE TABLE " + TABLE_PRODUCTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_PRODUCTNAME + " TEXT UNIQUE, " +
                COLUMN_GRAMM + " INTEGER, " +
                COLUMN_KKAL + " INTEGER, " +
                COLUMN_PROTEIN + " INTEGER, " +
                COLUMN_FAT + " INTEGER, " +
                COLUMN_CARBOHYDRATES + " INTEGER " +")");

        // Таблица добавленных продуктов
        db.execSQL("CREATE TABLE " + TABLE_ADDPRODUCTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER + " INTEGER, " +
                COLUMN_PRODUCTNAMEE + " TEXT, " +
                COLUMN_GRAMMS + " INTEGER, " +
                COLUMN_KKALL + " INTEGER, " +
                COLUMN_PROTEINS + " INTEGER, " +
                COLUMN_FATS + " INTEGER, " +
                COLUMN_CARBOHYDRATESS + " INTEGER, " +
                COLUMN_BLOCK + " INTEGER, " +
                "FOREIGN KEY(" + COLUMN_USER + ") REFERENCES " + TABLE_USERS + "(id), " +
                "FOREIGN KEY(" + COLUMN_BLOCK + ") REFERENCES " + TABLE_BLOCKS + "(id) ON DELETE CASCADE" +  // Каскадное удаление
                ")");

        // Таблица пользователей
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME + " TEXT UNIQUE, " +
                COLUMN_PASSWORD + " TEXT, " +
                COLUMN_NAME + " TEXT, " +
                COLUMN_WEIGHT + " INTEGER, " +
                COLUMN_HEIGHT + " INTEGER, " +
                COLUMN_AGE + " INTEGER, " +
                COLUMN_GOAL_ID + " INTEGER, " +
                COLUMN_LIFESTYLE_ID + " INTEGER, " +
                COLUMN_SEX_ID + " INTEGER, " +
                "FOREIGN KEY(" + COLUMN_GOAL_ID + ") REFERENCES " + TABLE_GOAL + "(id), " +
                "FOREIGN KEY(" + COLUMN_LIFESTYLE_ID + ") REFERENCES " + TABLE_LIFESTYLE + "(id), " +
                "FOREIGN KEY(" + COLUMN_SEX_ID + ") REFERENCES " + TABLE_SEX + "(id)" +
                ")");

        // Таблица блоков
        db.execSQL("CREATE TABLE " + TABLE_BLOCKS + " (" +
                COLUMN_BLOCK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_BLOCK_NAME + " TEXT NOT NULL, " +
                COLUMN_BLOCK_USER_ID + " INTEGER, " +
                "FOREIGN KEY(" + COLUMN_BLOCK_USER_ID + ") REFERENCES " + TABLE_USERS + "(id)" +
                ")");
        // Таблица воды
        db.execSQL("CREATE TABLE " + TABLE_WATER + " (" +
                COLUMN_WATER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TIME + " TEXT, " +
                COLUMN_ML + " INTEGER, " +
                COLUMN_WATER_USER_ID + " INTEGER, " +
                "FOREIGN KEY(" + COLUMN_BLOCK_USER_ID + ") REFERENCES " + TABLE_USERS + "(id)" +
                ")");

        // Вставка значений в goal
        db.execSQL("INSERT INTO " + TABLE_GOAL + " (" + COLUMN_GOAL_NAME + ") VALUES " +
                "('снизить вес'), ('поддержать вес'), ('набрать массу')");

        // Вставка значений в lifestyle
        db.execSQL("INSERT INTO " + TABLE_LIFESTYLE + " (" + COLUMN_TYPE_LIFE + ") VALUES " +
                "('нагрузки 1-3 раза в неделю'), ('нагрузки 3-5 раза в неделю'), ('ежедневные нагрузки')");

        // Вставка значений в sex
        db.execSQL("INSERT INTO " + TABLE_SEX + " (" + COLUMN_GENDER + ") VALUES " +
                "('мужчина'), ('женщина')");
        // Добавление продуктов (граммовка везде 100 г)
        db.execSQL("INSERT INTO " + TABLE_PRODUCTS + " (" +
                COLUMN_PRODUCTNAME + ", " + COLUMN_GRAMM + ", " +
                COLUMN_KKAL + ", " + COLUMN_PROTEIN + ", " +
                COLUMN_FAT + ", " + COLUMN_CARBOHYDRATES +
                ") VALUES " +
                "('Куриная грудка', 100, 165, 31, 3, 0), " +
                "('Рис варёный', 100, 116, 2, 0, 26), " +
                "('Яйцо куриное', 100, 155, 13, 11, 1), " +
                "('Хлеб белый', 100, 265, 7, 3, 49), " +
                "('Овсянка', 100, 68, 2.4, 1.4, 12), " +
                "('Гречка варёная', 100, 132, 4.5, 1.6, 26), " +
                "('Яблоко', 100, 52, 0.3, 0.2, 14), " +
                "('Молоко 2.5%', 100, 52, 3, 2.5, 5), " +
                "('Сыр твёрдый', 100, 350, 25, 30, 0), " +
                "('Картофель отварной', 100, 86, 2, 0.1, 20);");
    }
    public List<Product> getAddedProductsForBlock(int userId, String blockName) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT ap.* FROM " + TABLE_ADDPRODUCTS + " ap " +
                "JOIN " + TABLE_BLOCKS + " b ON ap." + COLUMN_BLOCK + " = b." + COLUMN_BLOCK_ID + " " +
                "WHERE ap." + COLUMN_USER + " = ? AND b." + COLUMN_BLOCK_NAME + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId), blockName});

        if (cursor.moveToFirst()) {
            do {
                Product p = new Product(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        null, // productName — если хочешь, нужно добавить это поле
                        cursor.getInt(cursor.getColumnIndexOrThrow("gramms")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("kkall")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("proteins")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("fats")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("carbohydratess"))
                );
                products.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return products;
    }
    public long insertMealBlock(String blockName, int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("block_name", blockName);
        values.put("user_id", userId);
        return db.insert("blocks", null, values);
    }
    public long insertWater(String time,int ml, int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("time", time);
        values.put("ml", ml);
        values.put("user_id", userId);
        return db.insert("water", null, values);
    }
    public List<MealBlock> getMealBlocksForUser(int userId) {
        List<MealBlock> blocks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, block_name FROM blocks WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(0);
                String block_name = cursor.getString(1);
                blocks.add(new MealBlock(id, block_name));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return blocks;
    }

    public List<WaterBlock> getWaterBlocksForUser(int userId) {
        List<WaterBlock> blocks = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, time, ml FROM water WHERE user_id = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(0);
                String time = cursor.getString(1);
                int ml = cursor.getInt(2);
                blocks.add(new WaterBlock(id, time, ml));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return blocks;
    }

    public void deleteBlockById(long blockId) {
        SQLiteDatabase db = this.getWritableDatabase();
        // Удаляем все продукты, связанные с блоком
        db.delete(TABLE_ADDPRODUCTS, COLUMN_BLOCK + " = ?", new String[]{String.valueOf(blockId)});
        // Теперь удаляем сам блок
        db.delete(TABLE_BLOCKS, "id = ?", new String[]{String.valueOf(blockId)});
    }

    public void deleteWaterById(long blockId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_WATER, "id = ?", new String[]{String.valueOf(blockId)});
    }

    public List<String> getAddedProductsForBlock(long blockId) {
        List<String> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT productname, gramms, kkals, proteins, fats, carbohydratess FROM " +
                TABLE_ADDPRODUCTS + " WHERE " + COLUMN_BLOCK + " = ?", new String[]{String.valueOf(blockId)});

        if (cursor.moveToFirst()) {
            do {
                String productname = cursor.getString(0);
                int gramms = cursor.getInt(1);
                int kkals = cursor.getInt(2);
                int proteins = cursor.getInt(3);
                int fats = cursor.getInt(4);
                int carbs = cursor.getInt(5);

                String line = productname + ": " + gramms + " г — " + kkals + " ккал, Б: " + proteins + " / Ж: " + fats + " / У: " + carbs;
                productList.add(line);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return productList;
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);

        if (cursor.moveToFirst()) {
            do {
                Product p = new Product(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("productname")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("gramm")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("kkal")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("protein")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("fat")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("carbohydrates"))
                );
                products.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return products;
    }

    public boolean insertAddedProduct(String username,String productname, int gramms, int kkals, int proteins, int fats, int carbohydratess, int block) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Получаем ID пользователя по username
        Cursor cursor = db.rawQuery("SELECT id FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + " = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            int userId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));

            ContentValues values = new ContentValues();
            values.put(COLUMN_USER, userId);
            values.put(COLUMN_PRODUCTNAMEE, productname);
            values.put(COLUMN_GRAMMS, gramms);
            values.put(COLUMN_KKALL, kkals);
            values.put(COLUMN_PROTEINS, proteins);
            values.put(COLUMN_FATS, fats);
            values.put(COLUMN_CARBOHYDRATESS, carbohydratess);
            values.put(COLUMN_BLOCK, block);

            long result = db.insert(TABLE_ADDPRODUCTS, null, values);
            cursor.close();
            return result != -1;
        } else {
            cursor.close();
            return false; // пользователь не найден
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GOAL);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LIFESTYLE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SEX);
        onCreate(db);
    }
    public boolean addUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS +
                " WHERE " + COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?", new String[]{username, password});
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }


    // Получить id цели по названию
    public int getGoalId(String goalName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_GOAL, new String[]{"id", COLUMN_GOAL_NAME}, COLUMN_GOAL_NAME + " = ?", new String[]{goalName}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndex("id");
                if (columnIndex != -1) {
                    int goalId = cursor.getInt(columnIndex);
                    cursor.close();
                    return goalId;
                }
            }
            cursor.close();
        }
        return -1;  // Если не найдено или возникла ошибка
    }


    // Получить id образа жизни по названию
    public int getLifestyleId(String lifestyleType) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_LIFESTYLE, new String[]{"id", COLUMN_TYPE_LIFE}, COLUMN_TYPE_LIFE + " = ?", new String[]{lifestyleType}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndex("id");
                if (columnIndex != -1) {
                    int lifestyleId = cursor.getInt(columnIndex);
                    cursor.close();
                    return lifestyleId;
                }
            }
            cursor.close();
        }
        return -1;
    }


    // Получить id пола по названию
    public int getSexId(String gender) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_SEX, new String[]{"id", COLUMN_GENDER}, COLUMN_GENDER + " = ?", new String[]{gender}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndex("id");
                if (columnIndex != -1) {
                    int sexId = cursor.getInt(columnIndex);
                    cursor.close();
                    return sexId;
                }
            }
            cursor.close();
        }
        return -1;  // Если не найдено или возникла ошибка
    }

    public void updateUser(String userName, String name, int weight, int height,int age, int goalId, int lifestyleId, int sexId) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Создание объекта ContentValues для установки новых значений
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("weight", weight);
        values.put("height", height);
        values.put("age", age);
        values.put("goal_id", goalId);       // Ссылаемся на таблицу goal
        values.put("lifestyle_id", lifestyleId); // Ссылаемся на таблицу lifestyle
        values.put("sex_id", sexId);         // Ссылаемся на таблицу sex

        db.update(TABLE_USERS, values, "username = ?", new String[]{userName});
        db.close();
    }
    public int getUserIdByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM users WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            cursor.close();
            return id;
        }
        cursor.close();
        return -1; // пользователь не найден
    }

    public List<String> getUserData(String userName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{"name", "weight", "height", "age", "goal_id", "lifestyle_id", "sex_id"},
                "username = ?",
                new String[]{userName},
                null, null, null);

        List<String> userData = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            // Проверка наличия каждого столбца и извлечение данных
            int nameIndex = cursor.getColumnIndex("name");
            int weightIndex = cursor.getColumnIndex("weight");
            int heightIndex = cursor.getColumnIndex("height");
            int ageIndex = cursor.getColumnIndex("age");
            int goalIdIndex = cursor.getColumnIndex("goal_id");
            int lifestyleIdIndex = cursor.getColumnIndex("lifestyle_id");
            int sexIdIndex = cursor.getColumnIndex("sex_id");

            if (nameIndex != -1) userData.add(cursor.getString(nameIndex));    // name
            if (weightIndex != -1) userData.add(String.valueOf(cursor.getInt(weightIndex)));    // weight
            if (heightIndex != -1) userData.add(String.valueOf(cursor.getInt(heightIndex)));    // height
            if (ageIndex != -1) userData.add(String.valueOf(cursor.getInt(ageIndex)));    // age
            if (goalIdIndex != -1) userData.add(String.valueOf(cursor.getInt(goalIdIndex)));    // goal_id
            if (lifestyleIdIndex != -1) userData.add(String.valueOf(cursor.getInt(lifestyleIdIndex)));    // lifestyle_id
            if (sexIdIndex != -1) userData.add(String.valueOf(cursor.getInt(sexIdIndex)));    // sex_id

            cursor.close();
        }

        return userData;
    }


    public NutritionStats getTodayNutritionStats(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        NutritionStats stats = new NutritionStats();

        Cursor cursor = db.rawQuery(
                "SELECT SUM(proteins), SUM(fats), SUM(carbohydratess), SUM(kkals) " +
                        "FROM addedproducts WHERE username = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor.moveToFirst()) {
            stats.protein = cursor.getDouble(0);
            stats.fat = cursor.getDouble(1);
            stats.carbs = cursor.getDouble(2);
            stats.calories = cursor.getDouble(3);
        }

        cursor.close();
        return stats;
    }

    public int getTodayWater(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(ml) FROM water WHERE user_id = ?", new String[]{String.valueOf(userId)}
        );

        int water = 0;  // Значение по умолчанию, если данных нет
        if (cursor != null && cursor.moveToFirst()) {
            water = cursor.getInt(0);  // Извлекаем сумму воды
        }
        cursor.close();
        return water;
    }


    public boolean isNameEmpty(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("users", // название таблицы
                new String[]{"name"}, // выбираем только поле name
                "username = ?", // условие поиска по username
                new String[]{username}, // передаем значение username
                null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int nameColumnIndex = cursor.getColumnIndex("name");
            if (nameColumnIndex != -1) {
                String name = cursor.getString(nameColumnIndex);
                cursor.close();
                return name == null || name.trim().isEmpty();
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return true; // Если курсор пустой, значит имя отсутствует
    }





}