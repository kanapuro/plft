> **Archived, no longer maintained**
>
> i'm keeping this mod here for historical purposes only. everything below is old, including the compatibility notes. i haven't tested it on the latest game patches.

# Porting Lib Fluid Tracer

I made this to track down crashes involving [Porting Lib](https://modrinth.com/mod/porting_lib) by [Fabricators of Create](https://github.com/Fabricators-of-Create/Porting-Lib). Modrinth credits alphamode and tropheusj.

When a Fabric pack crashes during fluid registration, the stack in the crash report can end in Porting Lib. This mod prints the stack earlier, when a flowing fluid finishes construction. Look for the first caller from another mod in each trace.

## History

| Milestone | Date |
| --- | --- |
| Original source and [Modrinth project](https://modrinth.com/mod/plft) | May 30, 2026 |
| Last published build, [1.0.0](https://modrinth.com/mod/plft/version/9MXovcbC) | June 2, 2026 |
| Source restored for 1.0.1 | December 27, 2026 |

The last published target was Minecraft Java 1.20.1 with Fabric Loader 0.19.2 or newer. The 1.0.1 build keeps that target. Its callbacks passed a headless check. In-game tracing still needs a test with Porting Lib.

## Using the tracer

Install the JAR alongside Porting Lib in a Minecraft 1.20.1 instance with Fabric Loader 0.19.2 or newer. Reproduce the issue, then search the launcher console for `[attdebug] Constructed`. Remove the tracer after collecting the log.

The tracer watches BaseFlowingFluid and ForgeFlowingFluid if present. A constructor that throws before returning will leave no trace from that invocation. Check the crash report before attributing a failure to the caller.

## Building

Use JDK 21 and run `./gradlew build` or `.\gradlew.bat build`. The mod targets Java 17 and the JAR lands in `build/libs`. The smoke check invokes both callbacks outside Minecraft and checks the diagnostic for a missing Porting Lib installation.

## 1.0.1

Restored the original 1.0.0 source, kept the mod ID `attdebug`, and replaced overlapping constructor hooks with a single hook per class. The mixin configuration targets Java 17.

[Modrinth](https://modrinth.com/mod/plft)
