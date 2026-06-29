package com.class3hindi.domain.repository

import com.class3hindi.domain.model.Achievement
import com.class3hindi.domain.model.ChallengeRecord
import com.class3hindi.domain.model.ChallengeType
import com.class3hindi.domain.model.Class3HindiGame
import com.class3hindi.domain.model.Class3HindiLevel
import com.class3hindi.domain.model.Difficulty
import com.class3hindi.domain.model.EconomyState
import com.class3hindi.domain.model.PuzzleProfile
import com.class3hindi.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class3HindiGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class3HindiGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class3HindiGame?
    suspend fun createEndlessGame(wave: Int): Class3HindiGame
    suspend fun saveGame(game: Class3HindiGame): Long
    suspend fun getGame(gameId: Long): Class3HindiGame?
    suspend fun getInProgressGame(): Class3HindiGame?
    fun observeInProgressGame(): Flow<Class3HindiGame?>
    suspend fun completeGame(game: Class3HindiGame): Class3HindiGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class3HindiLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class3HindiGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class3HindiGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class3HindiGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class3hindi.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class3hindi.domain.model.UserPreferences) -> com.class3hindi.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
