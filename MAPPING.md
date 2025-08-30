# HTML5 to Android Mapping

This file describes how HTML5 components and functions map to their Android/Kotlin equivalents.

## Core Game Classes

| HTML5 Class | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `CMain` | `App : Application` | Application class managing global state |
| `CGame` | `GameViewModel : ViewModel` | Core game logic and state management |
| `CScenario` | `PhysicsEngine` | Simplified 2D physics for ball movement |
| `CBall` | `Ball : Composable` | Renders and animates the ball |
| `CGoalKeeper` | `Goalkeeper : Composable` | Renders and animates the goalkeeper |
| `CPlayer` | `Player : Composable` | Renders and animates the player |
| `CInterface` | `GameScreen : Composable` | Main game UI |
| `CMenu` | `MenuScreen : Composable` | Main menu UI |
| `CWinPanel` | `GameOverScreen : Composable` | Game over/win screen |

## UI Components

| HTML5 Component | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `CTextButton` | `Button` (Compose) | Standard UI button |
| `CToggle` | `Switch` (Compose) | Toggle for audio, fullscreen |
| `CGfxButton` | `Button` (Compose) | Graphical button with sprite |
| `CCTLText` | `Text` (Compose) | Text rendering with effects |
| `CScoreBoard` | `ScoreBoard : Composable` | Score display component |
| `CLaunchBoard` | `AttemptsBoard : Composable` | Attempts display component |

## Libraries/Frameworks

| HTML5 Library | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| CreateJS/EaselJS | Jetpack Compose | 2D rendering and UI |
| Three.js | OpenGL ES / Compose.Graphics | 3D transformations (simplified) |
| Howler.js | Media3/ExoPlayer | Audio playback |
| Cannon.js | Custom Physics | Simplified 2D physics engine |
| jQuery | Android SDK / Kotlin | DOM manipulation (not needed) |

## Game State Management

| HTML5 State | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `STATE_LOADING` | `GameState.LOADING` | Initial asset loading |
| `STATE_MENU` | `GameState.MENU` | Main menu screen |
| `STATE_HELP` | `GameState.HELP` | Help/instructions screen |
| `STATE_GAME` | `GameState.PLAYING` | Active gameplay |
| `STATE_PAUSE` | `GameState.PAUSED` | Paused gameplay |
| `STATE_FINISH` | `GameState.GAME_OVER` | Game over/win screen |

## Asset Handling

| HTML5 Method | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `createBitmap` | `painterResource` | Load image resources |
| `createSprite` | `AnimationDrawable` | Frame-by-frame animations |
| `playSound` | `ExoPlayer.play()` | Trigger sound effects |
| `stopSound` | `ExoPlayer.stop()` | Stop sound effects |
| `setVolume` | `ExoPlayer.volume` | Adjust audio volume |

## Physics & Animation

| HTML5 Concept | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `CANNON.World` | `PhysicsEngine` | Game physics world |
| `CANNON.Body` | `PhysicsBody` | Physical object |
| `CANNON.Sphere` | `BallPhysics` | Ball physics properties |
| `CANNON.Vec3` | `Offset3D` | 3D vector for position/velocity |
| `createjs.Tween` | `Animatable.animate` | Value animations |
| `SpriteSheet` | `AnimationDrawable` | Sprite animations |

## Input Handling

| HTML5 Event | Android/Kotlin Equivalent | Notes |
| :--- | :--- | :--- |
| `mousedown` | `PointerInputChange.press` | Start of drag gesture |
| `pressmove` | `PointerInputChange.move` | Drag movement |
| `pressup` | `PointerInputChange.release` | End of drag gesture |
| `click` | `onClick` | Button presses |

## Audio Management

| HTML5 Howler.js | Android/Kotlin Media3 | Notes |
| :--- | :--- | :--- |
| `Howl` | `ExoPlayer` | Audio player instance |
| `play()` | `ExoPlayer.play()` | Play sound |
| `stop()` | `ExoPlayer.stop()` | Stop sound |
| `volume()` | `ExoPlayer.volume` | Set volume |
| `mute()` | `ExoPlayer.volume = 0f` | Mute audio |

This mapping provides a clear path for converting the HTML5 game logic and structure into idiomatic Android/Kotlin code using modern Jetpack Compose and Media3 libraries.