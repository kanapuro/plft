> **Archived, no longer maintained**
>
> i'm keeping this mod here for historical purposes only. everything below is old, including the compatibility notes. i haven't tested it on the latest game patches.

# Porting Lib Fluid Tracer

[PLFT on Modrinth](https://modrinth.com/mod/plft)

I made this to track down crashes involving [Porting Lib](https://modrinth.com/mod/porting_lib) by [Fabricators of Create](https://github.com/Fabricators-of-Create/Porting-Lib). Modrinth credits alphamode and tropheusj.

When a Fabric pack crashes during fluid registration, the stack in the crash report can end in Porting Lib. This mod prints the stack earlier, when a flowing fluid finishes construction. Look for the first caller from another mod in each trace.

## History

| Milestone | Date |
| --- | --- |
| Project started | May 30, 2026 |
| First release, [1.0.0](https://modrinth.com/mod/plft/version/9MXovcbC) | June 2, 2026 |
| [1.0.1](https://modrinth.com/mod/plft/version/9AiMBRC8) released | December 27, 2026 |

The 1.0.1 callbacks passed a headless check. In-game tracing still needs a test with Porting Lib.

## Using the tracer

Install the JAR alongside Porting Lib in a Minecraft 1.20.1 instance with Fabric Loader 0.19.2 or newer. Reproduce the issue, then search the launcher console for `[attdebug] Constructed`. Remove the tracer after collecting the log.

The tracer watches BaseFlowingFluid and ForgeFlowingFluid if present. A constructor that throws before returning will leave no trace from that invocation. Check the crash report before attributing a failure to the caller.

## Building

Use JDK 21 and run `./gradlew build` or `.\gradlew.bat build`. The mod targets Java 17 and the JAR lands in `build/libs`. The smoke check invokes both callbacks outside Minecraft and checks the diagnostic for a missing Porting Lib installation.

## What changed in 1.0.1

Removed overlapping hooks that could print the same constructor trace twice. The mixins now target Java 17. Updated the display name and author credit, and kept the mod ID `attdebug`.
