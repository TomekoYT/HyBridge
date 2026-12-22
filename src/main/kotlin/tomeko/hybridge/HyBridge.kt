package tomeko.hybridge

//? if ornithe {
import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
/*import net.fabricmc.api.ClientModInitializer
*///?}
import tomeko.hybridge.commands.*
import tomeko.hybridge.config.*
import tomeko.hybridge.heightlimit.*
import tomeko.hybridge.location.*
import tomeko.hybridge.utils.*

class HyBridge
//? if ornithe {
: ModInitializer
//?} elif fabric {
    /*: ClientModInitializer
*///?}
{
    override
    fun
    //? if ornithe {
    init(
    //?} else {
            /*onInitializeClient(
        *///?}
    ) {
        Debug.forceLog("Initializing...")

        HyBridgeCommand.register()

        HyBridgeConfig.register()

        HeightLimitRenderer.register()

        HypixelPackets.register()

        Debug.forceLog("Initialized!")
    }
}