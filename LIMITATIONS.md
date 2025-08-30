# Technical Limitations

## 3D to 2D Conversion
- The original HTML5 game uses Three.js for some 3D effects. These will be simplified to 2D equivalents in the Android port.
- Depth perception and 3D object interactions are approximated using 2D scaling and positioning.

## Physics Engine
- The HTML5 game uses Cannon.js for physics. The Android port will use a simplified 2D physics model.
- Complex 3D ball trajectories are reduced to 2D paths with Z-axis represented by scaling.

## Animation System
- HTML5 uses CreateJS for sprite animations. Android uses AnimationDrawable or Compose animations.
- Frame-by-frame animations are preserved, but the underlying system is different.

## Input Handling
- Touch gestures in Android are handled differently than mouse events in HTML5.
- Drag start/end detection might have slight differences in sensitivity.

## Audio Synchronization
- Audio timing might vary slightly between Howler.js and Media3/ExoPlayer.
- Simultaneous sound effects might need prioritization in Android.

## Performance Considerations
- The Android port targets a minimum SDK of 24, which may limit some advanced graphics features available in newer Android versions.
- Device fragmentation means performance optimizations are generalized.

## Asset Quality
- Some assets might be resized or compressed to fit Android's resource constraints.
- Texture compression formats might differ from HTML5's web-based formats.

## Browser vs. Native Differences
- HTML5's canvas rendering pipeline differs from Android's native UI rendering.
- Features like browser-based fullscreen are replaced with Android's immersive mode.