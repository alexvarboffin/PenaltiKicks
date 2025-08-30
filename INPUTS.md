# HTML5 Project Inputs Analysis

## File Structure
```
html5/
├── index.html
├── css/
├── js/
│   ├── main.js (707 lines, primary game logic)
│   ├── easeljs-NEXT.min.js (CreateJS/EaselJS)
│   ├── howler.min.js (Audio library)
│   ├── jquery-3.2.1.min.js
│   ├── CLang.min.js
│   ├── Three.js (3D library)
│   └── CHelpText.js
├── sprites/ (Image assets)
│   ├── *.png
│   ├── gk_* (Goalkeeper animation frames)
│   └── player/ (Player animation frames)
└── sounds/ (Audio assets)
    └── *.mp3
```

## Entry Point
**File**: `index.html`
- Uses CreateJS/EaselJS for 2D rendering
- Uses Three.js for 3D elements (but appears to be 2D gameplay)
- Uses Howler.js for audio
- Canvas-based rendering (`<canvas id="canvas">`)
- Game configuration in `CMain` instantiation

## Key Frameworks/Libraries
1. **CreateJS/EaselJS** - Primary 2D rendering engine
2. **Three.js** - Used for 3D rendering (camera, transforms)
3. **Howler.js** - Audio management
4. **Cannon.js** - 3D physics engine (for ball trajectory)
5. **jQuery** - DOM manipulation

## Core Game Components (from main.js)
- **CMain** - Main game controller
- **CGame** - Core gameplay logic
- **CScenario** - Game world/physics (Cannon.js)
- **CBall** - Ball physics/rendering
- **CGoalKeeper** - Goalkeeper AI/animations
- **CPlayer** - Player animations
- **CInterface** - UI elements
- **CMenu** - Main menu
- **Sprites** - Animation frames in `sprites/` directory
- **Sounds** - Audio files in `sounds/` directory

## Game Mechanics
- Penalty kick simulation
- Physics-based ball trajectory (Cannon.js)
- Goalkeeper AI with multiple save animations
- Score tracking and multiplier system
- Touch/mouse input for shot direction and power

## Assets
### Graphics
- PNG sprite sheets for animations
- JPEG background images
- Player/goalkeeper animation frames

### Audio
- MP3 sound effects (kick, goal, save, etc.)
- MP3 soundtrack

## Key Technical Details
- Game resolution: 1360x640
- Physics at 60 FPS (FPS_DESKTOP)
- Uses a mix of 2D (EaselJS) and 3D (Three.js/Cannon.js) libraries
- Mobile responsive with touch support