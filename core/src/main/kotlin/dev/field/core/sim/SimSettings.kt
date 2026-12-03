package dev.field.core.sim

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Boundary {
    @SerialName("reflect")
    REFLECT,

    @SerialName("wrap")
    WRAP,

    @SerialName("open")
    OPEN,
}

@Serializable
enum class Integrator {
    @SerialName("semiImplicit")
    SEMI_IMPLICIT,

    @SerialName("rk4")
    RK4,
}

@Serializable
data class SimSettings(
    val fixedDt: Double = 1.0 / 60.0,
    val subSteps: Int = 2,
    val integrator: Integrator = Integrator.SEMI_IMPLICIT,
    val speed: Double = 1.0,
    val collisions: Boolean = true,
    val gridSnap: Double = 0.5,
) {
    companion object {
        /**
         * Hard ceiling for [subSteps]. The UI only exposes 1–4; the ceiling keeps an
         * imported scene from turning [dev.field.core.sim.SimulationEngine.step] into a
         * multi-billion-iteration busy loop on the main thread.
         */
        const val MAX_SUB_STEPS: Int = 64
    }
}
