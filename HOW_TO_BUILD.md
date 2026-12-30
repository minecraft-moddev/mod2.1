# Building IronForge Armor Systems (Minecraft 1.21.1 · NeoForge 21.1.77)

## Option 1: Build with GitHub Actions (No Java install needed!)
This project already includes `.github/workflows/build.yml`.

1. Unzip this archive on your computer or phone.
2. Create a new repository on [github.com](https://github.com/new) (Public or Private).
3. Upload **all extracted files and folders** — make sure the `.github/workflows/build.yml` file is included at the root of the repo.
4. Open the **Actions** tab on your GitHub repo.
5. Wait ~2–3 minutes for **Build NeoForge 1.21.1 Mod** to finish with a green checkmark.
6. Click the completed run, scroll down to **Artifacts**, and download `ironforge-neoforge-1.21.1.zip` — your real `.jar` is inside!
7. Drop that `.jar` into your Minecraft 1.21.1 NeoForge `mods/` folder.

## Option 2: Build Locally on PC
- Requires **Java JDK 21** and **Gradle 8.10+** (or open in IntelliJ IDEA).
- Run `gradle build` inside the extracted folder.
- Your jar appears at `build/libs/ironforge-1.0.0.jar`.

## Included Keybinds
- **R** — Repulsor Blast
- **U** — Unibeam Chest Cannon
- **M** — Mask On / Off (animated JARVIS HUD)
- **H** — Secondary Suit / House Party Protocol
- **L** — Suit Lights On / Off
- **F** — Flight Thrusters Toggle
- **J** — Remove Arc Reactor (10s screen dim sequence)

All code, dialogue lines (108), and suit definitions (14) are 100% original.
