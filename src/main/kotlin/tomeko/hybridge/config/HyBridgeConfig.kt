package tomeko.hybridge.config

//? if forge {
/*import cc.polyfrost.oneconfig.config.Config
import cc.polyfrost.oneconfig.config.annotations.*
import cc.polyfrost.oneconfig.config.data.InfoType
import cc.polyfrost.oneconfig.config.data.Mod
import cc.polyfrost.oneconfig.config.data.ModType
*///?} else {
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.*
//?}
import tomeko.hybridge.utils.Constants

object HyBridgeConfig : Config(
    //? if forge {
    /*Mod(
        Constants.MOD_NAME,
        ModType.HYPIXEL,
        Constants.MOD_ICON
    ),
    "${Constants.MOD_ID}.json"
    *///?} else {
    "${Constants.MOD_ID}.json",
    Constants.MOD_ICON,
    Constants.MOD_NAME,
    Category.HYPIXEL
    //?}
) {
    //? if forge {
    //@Exclude
    //?}
    val DEPENDENCIES: List<Pair<String, List<String>>> = listOf(

    )

    fun register() {
        //? if forge {
        //initialize()
        //?} else {
        preload()
        //?}
        for ((condition, dependencies) in DEPENDENCIES) {
            for (dependency in dependencies) {
                addDependency(dependency, condition)
            }
        }
        hideIf("debugModeInfo") { true }
        hideIf("debugModeEnabled") { true }
        hideIf("debugModeHeight") { true }
    }

    //? if !forge {
    @MasterToggle
    var enabled: Boolean = true
    //?}

    //? if forge {
    //@Exclude
    //?}
    private const val CATEGORY_GENERAL = "General"

    //? if forge {
    //@Exclude
    //?}
    private const val SUBCATEGORY_HEIGHT_OVERLAY = "Height Overlay"

    @Switch(
        //? if forge {
        //name =
        //?} else {
        title =
            //?}
            "Height Overlay",
        description = "Darken blocks on height limit in Hypixel The Bridge",
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_HEIGHT_OVERLAY
    )
    var heightOverlay = true

    @Slider(
        //? if forge {
        //name =
        //?} else {
        title =
            //?}
            "Opacity (%)",
        description = "How dark the blocks at the height limit are in Hypixel The Bridge",
        min = 0f, max = 100f,
        //? if forge
        //step = 1,
        //? else
        step = 1f,
        category = CATEGORY_GENERAL,
        subcategory = SUBCATEGORY_HEIGHT_OVERLAY
    )
    var heightOverlayOpacity = 67


    //? if forge {
    //@Exclude
    //?}
    private const val CATEGORY_DEBUG = "Debug"

    @Info(
        //? if forge {
        //text =
        //?} else {
        title =
            //?}
            "Probably should stay disabled",
        //? if forge {
        //type = InfoType.WARNING,
        //?}
        category = CATEGORY_DEBUG,
    )
    var debugModeInfo: Nothing? = null

    @Switch(
        //? if forge {
        //name =
        //?} else {
        title =
            //?}
            "Debug Mode",
        category = CATEGORY_DEBUG,
    )
    var debugModeEnabled = false
        //? if !forge
        get() = HyBridgeConfig.enabled && field

    @Slider(
        //? if forge {
        //name =
        //?} else {
        title =
            //?}
            "Debug Mode Height",
        min = 0f, max = 100f,
        //? if forge
        //step = 1,
        //? else
        step = 1f,
        category = CATEGORY_DEBUG
    )
    var debugModeHeight = 10
}