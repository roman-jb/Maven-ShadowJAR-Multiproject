## This is an advanced Maven Shadow Jar Project sample.
#### How it works:
* `ShadowModule` depends on `proto` Module.
* `ShadowModule` generates a ShadowJAR (`ShadowModule-1.0-SNAPSHOT-shaded.jar`), relocating `proto` Module's classes from `master.dev` to `stable.prod`.
* `production` Module depends on `ShadowModule` and uses its relocated (`stable.prod`) classes.


