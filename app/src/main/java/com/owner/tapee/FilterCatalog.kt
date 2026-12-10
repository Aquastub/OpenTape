package com.owner.tapee

data class FilterPreset(val id: String, val title: String, val description: String)

/** Readable filter catalogue based on the modes identified in the reference app. */
object FilterCatalog {
    val presets = listOf(
        FilterPreset("boostr", "R-Tape", "Warm analog tape"),
        FilterPreset("boostg", "G-Tape", "Green-tinted tape"),
        FilterPreset("boostb", "B-Tape", "Cool blue tape"),
        FilterPreset("freevhs", "Free VHS", "Soft VHS color and tracking"),
        FilterPreset("vhs", "True VHS", "Classic home-video texture"),
        FilterPreset("broke", "Chewed", "Unstable, damaged tape"),
        FilterPreset("vision", "Vision", "Soft vintage camcorder"),
        FilterPreset("sharpvision", "Vision+", "Sharper vintage video"),
        FilterPreset("nightvision_a", "Night Vision", "Green low-light look"),
        FilterPreset("fisheye", "Fisheye", "Wide action-camera lens"),
        FilterPreset("fisheye_night", "Night Fisheye", "Low-light wide lens"),
        FilterPreset("fisheye_vhs", "Skate Cam", "Wide VHS camcorder"),
        FilterPreset("generation", "Generation", "Second-generation tape"),
        FilterPreset("generation_loss", "Generation Loss", "Repeated-copy degradation"),
        FilterPreset("nighttime_a", "Lunar", "Cool night recording"),
        FilterPreset("clean", "Fresh Tape", "Clean analog color"),
        FilterPreset("tv", "Off Air", "Broadcast interference"),
        FilterPreset("skyline", "Skyline", "Cool city-night palette"),
        FilterPreset("interlace", "Interlaced", "Visible interlaced fields"),
        FilterPreset("datamosh", "Datamosh", "Digital block displacement"),
        FilterPreset("datamosh_vhs", "Mosh Tape", "Digital and analog breakup"),
        FilterPreset("super8", "Super 8", "Warm film texture"),
        FilterPreset("super8_pro", "Projector", "Projected film look"),
        FilterPreset("minidv", "MiniDV", "Early digital camcorder"),
        FilterPreset("minidv_interlaced", "DV 60i", "Interlaced digital video"),
        FilterPreset("vhs_pro", "Composite", "Composite-video color"),
        FilterPreset("rgb_echo", "Trails", "RGB channel echo"),
        FilterPreset("colorwarp", "Bad Cable", "Color-channel instability")
    )
}
