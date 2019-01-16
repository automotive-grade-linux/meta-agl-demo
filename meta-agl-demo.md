**WRITER NOTES:** This file is the "README.md" file in the "meta-agl-demo"
repo.  You can clone the repo using this command:

```bash
git clone https://gerrit.automotivelinux.org/gerrit/AGL/meta-agl-demo
```

Questions about this repo include:

1. Is this repo still a major repo to be listed alongside the `meta-agl` repo?
2. What can you run DEMO on?  Only on the R-Car boards?

## Introduction

The `meta-agl-demo` layer is the reference user interface layer for the DEMO
platform of Automotive Grade Linux (AGL).
The layer provides a reference platform and applications.
The BitBake target name for the DEMO platform is `agl-demo-platform`, which is
the full DEMO platform image.

## Layer Dependencies

**WRITER NOTES:** Because this uses "jethro" from the Yocto Project, I would
suspect the information here is old and out of date.  Additionally, listing
"poky" as a dependency does not make a lot of sense as anyone building anything
for AGL is going to be using Yocto Project (i.e. "poky").  Not sure about
including any of this information.

### Base Dependencies [agl-demo]

**WRITER NOTES:** This looks to be a bunch of fundamental dependencies.
Using `agl-demo` in the title is confusing.  If you look at the `layer.conf`
file for the `meta-agl-demo` layer, you will see that the
[BBFILE_COLLECTIONS](https://yoctoproject.org/docs/2.7/ref-manual/ref-manual.html#var-BBFILE_COLLECTIONS)
variable is appended with the string "agl-demo".  All this is saying is that
the configuration file is giving a label to the set of recipes in the
layer.  The label happens to be "agl-demo".  I am inclined to think that
the purpose of this section is to list out the base dependencies of the
layer.

* URI: git://git.yoctoproject.org/poky
  > branch         : jethro
  > tested revision: 40376446904ae3529be41737fed9a0b650ed167d

* URI: https://gerrit.automotivelinux.org/gerrit/AGL/meta-agl
  > branch:   master

* URI: git://git.openembedded.org/meta-openembedded
  > layer          : meta-openembedded
  > branch         : jethro
  > tested revision: 8ab04afbffb4bc5184cfe0655049de6f44269990

  Specifically, out of `meta-openembedded`, these sub-layers are used:

  - meta-oe
  - meta-multimedia
  - meta-efl
  - meta-networking
  - meta-python
  - meta-ruby


* URI: https://github.com/meta-qt5/meta-qt5.git
  > branch:   jethro (b/c of qt-5.5.x)
  > tested revision: ea37a0bc987aa9484937ad68f762b4657c198617

### Hardware Dependencies

**WRITER NOTES:** The question remains is the R-Car Gen2 (Porter)
board the only thing a person can build and run the DEMO on?

Aside from the previously listed base dependencies, if you are using
the Renesas R-Car Gen2 (Porter) board, these dependencies exist:

* URI: https://gerrit.automotivelinux.org/gerrit/AGL/meta-renesas
  > branch:   agl-1.0-bsp-1.8.0
  > tested revision: 82611ccadef36ab0b8a6fd6fb1cf055e115f1ef5
  > (or later)

### Feature Dependencies

**WRITER NOTES:** I don't know how these break out for organization.

The following dependencies exist for specific AGL features:

* The feature `agl-appfw-smack` has these dependencies:

  > `meta-intel-iot-security`

    - URI: https://github.com/01org/meta-intel-iot-security
    - branch            : jethro
    - tested revision: c5906a1553513ef192a58231700357c5f14f4ae4

  > `meta-agl-extra/meta-app-framework`

    - URI: https://gerrit.automotivelinux.org/gerrit/gitweb?p=AGL/meta-agl-extra.git
    - branch            : master

* The feature `agl-sota` has these dependencies:

  > `meta-agl-extra/meta-sota`

    - URI: https://gerrit.automotivelinux.org/gerrit/gitweb?p=AGL/meta-agl-extra.git
    - branch            : master

  > `meta-openembedded`

    - layer          : meta-openembedded
    - branch         : jethro
    - tested revision: 8ab04afbffb4bc5184cfe0655049de6f44269990

      In particular, the `meta-openembedded` layer depends on the following
      sub-layers:

      - `meta-openembedded/meta-filesystems`
      - `meta-openembedded/meta-ruby`

  > `meta-rust`

    - URI: https://github.com/konsulko/meta-rust
    - branch            : jethro
    - tested revision: 395cde581938d862abb6a9219c0118c81cf01da2

* The feature `agl-netboot` has these dependencies:

  > `meta-agl/meta-netboot`

    - URI: https://gerrit.automotivelinux.org/gerrit/gitweb?p=AGL/meta-agl.git
    - branch            : master


## Packagegroups

**WRITER NOTES:** I am not sure if the packagegroup information applies any
longer.  I am leaving it as is with some simple improvements to the writing.

AGL DEMO Platform's package group design consists of the following:

### packagegroup-agl-demo-platform

This packagegroup is used for generating the `agl-demo-platform` image,
which is the full image for the AGL distributions IVI profile.

As meta-agl's design of packagegroups, the `agl-demo-platform.bb` recipe contains
only `packagegroup-agl-demo-platform` and the packages of the DEMO applications.

``agl-demo-platform`` contains the following four packagegroups:

  * `packagegroup-agl-image-minimal`
  * `packagegroup-agl-image-ivi`
  * `packagegroup-ivi-common-core`
  * `packagegroup-agl-demo-platform`

### packagegroup-agl-appfw*

These packagegroups contain packages for the AGL distribution's
Application Framework.
Subsystem should maintain `packagegroup-agl-appfw-[subsystem].bb`, which
should hold sufficient packages for the Application Framework.

Subsystems also can maintain their own packagegroups using appropriate
`recipes-*/`.
For example, Qt5 has two packagegroups in `meta-agl-demo`:
`packagegroup-agl-appfw-native-qt5` and `packagegroup-agl-demo-qt-examples`,
which are under `recipes-qt/`.

The `packagegroup-agl-appfw-native-qt5` is included by
`packagegroup-agl-appfw-native` because Qt5 belongs to native application
framework of AGL Distro.

Because the `packagegroup-agl-demo-qt-examples` is not mandatory for
the AGL Application Framework and the AGL DEMO, the packagegroup is added
to the layer's `local.conf` file only when needed.
