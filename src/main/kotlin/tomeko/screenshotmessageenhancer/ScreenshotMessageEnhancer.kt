package tomeko.screenshotmessageenhancer

//? if ornithe {
//import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
import net.fabricmc.api.ClientModInitializer
//?}
import tomeko.screenshotmessageenhancer.commands.*
import tomeko.screenshotmessageenhancer.config.*
import tomeko.screenshotmessageenhancer.utils.*

class ScreenshotMessageEnhancer
//? if ornithe {
//: ModInitializer
//?} elif fabric {
    : ClientModInitializer
//?}
{
    override
    fun
    //? if fabric {
            onInitializeClient(
        //?} else {
        //init(
        //?}
    ) {

        ScreenshotMessageEnhancerCommand.register()
        SMEScreenshotCopyCommand.register()
        SMEScreenshotDeleteCommand.register()
        //? if 1.8.9 {
        /*SMEScreenshotOpenCommand.register()
        SMEScreenshotOpenFolderCommand.register()
        *///?}
        SMEScreenshotUploadCommand.register()

        ScreenshotMessageEnhancerConfig.register()

        Debug.forceLog("${Constants.MOD_VERSION} Initialized!")
    }
}