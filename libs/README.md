# Projection libraries

HeadSwap Desktop no longer contains its own CarLife or link-layer protocol code. Both protocols come from these
libraries, copied verbatim (library sources only, no tests or tools):

| Module | Source | Protocol |
| --- | --- | --- |
| `:carlife` (`libs/carlife`) | [carlifepro](https://github.com/hp8crn9vmd-code/carlifepro) `CarLife-Phone-Lib/src/main` | Baidu CarLife: handshake, authentication, encryption, video/audio/touch, USB AOA stream, wireless TCP6 and hotspot beacon |
| `:carlink` (`libs/carlink`) | [carlinkpro](https://github.com/hp8crn9vmd-code/carlinkpro) `android/*`, `device/android/*`, `engine/*`, `sdk/src` | ICCOA CarLink: pairing/auth, USB mux, WFD RTSP/RTP, UIBC touch |

The app talks to them through `com.headswap.desk.CarLifeSession` (CarLife) and `com.headswap.desk.CarLinkSession` (CarLink).
See each module's LICENSE.
