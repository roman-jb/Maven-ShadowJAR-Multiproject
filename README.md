## This is an advanced Maven Shadow Jar Project sample.
#### How it works:
* `ShadowModule` depends on `proto` Module.
* `ShadowModule` generates a ShadowJAR (`ShadowModule-1.0-SNAPSHOT-shaded.jar`), relocating `proto` Module's classes from `master.dev` to `stable.prod`.
* `production` Module depends on `ShadowModule` and uses its relocated (`stable.prod`) classes.

#### Note:
The Project is set as a Maven Reactor (root Project and its Subprojects), but it is not meant to run as one.\
Run `install` for `ShadowModule` and then ignore it ([Maven Tool Window](https://www.jetbrains.com/help/idea/maven-projects-tool-window.html) → `ShadowModule` → Ignore Projects); then `production` will correctly resolve the relocated classes as it will pull them from the actual shared JAR.


