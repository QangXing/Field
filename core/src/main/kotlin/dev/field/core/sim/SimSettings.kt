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
         * Documented upper bound for fixed-step sub-stepping (DESIGN §5.3).
         *
         * The value ends up directly in `SimulationEngine.step`'s sub-step loop, so it must
         * never be taken from untrusted scene JSON without a bound: a huge value turns one
         * frame into billions of physics iterations and freezes the UI thread.
         */
        const val MAX_SUB_STEPS: Int = 4
    }
}
