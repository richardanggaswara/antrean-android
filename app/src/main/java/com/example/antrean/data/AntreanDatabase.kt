package com.example.antrean.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        Antrean::class,
        Booking::class,
        Login::class,
        LoginCustomer::class,
        Perusahaan::class,
        Loket::class,
        Customer::class,
        Pegawai::class
    ],
    version = 7,
    exportSchema = false
)
abstract class AntreanDatabase : RoomDatabase() {
    abstract fun antreanDao(): AntreanDao
    abstract fun bookingDao(): BookingDao
    abstract fun loginDao(): LoginDao
    abstract fun loginCustomerDao(): LoginCustomerDao
    abstract fun perusahaanDao(): PerusahaanDao
    abstract fun loketDao(): LoketDao
    abstract fun customerDao(): CustomerDao
    abstract fun pegawaiDao(): PegawaiDao

    companion object {
        @Volatile private var INSTANCE: AntreanDatabase? = null

        private val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE login RENAME TO login_pegawai")
                db.execSQL("UPDATE sqlite_sequence SET name = 'login_pegawai' WHERE name = 'login'")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `login_customer` (" +
                        "`id_login_customer` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`id_customer` TEXT NOT NULL, " +
                        "`password_customer` TEXT NOT NULL, " +
                        "`id_perusahaan` TEXT NOT NULL)"
                )
            }
        }

        private val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `login_pegawai_new` (" +
                        "`id_login` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`id_pegawai` TEXT NOT NULL, " +
                        "`id_perusahaan` TEXT NOT NULL)"
                )
                db.execSQL(
                    "INSERT INTO `login_pegawai_new` (`id_login`, `id_pegawai`, `id_perusahaan`) " +
                        "SELECT `id_login`, `id_pegawai`, `id_perusahaan` FROM `login_pegawai`"
                )
                db.execSQL("DROP TABLE `login_pegawai`")
                db.execSQL("ALTER TABLE `login_pegawai_new` RENAME TO `login_pegawai`")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `login_customer_new` (" +
                        "`id_login_customer` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`id_customer` TEXT NOT NULL, " +
                        "`id_perusahaan` TEXT NOT NULL)"
                )
                db.execSQL(
                    "INSERT INTO `login_customer_new` (`id_login_customer`, `id_customer`, `id_perusahaan`) " +
                        "SELECT `id_login_customer`, `id_customer`, `id_perusahaan` FROM `login_customer`"
                )
                db.execSQL("DROP TABLE `login_customer`")
                db.execSQL("ALTER TABLE `login_customer_new` RENAME TO `login_customer`")
            }
        }

        fun getDatabase(context: Context): AntreanDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AntreanDatabase::class.java,
                    "ticketing.db"
                ).fallbackToDestructiveMigration()
                    .addMigrations(MIGRATION_5_6, MIGRATION_6_7)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
