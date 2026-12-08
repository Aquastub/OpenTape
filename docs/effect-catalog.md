# Effect catalog (j20)

## Structure
- j20 builds 28 effects as f20(id, displayName) and has lookup and apply helpers.
- f20 holds the effect settings and a list (field t) of c20 parameters.
- c20: a = parameter name, b and c = two floats (probably the ends of a slider range, not confirmed), d = a flag (meaning unknown), e = an extra float.
- f20.a(name, x, y) adds with d=true; f20.b adds with d=false; f20.c stores b=0, c=x, e=y.
- j20.l and j20.m push a changed value, by name, into the renderers (c30, fl1).

## Effects
| id | name |
|---|---|
| boostr | R-Tape |
| boostg | G-Tape |
| boostb | B-Tape |
| freevhs | Free VHS |
| vhs | True VHS |
| broke | Chewed |
| vision | Vision |
| sharpvision | Vision+ |
| nightvision_a | Night Vision |
| fisheye | Fisheye |
| fisheye_night | Night Fisheye |
| fisheye_vhs | Skate Cam |
| generation | Generation |
| generation_loss | Generation Loss |
| nighttime_a | Lunar |
| clean | Fresh Tape |
| tv | Off Air |
| skyline | Skyline |
| interlace | Interlaced |
| datamosh | Datamosh |
| datamosh_vhs | Mosh Tape |
| super8 | Super 8 |
| super8_pro | Projector |
| minidv | MiniDV |
| minidv_interlaced | DV 60i |
| vhs_pro | Composite |
| rgb_echo | Trails |
| colorwarp | Bad Cable |
