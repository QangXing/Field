package dev.field.app.editor

import dev.field.app.data.Defaults
import dev.field.core.math.Vec2
import dev.field.core.sim.Body
import dev.field.core.sim.BodyShape
import org.junit.Assert.assertEquals
import org.junit.Test

class EditorStateCapacityTest {

    @Test
    fun linePlacementRespectsBodyLimit() {
        val state = EditorState(Defaults.emptyScene())
        repeat(EditorState.MAX_BODIES - 5) { index ->
            state.bodies.add(Body(index.toLong() + 1, Vec2.ZERO, Vec2.ZERO))
        }

        state.tool = EditorTool.BALL
        val placed = state.placeLine(Vec2(-10.0, 0.0), Vec2(10.0, 0.0))

        assertEquals(5, placed)
        assertEquals(EditorState.MAX_BODIES, state.bodies.size)
    }

    @Test
    fun launchBodiesDoesNotThrowWhenOverCapacity() {
        val state = EditorState(Defaults.emptyScene())
        repeat(EditorState.MAX_BODIES + 1) { index ->
            state.bodies.add(Body(index.toLong() + 1, Vec2.ZERO, Vec2.ZERO))
        }

        state.launchBodies(
            count = 4,
            shape = BodyShape.CIRCLE,
            mass = 1.0,
            charge = 0.0,
            speed = 0.0,
            size = 0.5,
            spreadDegrees = 0.0,
        )

        assertEquals(EditorState.MAX_BODIES + 1, state.bodies.size)
    }
}
