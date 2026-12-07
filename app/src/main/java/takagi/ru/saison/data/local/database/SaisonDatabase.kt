package takagi.ru.saison.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import takagi.ru.saison.data.local.database.dao.CategoryDao
import takagi.ru.saison.data.local.database.dao.SubscriptionDao
import takagi.ru.saison.data.local.database.dao.SubscriptionHistoryDao
import takagi.ru.saison.data.local.database.entities.CategoryEntity
import takagi.ru.saison.data.local.database.entities.SubscriptionEntity
import takagi.ru.saison.data.local.database.entities.SubscriptionHistoryEntity

@Database(
    entities = [
        SubscriptionEntity::class,
        SubscriptionHistoryEntity::class,
        CategoryEntity::class
    ],
    version = 18,
    exportSchema = false
)
abstract class SaisonDatabase : RoomDatabase() {
    abstract fun subscriptionDao(): SubscriptionDao
    abstract fun subscriptionHistoryDao(): SubscriptionHistoryDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        const val DATABASE_NAME = "saison_database"

        /**
         * 17 -> 18: 精简为纯订阅应用。
         * 保留 subscriptions / subscription_history / categories，
         * 删除原版中与任务、课程、日历、番茄钟、买断等相关的表（按外键依赖顺序）。
         */
        val MIGRATION_17_18 = object : Migration(17, 18) {
            override fun migrate(db: SupportSQLiteDatabase) {
                listOf(
                    "check_in_records",
                    "attachments",
                    "pomodoro_sessions",
                    "tasks",
                    "tags",
                    "routine_tasks",
                    "courses",
                    "events",
                    "semesters",
                    "value_days"
                ).forEach { table ->
                    db.execSQL("DROP TABLE IF EXISTS $table")
                }
            }
        }
    }
}
