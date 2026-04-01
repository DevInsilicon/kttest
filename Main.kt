// kttest — CubeProject (Kotlin)
import dev.insilicon.cStudioPlugin.CubeProjects.CubeManagerAPI
import org.bukkit.event.player.PlayerJoinEvent

object Main {
    @JvmStatic
    fun main(CubeManager: CubeManagerAPI) {
        CubeManager.getLogger().info("kttest loaded!")

        // Register an event listener
        // CubeManager.on(PlayerJoinEvent::class.java) { event ->
        //     event.player.sendMessage("Welcome!")
        // }

        // Register a command
        // CubeManager.command("hello", null, null) { sender, args ->
        //     sender.sendMessage("Hello from kttest!")
        // }
    }

    @JvmStatic
    fun onDisable(CubeManager: CubeManagerAPI) {
        CubeManager.getLogger().info("kttest disabled!")
    }
}