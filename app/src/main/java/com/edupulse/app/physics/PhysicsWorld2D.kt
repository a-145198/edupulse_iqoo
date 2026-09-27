package com.edupulse.app.physics

import kotlin.math.*

/**
 * High-performance 2D Physics Engine for EduPulse STEM simulations.
 *
 * Provides analytical & numerical time-stepping physics calculations for:
 * 1. Inclined Planes with static and kinetic friction (Newton's 2nd Law).
 * 2. 1D Kinematic Braking, Acceleration, and Stopping Distance.
 * 3. 2D Parabolic Ballistics & Projectile Trajectories.
 * 4. Harmonic Oscillations (Simple Pendulum, Mass-Spring).
 * 5. Free-Body Force Balance & Vector Resolution.
 * 6. Geometric Mensuration & Dynamic Shape Scaling.
 */
object PhysicsWorld2D {

    const val GRAVITY = 9.8f // m/s² on Earth

    data class Vec2(val x: Float = 0f, val y: Float = 0f) {
        operator fun plus(other: Vec2) = Vec2(x + other.x, y + other.y)
        operator fun minus(other: Vec2) = Vec2(x - other.x, y - other.y)
        operator fun times(scalar: Float) = Vec2(x * scalar, y * scalar)
        operator fun div(scalar: Float) = Vec2(x / scalar, y / scalar)
        fun length() = sqrt(x * x + y * y)
        fun normalize(): Vec2 {
            val l = length()
            return if (l > 0.0001f) Vec2(x / l, y / l) else Vec2(0f, 0f)
        }
        fun dot(other: Vec2) = x * other.x + y * other.y
    }

    /**
     * Physics state of a block on an inclined plane.
     */
    data class InclineSimulationState(
        val angleDeg: Float,
        val mass: Float,
        val frictionCoeff: Float,
        val rampLengthM: Float,
        val gravityForce: Float = mass * GRAVITY,
        val normalForce: Float = mass * GRAVITY * cos(Math.toRadians(angleDeg.toDouble())).toFloat(),
        val parallelForce: Float = mass * GRAVITY * sin(Math.toRadians(angleDeg.toDouble())).toFloat(),
        val frictionForce: Float = frictionCoeff * (mass * GRAVITY * cos(Math.toRadians(angleDeg.toDouble())).toFloat()),
        val acceleration: Float = max(0f, GRAVITY * (sin(Math.toRadians(angleDeg.toDouble())).toFloat() - frictionCoeff * cos(Math.toRadians(angleDeg.toDouble())).toFloat())),
        val willSlide: Boolean = tan(Math.toRadians(angleDeg.toDouble())).toFloat() > frictionCoeff,
        val totalSlideTime: Float = if (max(0f, GRAVITY * (sin(Math.toRadians(angleDeg.toDouble())).toFloat() - frictionCoeff * cos(Math.toRadians(angleDeg.toDouble())).toFloat())) > 0.01f) {
            sqrt((2f * rampLengthM) / max(0.01f, GRAVITY * (sin(Math.toRadians(angleDeg.toDouble())).toFloat() - frictionCoeff * cos(Math.toRadians(angleDeg.toDouble())).toFloat())))
        } else {
            0f
        }
    ) {
        /**
         * Computes the block's distance along the ramp and velocity at normalized progress tau in [0, 1].
         */
        fun evaluateAt(tau: Float): Pair<Float, Float> {
            val dist = rampLengthM * (tau * tau)
            val vel = if (totalSlideTime > 0f) acceleration * (tau * totalSlideTime) else 0f
            return Pair(dist, vel)
        }
    }

    /**
     * Kinematic braking and motion state.
     */
    data class KinematicBrakingState(
        val initialVelocity: Float, // m/s
        val finalVelocity: Float,   // m/s
        val acceleration: Float,    // m/s² (signed)
        val stoppingDistance: Float, // meters
        val duration: Float         // seconds
    ) {
        fun velocityAt(fraction: Float): Float {
            return (initialVelocity + (finalVelocity - initialVelocity) * fraction).coerceAtLeast(0f)
        }

        fun distanceAt(fraction: Float): Float {
            // Distance covered under quadratic deceleration: s(t) = s_total * (2τ - τ²)
            return (stoppingDistance * (2f * fraction - fraction * fraction)).coerceIn(0f, stoppingDistance)
        }
    }

    /**
     * 2D Ballistic Projectile state.
     */
    data class ProjectileState(
        val initialSpeed: Float,
        val angleDeg: Float,
        val g: Float = GRAVITY
    ) {
        val angleRad: Float = Math.toRadians(angleDeg.toDouble()).toFloat()
        val vx0: Float = initialSpeed * cos(angleRad)
        val vy0: Float = initialSpeed * sin(angleRad)
        val timeOfFlight: Float = (2f * vy0) / g
        val maxHeight: Float = (vy0 * vy0) / (2f * g)
        val range: Float = (initialSpeed * initialSpeed * sin(2f * angleRad)) / g

        fun positionAtTime(t: Float): Vec2 {
            val clampedT = t.coerceIn(0f, timeOfFlight)
            val x = vx0 * clampedT
            val y = max(0f, vy0 * clampedT - 0.5f * g * clampedT * clampedT)
            return Vec2(x, y)
        }

        fun velocityAtTime(t: Float): Vec2 {
            val clampedT = t.coerceIn(0f, timeOfFlight)
            val vy = vy0 - g * clampedT
            return Vec2(vx0, vy)
        }
    }

    /**
     * Harmonic pendulum oscillation physics.
     */
    data class PendulumState(
        val lengthMeters: Float,
        val maxAngleDeg: Float = 30f,
        val g: Float = GRAVITY
    ) {
        val period: Float = (2f * PI.toFloat() * sqrt(lengthMeters / g)).coerceAtLeast(0.1f)
        val frequency: Float = 1f / period
        val omega: Float = 2f * PI.toFloat() * frequency

        fun angleAtTime(timeSeconds: Float): Float {
            return maxAngleDeg * cos(omega * timeSeconds)
        }

        fun bobPosition(pivot: Vec2, currentAngleDeg: Float, pixelScale: Float): Vec2 {
            val rad = Math.toRadians(currentAngleDeg.toDouble()).toFloat()
            val px = pivot.x + sin(rad) * lengthMeters * pixelScale
            val py = pivot.y + cos(rad) * lengthMeters * pixelScale
            return Vec2(px, py)
        }
    }

    /**
     * Triangle analytical geometry solver (Heron's Formula & Scalene Vertex Positioning).
     */
    data class TriangleState(
        val a: Float,
        val b: Float,
        val c: Float // Base = longest side
    ) {
        val isValidTriangle: Boolean = a > 0.001f && b > 0.001f && c > 0.001f &&
                (a + b > c + 0.0001f) && (a + c > b + 0.0001f) && (b + c > a + 0.0001f)

        val semiPerimeter: Float = (a + b + c) / 2f

        val area: Float = if (isValidTriangle) {
            sqrt((semiPerimeter * (semiPerimeter - a) * (semiPerimeter - b) * (semiPerimeter - c)).coerceAtLeast(0f))
        } else 0f

        val altitude: Float = if (c > 0.001f && isValidTriangle) (2f * area) / c else 0f

        /**
         * Computes the apex horizontal offset relative to left vertex along the base c.
         * Using law of cosines: cos B = (a² + c² - b²) / (2ac)
         */
        val apexOffsetX: Float = if (isValidTriangle && c > 0.001f && a > 0.001f) {
            val cosB = ((a * a + c * c - b * b) / (2f * a * c)).coerceIn(-1f, 1f)
            (a * cosB).coerceIn(0f, c)
        } else {
            c / 2f
        }

        // Vertex angles in degrees
        val angleADeg: Float = if (isValidTriangle && b > 0.001f && c > 0.001f) {
            val cosA = ((b * b + c * c - a * a) / (2f * b * c)).coerceIn(-1f, 1f)
            Math.toDegrees(acos(cosA.toDouble())).toFloat()
        } else 0f

        val angleBDeg: Float = if (isValidTriangle && a > 0.001f && c > 0.001f) {
            val cosB = ((a * a + c * c - b * b) / (2f * a * c)).coerceIn(-1f, 1f)
            Math.toDegrees(acos(cosB.toDouble())).toFloat()
        } else 0f

        val angleCDeg: Float = if (isValidTriangle) {
            (180f - angleADeg - angleBDeg).coerceAtLeast(0f)
        } else 0f
    }

    /**
     * Dynamic geometry scaling helper: scales shapes to occupy optimal canvas viewport.
     */
    fun computeScale(
        naturalWidth: Float,
        naturalHeight: Float,
        canvasWidth: Float,
        canvasHeight: Float,
        margin: Float = 40f
    ): Float {
        val availW = (canvasWidth - 2f * margin).coerceAtLeast(10f)
        val availH = (canvasHeight - 2f * margin).coerceAtLeast(10f)
        val maxDim = max(naturalWidth, naturalHeight).coerceAtLeast(1f)
        return min(availW / maxDim, availH / maxDim)
    }
}
