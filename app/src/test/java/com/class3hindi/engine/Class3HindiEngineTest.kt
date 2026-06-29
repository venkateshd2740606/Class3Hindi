package com.class3hindi.engine

import com.class3hindi.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class Class3HindiEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class3HindiEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class3HindiEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = Class3HindiEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class3HindiEngine.createInitialGame(level)
        game = Class3HindiEngine.nextStep(game)
        game = Class3HindiEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(Class3HindiEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class3HindiEngine.createInitialGame(level)
        game = Class3HindiEngine.nextStep(game)
        game = Class3HindiEngine.completeTrace(game)
        game = Class3HindiEngine.nextStep(game)
        game = Class3HindiEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class3HindiEngine.createInitialGame(level)
        game = Class3HindiEngine.nextStep(game)
        repeat(Class3HindiEngine.TRACE_MIN_POINTS) { game = Class3HindiEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = Class3HindiGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class3HindiEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = Class3HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = Class3HindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class3HindiEngine.createInitialGame(level)
        game = Class3HindiEngine.nextStep(game)
        game = Class3HindiEngine.completeTrace(game)
        game = Class3HindiEngine.nextStep(game)
        assertTrue(Class3HindiEngine.canApplyHint(game))
        val hinted = Class3HindiEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
