package takagi.ru.saison.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import takagi.ru.saison.data.local.database.SaisonDatabase
import takagi.ru.saison.data.local.database.dao.CategoryDao
import takagi.ru.saison.data.local.database.dao.SubscriptionDao
import takagi.ru.saison.data.local.database.dao.SubscriptionHistoryDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideSaisonDatabase(@ApplicationContext context: Context): SaisonDatabase {
        return Room.databaseBuilder(
            context,
            SaisonDatabase::class.java,
            SaisonDatabase.DATABASE_NAME
        )
            .addMigrations(SaisonDatabase.MIGRATION_17_18)
            // 原版 v17 之前的旧库不再提供迁移路径（原版自身已迁移到 v17）
            .fallbackToDestructiveMigrationFrom(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16)
            .build()
    }

    @Provides
    fun provideSubscriptionDao(database: SaisonDatabase): SubscriptionDao = database.subscriptionDao()

    @Provides
    fun provideSubscriptionHistoryDao(database: SaisonDatabase): SubscriptionHistoryDao =
        database.subscriptionHistoryDao()

    @Provides
    fun provideCategoryDao(database: SaisonDatabase): CategoryDao = database.categoryDao()
}
