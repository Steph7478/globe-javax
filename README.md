# Interactive 3D Globe with JavaFX

An interactive, hardware-accelerated 3D Globe application built with JavaFX. This project features a rotating Earth model with realistic lighting, smooth camera controls, and a subtle atmospheric shadow effect.

## 🚀 Features

* **3D Sphere Rendering:** Uses high-quality texture mapping for the Earth's surface.
* **Synchronized Lighting:** A `PointLight` is bound to the camera's position, ensuring the globe is always illuminated from the viewer's perspective, even during zoom.
* **Dynamic Camera:** * **Orbit Rotation:** Rotate around the globe using mouse drag.
    * **Smooth Zoom:** Zoom in and out using the scroll wheel without losing light intensity.
* **Atmospheric Shadow:** A custom "nearly invisible" dark-blue contour effect implemented via a secondary sphere with front-face culling.
* **Responsive UI:** The 3D SubScene automatically resizes to fit the window, supporting full-screen mode.

## 🛠️ Controls

| Action | Input |
| :--- | :--- |
| **Rotate Globe** | Click and Drag Mouse |
| **Zoom In/Out** | Scroll Wheel |
| **Resize Window** | Drag window corners (Globe stays centered) |
