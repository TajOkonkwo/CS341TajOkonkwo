# Game World
by Taj Okonkwo
* Parts of code adapted from Trish Cornez
* Comments, documentation, and code generated in part by GitHub Copilot

## Goals
* A simple Swing game for controling four moving objects

## Requirements
* Each of the four objects has their own default movement pattern.
* When [tab] is selected, the current controled object will lose user control and the user will control another one. Their movement by the user is the same as their automatic movement
* Objects
    * A (Yellow) - Up/Down
    * B (Red) - Counterclockwise movement
    * C (Purple) - Left/Right
    * D (Blue) - Free-Moving (stationary when not active)
<br></br>
* Use OOP principles of *encapsulation*, *abstraction*, *inheritence*, and *polymorphism*
* Implement **observer design pattern**
* Implement **model-view-controller architecture pattern**

## Use Cases
* Player of the game
    * Uses arrow buttons or WASD to move object
        * Tests:
        * Whether the object will stay contained in the boundary
        * Whether the outlined object will have its red outline follow the object
        * What happens if user uses incorrect movement keys
    * Presses [tab] to switch active object
        * Tests:
        * Whether pressing [tab] changes the object
        * How changing the highlighted object affects motion
* Misc Tests:
    * Observer Pattern
        * Test attaching and detaching observers from a subject (JUnit)
        * Test sending events with no arguments (JUnit)
        * Test sending events with arguments (JUnit)
        * Test receiving events with no arguments (JUnit)
        * Test receiving events with arguments (JUnit)
