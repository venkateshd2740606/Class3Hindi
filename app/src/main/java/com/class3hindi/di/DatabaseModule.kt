package com.class3hindi.di

import android.content.Context
import androidx.room.Room
import com.class3hindi.data.local.database.Class3HindiDatabase
import com.class3hindi.data.local.database.dao.AchievementDao
import com.class3hindi.data.local.database.dao.ChallengeDao
import com.class3hindi.data.local.database.dao.EconomyDao
import com.class3hindi.data.local.database.dao.GameDao
import com.class3hindi.data.local.database.dao.ProfileDao
import com.class3hindi.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class3HindiDatabase =
        Room.databaseBuilder(context, Class3HindiDatabase::class.java, "class3hindi.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class3HindiDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class3HindiDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class3HindiDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class3HindiDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class3HindiDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class3HindiDatabase): ProfileDao = db.profileDao()
}
