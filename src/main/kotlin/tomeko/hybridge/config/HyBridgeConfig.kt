package tomeko.hybridge.config

import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.*
import tomeko.hybridge.utils.Constants

object HyBridgeConfig : Config(
    "${Constants.MOD_ID}.json",
    Constants.MOD_ICON,
    Constants.MOD_NAME,
    Category.HYPIXEL
) {
    val DEPENDENCIES: List<Pair<String, List<String>>> = listOf(

    )

    fun register() {
        preload()
        for ((condition, dependencies) in DEPENDENCIES) {
            for (dependency in dependencies) {
                addDependency(dependency, condition)
            }
        }
    }

    //? if !forge {
    @MasterToggle
    var enabled: Boolean = true
    //?}

    private const val CATEGORY_GENERAL = "General"

    private const val SUBCATEGORY_HEIGHT_OVERLAY = "Height Overlay"

    @Switch(
        title =
            "Height Overlay",
        description = "Darken blocks on height limit in Hypixel The Bridge",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_HEIGHT_OVERLAY
    )
    var heightOverlay = true

    @Slider(
        title =
            "Opacity (%)",
        description = "How dark the blocks at the height limit are in Hypixel The Bridge",
        min = 0f, max = 100f,
        step = 1f,
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_HEIGHT_OVERLAY
    )
    var heightOverlayOpacity = 67


    private const val CATEGORY_DEBUG = "Debug"

    @Info(
        title =
            "Probably should stay disabled",
        category = CATEGORY_DEBUG,
    )
    var debugModeInfo: Nothing? = null

    @Switch(
        title =
            "Debug Mode",
        category = CATEGORY_DEBUG,
    )
    var debugModeEnabled = false
        //? if !forge
        get() = HyBridgeConfig.enabled && field

    @Slider(
        title =
            "Debug Mode Height",
        min = 0f, max = 100f,
        step = 1f,
        category = CATEGORY_DEBUG
    )
    var debugModeHeight = 10
}
