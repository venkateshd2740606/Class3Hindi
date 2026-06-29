package com.class3hindi.engine

import com.class3hindi.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 5).map { index ->
        Class3HindiGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            letterIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
