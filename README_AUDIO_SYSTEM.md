# Audio System Implementation

## Media3/ExoPlayer Integration

The HTML5 game uses Howler.js for audio. In Android, we'll use Media3/ExoPlayer to achieve similar functionality.

## Implementation Plan

1. Add Media3 dependencies to `build.gradle.kts`:
   ```kotlin
   implementation("androidx.media3:media3-exoplayer:1.6.1")
   implementation("androidx.media3:media3-ui:1.6.1")
   ```

2. Create an `AudioManager` class to handle:
   - Loading and playing sound effects
   - Playing background music
   - Volume control
   - Audio focus management

3. Map HTML5 audio files to Android resources:
   - `sounds/click.mp3` → `res/raw/click.mp3`
   - `sounds/kick.mp3` → `res/raw/kick.mp3`
   - `sounds/goal.mp3` → `res/raw/goal.mp3`
   - `sounds/ball_saved.mp3` → `res/raw/ball_saved.mp3`
   - `sounds/pole.mp3` → `res/raw/pole.mp3`
   - `sounds/drop_bounce_grass.mp3` → `res/raw/drop_bounce_grass.mp3`
   - `sounds/soundtrack.mp3` → `res/raw/soundtrack.mp3`

4. Implement audio triggers in game events:
   - Button clicks
   - Ball kicks
   - Goals
   - Saves
   - Ball hitting pole
   - Ball bouncing

## AudioManager Interface

```kotlin
class AudioManager {
    fun initialize(context: Context)
    fun playSound(soundId: Int)
    fun playMusic(musicId: Int)
    fun setVolume(volume: Float)
    fun mute()
    fun unmute()
    fun release()
}
```

## Usage in Game

Each game event that triggered audio in HTML5 will call the appropriate method in `AudioManager`.

For example:
- When a goal is scored: `audioManager.playSound(R.raw.goal)`
- When the game starts: `audioManager.playMusic(R.raw.soundtrack)`
- When a button is clicked: `audioManager.playSound(R.raw.click)`