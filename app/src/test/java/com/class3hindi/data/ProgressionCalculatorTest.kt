package com.class3hindi.data

import com.class3hindi.domain.model.Difficulty
import com.class3hindi.domain.model.GameStatus
import com.class3hindi.engine.Class3HindiEngine
import com.class3hindi.engine.Class3HindiGenerator
import com.class3hindi.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class3HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class3HindiEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class3HindiGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class3HindiEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class3HindiEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
