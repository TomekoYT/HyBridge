package tomeko.hybridge.location

import net.hypixel.modapi.HypixelModAPI
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket
//? if forge {
/*import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.FMLCommonHandler
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import net.minecraftforge.fml.common.gameevent.TickEvent
import net.minecraftforge.fml.common.network.FMLNetworkEvent
*///?} elif ornithe {
//import net.ornithemc.osl.networking.api.client.ClientConnectionEvents
//?} else {
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
//?}
//? if !forge
import tomeko.hybridge.config.HyBridgeConfig
import tomeko.hybridge.utils.Debug

object HypixelPackets {
    var onHypixel = false
        //? if !forge
        get() = HyBridgeConfig.enabled && field
        private set

    var inDuels = false
        //? if !forge
        get() = HyBridgeConfig.enabled && field
        private set

    var inTheBridge = false
        //? if !forge
        get() = HyBridgeConfig.enabled && field
        private set

    var currentMapName: String? = null
        private set

    fun register() {
        HypixelModAPI.getInstance().createHandler(ClientboundHelloPacket::class.java, { onHypixel = true })
        //? if forge {
        //MinecraftForge.EVENT_BUS.register(this)
        //?} elif ornithe {
        //ClientConnectionEvents.DISCONNECT.register { disableHypixel() }
        //?} else {
        ClientPlayConnectionEvents.DISCONNECT.register { _, _ -> disableHypixel() }
        //?}
        HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket::class.java, ::onLocationPacket)
        HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket::class.java)
    }

    //? if forge {
    //@SubscribeEvent
    //?}
    fun disableHypixel(
        //? if forge {
        //event: FMLNetworkEvent.ClientDisconnectionFromServerEvent
        //?}
    ) {
        onHypixel = false
        disableAll()
    }

    private fun onLocationPacket(packet: ClientboundLocationPacket) {
        Debug.log("onHypixel: $onHypixel")

        if (!packet.serverType.isPresent) {
            disableAll()
            return
        }

        val serverTypeName = packet.serverType.get().name
        Debug.log("serverTypeName: $serverTypeName <")

        inDuels = serverTypeName == "Duels"

        if (!packet.map.isPresent) {
            disableMaps()
        } else {
            currentMapName = packet.map.orElse(null)
            Debug.log("mapName: $currentMapName <")
        }

        if (!packet.mode.isPresent) {
            disableModes()
            return
        }

        val modeName = packet.mode.get()
        Debug.log("modeName: $modeName <")

        inTheBridge = inDuels && modeName.startsWith("DUELS_BRIDGE_")
    }

    private fun disableAll() {
        disableServerTypes()
        disableMaps()
        disableModes()
    }

    private fun disableServerTypes() {
        inDuels = false
    }

    private fun disableMaps() {
        currentMapName = null
    }

    private fun disableModes() {
        inTheBridge = false
    }
}