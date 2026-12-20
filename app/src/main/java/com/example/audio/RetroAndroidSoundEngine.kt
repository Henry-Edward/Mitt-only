package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

enum class RetroSound(
    val labelNormal: String,
    val labelHebrew: String,
) {
    WHISTLE_TOUCHWIZ("2012 Galaxy Whistle", "שריקת גלקסי 2012"),
    WATER_DROP("TouchWiz Water Drop", "טיפת מים ישנה"),
    DROID_CHIRP("Classic Droid Chirp", "צפצוף דרואיד קלאסי"),
    PIXIE_DUST("Jelly Bean Pixie Dust", "אבקת פיות ג׳לי בין"),
    HOLO_SONAR("ICS Holo Sonar", "סונאר הולו 4.0"),
    LOLLIPOP_BLOOP("Android 5.1 Bloop", "בלופ אנדרואיד 5.1"),
    MATCH_FANFARE("Polyphonic Match Fanfare", "תרועת התאמה פוליפונית"),
    SPRING_BOING("Retro Spring Boing", "קפיץ מצויר ישן"),
    LASER_SPAWN("Clone Laser Zap", "לייזר שיבוט מיט"),
    DTMF_RETRO("Gingerbread Dial Blip", "צליל חייגן 2011"),
    MARIMBA_DOUBLE("AOSP Xylophone Tap", "קסילופון אנדרואיד"),
    ALARM_CHIRP("2012 Rose Alarm Chirp", "צפצוף שעון 2012"),
    BOOT_CHIME("Old Android Boot Chime", "צליל הפעלה קלאסי"),
    CHAT_BUBBLE_POP("Bubble Pop Squeak", "פופ בועה מופרע"),
}

/**
 * Pure-Kotlin PCM synthesizer compatible with Android 5.1 (API 22) and up.
 * Produces nostalgic 2010-2015 Android phone sound effects with zero external audio files.
 */
class RetroAndroidSoundEngine {

    private val sampleRate = 22050
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val activeTracks = AtomicInteger(0)
    private val maxConcurrentTracks = 4

    @Volatile
    var isEnabled: Boolean = true

    @Volatile
    var chaosPitchVariance: Boolean = true

    private val baseBuffers: Map<RetroSound, ShortArray> by lazy {
        RetroSound.entries.associateWith { synthesize(it, 1.0) }
    }

    private val incomingMessageSounds = listOf(
        RetroSound.WHISTLE_TOUCHWIZ,
        RetroSound.WATER_DROP,
        RetroSound.DROID_CHIRP,
        RetroSound.PIXIE_DUST,
        RetroSound.HOLO_SONAR,
        RetroSound.LOLLIPOP_BLOOP,
        RetroSound.MARIMBA_DOUBLE,
        RetroSound.DTMF_RETRO,
        RetroSound.CHAT_BUBBLE_POP,
    )

    fun play(sound: RetroSound, pitchMultiplier: Double = 1.0) {
        if (!isEnabled) return
        if (activeTracks.get() >= maxConcurrentTracks) return

        scope.launch {
            if (activeTracks.incrementAndGet() > maxConcurrentTracks) {
                activeTracks.decrementAndGet()
                return@launch
            }
            var track: AudioTrack? = null
            try {
                val samples = if (pitchMultiplier == 1.0) {
                    baseBuffers[sound] ?: synthesize(sound, 1.0)
                } else {
                    synthesize(sound, pitchMultiplier)
                }
                val byteLength = samples.size * 2
                val attributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val format = AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()

                track = AudioTrack(
                    attributes,
                    format,
                    byteLength,
                    AudioTrack.MODE_STATIC,
                    AudioManager.AUDIO_SESSION_ID_GENERATE,
                )
                if (track.state == AudioTrack.STATE_INITIALIZED) {
                    track.write(samples, 0, samples.size)
                    track.play()
                    val durationMs = (samples.size * 1000L / sampleRate) + 45L
                    delay(durationMs)
                }
            } catch (_: Throwable) {
                // Gracefully ignore audio focus / emulator headless audio errors
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Throwable) {
                }
                activeTracks.decrementAndGet()
            }
        }
    }

    fun playRandomNotificationChaos() {
        val chosen = incomingMessageSounds[Random.nextInt(incomingMessageSounds.size)]
        val pitch = if (chaosPitchVariance) {
            0.88 + Random.nextDouble() * 0.28
        } else {
            1.0
        }
        play(chosen, pitch)
    }

    fun playComboChaos(primary: RetroSound, secondary: RetroSound, gapMs: Long = 160L) {
        if (!isEnabled) return
        play(primary)
        scope.launch {
            delay(gapMs)
            play(secondary, if (chaosPitchVariance) 1.08 else 1.0)
        }
    }

    private fun synthesize(sound: RetroSound, pitch: Double): ShortArray = when (sound) {
        RetroSound.WHISTLE_TOUCHWIZ -> buildSequence(
            listOf(
                ToneSeg(1174.66 * pitch, 1318.51 * pitch, 0.085, Wave.SINE, 0.72),
                ToneSeg(880.0 * pitch, 830.61 * pitch, 0.08, Wave.SINE, 0.65),
                ToneSeg(739.99 * pitch, 783.99 * pitch, 0.08, Wave.SINE, 0.65),
                ToneSeg(1174.66 * pitch, 1480.0 * pitch, 0.16, Wave.SINE, 0.8),
            )
        )

        RetroSound.WATER_DROP -> buildSweep(
            startFreq = 360.0 * pitch,
            endFreq = 1680.0 * pitch,
            durationSec = 0.14,
            wave = Wave.SINE,
            exponential = true,
            volume = 0.85,
            harmonicMix = 0.25,
        )

        RetroSound.DROID_CHIRP -> buildDroidChirp(pitch)

        RetroSound.PIXIE_DUST -> buildChimeArpeggio(
            freqs = listOf(1046.5, 1318.5, 1567.98, 2093.0, 2637.0).map { it * pitch },
            stepSec = 0.055,
            decaySec = 0.22,
        )

        RetroSound.HOLO_SONAR -> buildDualHarmonicPing(
            f1 = 987.77 * pitch,
            f2 = 1479.98 * pitch,
            durationSec = 0.34,
        )

        RetroSound.LOLLIPOP_BLOOP -> buildSweep(
            startFreq = 520.0 * pitch,
            endFreq = 980.0 * pitch,
            durationSec = 0.09,
            wave = Wave.TRIANGLE,
            exponential = true,
            volume = 0.78,
            harmonicMix = 0.15,
        )

        RetroSound.MATCH_FANFARE -> buildChimeArpeggio(
            freqs = listOf(523.25, 659.25, 783.99, 1046.5, 1318.5, 1567.98).map { it * pitch },
            stepSec = 0.065,
            decaySec = 0.28,
            squareMix = 0.22,
        )

        RetroSound.SPRING_BOING -> buildSpringBoing(pitch)

        RetroSound.LASER_SPAWN -> buildSequence(
            listOf(
                ToneSeg(2200.0 * pitch, 280.0 * pitch, 0.13, Wave.SQUARE, 0.52),
                ToneSeg(1850.0 * pitch, 340.0 * pitch, 0.11, Wave.SQUARE, 0.45),
            )
        )

        RetroSound.DTMF_RETRO -> buildDtmf(697.0 * pitch, 1209.0 * pitch, 0.11)

        RetroSound.MARIMBA_DOUBLE -> buildChimeArpeggio(
            freqs = listOf(698.46 * pitch, 1046.5 * pitch),
            stepSec = 0.09,
            decaySec = 0.16,
        )

        RetroSound.ALARM_CHIRP -> buildSequence(
            listOf(
                ToneSeg(1760.0 * pitch, 1760.0 * pitch, 0.065, Wave.SQUARE, 0.45),
                ToneSeg(0.0, 0.0, 0.045, Wave.SINE, 0.0),
                ToneSeg(1975.5 * pitch, 1975.5 * pitch, 0.065, Wave.SQUARE, 0.45),
                ToneSeg(0.0, 0.0, 0.045, Wave.SINE, 0.0),
                ToneSeg(2349.3 * pitch, 2349.3 * pitch, 0.12, Wave.SQUARE, 0.48),
            )
        )

        RetroSound.BOOT_CHIME -> buildChimeArpeggio(
            freqs = listOf(440.0, 554.37, 659.25, 880.0, 1108.73).map { it * pitch },
            stepSec = 0.085,
            decaySec = 0.36,
            squareMix = 0.12,
        )

        RetroSound.CHAT_BUBBLE_POP -> buildSequence(
            listOf(
                ToneSeg(420.0 * pitch, 1180.0 * pitch, 0.065, Wave.SINE, 0.78),
                ToneSeg(1320.0 * pitch, 1580.0 * pitch, 0.055, Wave.TRIANGLE, 0.6),
            )
        )
    }

    private enum class Wave { SINE, SQUARE, TRIANGLE }

    private data class ToneSeg(
        val startFreq: Double,
        val endFreq: Double,
        val durationSec: Double,
        val wave: Wave,
        val volume: Double,
    )

    private fun buildSequence(segments: List<ToneSeg>): ShortArray {
        val totalSamples = segments.sumOf { (it.durationSec * sampleRate).toInt() }
        val output = ShortArray(totalSamples)
        var cursor = 0
        for (seg in segments) {
            val count = (seg.durationSec * sampleRate).toInt()
            var phase = 0.0
            for (i in 0 until count) {
                val progress = i.toDouble() / count.coerceAtLeast(1)
                val freq = seg.startFreq + (seg.endFreq - seg.startFreq) * progress
                val env = attackReleaseEnvelope(progress)
                val sampleVal = if (freq <= 0.0) 0.0 else osc(seg.wave, phase) * seg.volume * env
                phase += 2.0 * PI * freq / sampleRate
                if (cursor < totalSamples) {
                    output[cursor++] = (sampleVal * Short.MAX_VALUE * 0.72).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }
            }
        }
        return output
    }

    private fun buildSweep(
        startFreq: Double,
        endFreq: Double,
        durationSec: Double,
        wave: Wave,
        exponential: Boolean,
        volume: Double,
        harmonicMix: Double,
    ): ShortArray {
        val count = (durationSec * sampleRate).toInt()
        val output = ShortArray(count)
        var phase = 0.0
        for (i in 0 until count) {
            val p = i.toDouble() / count.coerceAtLeast(1)
            val freq = if (exponential) {
                startFreq * Math.pow(endFreq / startFreq, p)
            } else {
                startFreq + (endFreq - startFreq) * p
            }
            val env = sin(PI * p) * exp(-1.6 * p)
            val main = osc(wave, phase)
            val overtone = sin(phase * 2.0) * harmonicMix
            val sampleVal = (main + overtone) * volume * env
            phase += 2.0 * PI * freq / sampleRate
            output[i] = (sampleVal * Short.MAX_VALUE * 0.72).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return output
    }

    private fun buildDroidChirp(pitch: Double): ShortArray {
        val durationSec = 0.28
        val count = (durationSec * sampleRate).toInt()
        val output = ShortArray(count)
        var carrierPhase = 0.0
        var modPhase = 0.0
        for (i in 0 until count) {
            val p = i.toDouble() / count.coerceAtLeast(1)
            val carrierFreq = (480.0 + 360.0 * sin(p * PI * 3.0)) * pitch
            val modFreq = (110.0 + 220.0 * p) * pitch
            val modIndex = 2.6 * (1.0 - p * 0.5)
            val env = attackReleaseEnvelope(p)
            val fm = sin(carrierPhase + modIndex * sin(modPhase))
            val gritty = if (fm > 0) 0.2 else -0.2
            val sampleVal = (fm * 0.78 + gritty * 0.22) * env * 0.7
            carrierPhase += 2.0 * PI * carrierFreq / sampleRate
            modPhase += 2.0 * PI * modFreq / sampleRate
            output[i] = (sampleVal * Short.MAX_VALUE * 0.75).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return output
    }

    private fun buildSpringBoing(pitch: Double): ShortArray {
        val durationSec = 0.34
        val count = (durationSec * sampleRate).toInt()
        val output = ShortArray(count)
        var phase = 0.0
        for (i in 0 until count) {
            val p = i.toDouble() / count.coerceAtLeast(1)
            val wobble = sin(p * 2.0 * PI * 7.5) * 140.0 * (1.0 - p * 0.5)
            val freq = (240.0 + 460.0 * p + wobble).coerceAtLeast(90.0) * pitch
            val env = exp(-2.4 * p) * (1.0 - exp(-60.0 * p))
            val sampleVal = (sin(phase) * 0.7 + osc(Wave.TRIANGLE, phase * 1.5) * 0.3) * env * 0.8
            phase += 2.0 * PI * freq / sampleRate
            output[i] = (sampleVal * Short.MAX_VALUE * 0.75).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return output
    }

    private fun buildChimeArpeggio(
        freqs: List<Double>,
        stepSec: Double,
        decaySec: Double,
        squareMix: Double = 0.0,
    ): ShortArray {
        val totalSec = (freqs.size - 1) * stepSec + decaySec
        val totalSamples = (totalSec * sampleRate).toInt()
        val mix = DoubleArray(totalSamples)
        freqs.forEachIndexed { idx, freq ->
            val startIdx = (idx * stepSec * sampleRate).toInt()
            val noteSamples = (decaySec * sampleRate).toInt()
            for (i in 0 until noteSamples) {
                val target = startIdx + i
                if (target >= totalSamples) break
                val t = i.toDouble() / sampleRate
                val env = exp(-9.5 * t) * (1.0 - exp(-220.0 * t))
                val phase = 2.0 * PI * freq * t
                val tone = sin(phase) * (1.0 - squareMix) +
                    osc(Wave.SQUARE, phase) * squareMix +
                    sin(phase * 2.0) * 0.22
                mix[target] += tone * env * 0.48
            }
        }
        return ShortArray(totalSamples) { i ->
            (mix[i].coerceIn(-1.0, 1.0) * Short.MAX_VALUE * 0.75).toInt().toShort()
        }
    }

    private fun buildDualHarmonicPing(f1: Double, f2: Double, durationSec: Double): ShortArray {
        val count = (durationSec * sampleRate).toInt()
        return ShortArray(count) { i ->
            val t = i.toDouble() / sampleRate
            val env = exp(-7.5 * t) * (1.0 - exp(-200.0 * t))
            val s = (sin(2.0 * PI * f1 * t) * 0.6 + sin(2.0 * PI * f2 * t) * 0.4) * env
            (s * Short.MAX_VALUE * 0.78).toInt().toShort()
        }
    }

    private fun buildDtmf(f1: Double, f2: Double, durationSec: Double): ShortArray {
        val count = (durationSec * sampleRate).toInt()
        return ShortArray(count) { i ->
            val p = i.toDouble() / count.coerceAtLeast(1)
            val t = i.toDouble() / sampleRate
            val env = attackReleaseEnvelope(p)
            val s = (sin(2.0 * PI * f1 * t) + sin(2.0 * PI * f2 * t)) * 0.42 * env
            (s * Short.MAX_VALUE * 0.75).toInt().toShort()
        }
    }

    private fun osc(wave: Wave, phase: Double): Double = when (wave) {
        Wave.SINE -> sin(phase)
        Wave.SQUARE -> if (sin(phase) >= 0.0) 1.0 else -1.0
        Wave.TRIANGLE -> (2.0 / PI) * kotlin.math.asin(sin(phase))
    }

    private fun attackReleaseEnvelope(p: Double): Double {
        val attack = (p / 0.08).coerceAtMost(1.0)
        val release = ((1.0 - p) / 0.18).coerceAtMost(1.0)
        return attack * release
    }
}
