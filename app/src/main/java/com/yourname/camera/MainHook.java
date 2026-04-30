// This is the core logic for Android 14
public class MainHook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        // Only target Chrome
        if (!lpparam.packageName.equals("com.android.chrome")) return;

        XposedHelpers.findAndHookMethod(
            "android.hardware.camera2.CameraManager", 
            lpparam.classLoader, 
            "openCamera", 
            String.class, 
            "android.hardware.camera2.CameraDevice.StateCallback", 
            android.os.Handler.class, 
            new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    String cameraId = (String) param.args[0];
                    
                    // If Chrome asks for Camera 1 (Front), tell it to use Camera 0 (Back Color)
                    // This avoids Camera 2 (Oukitel Night Vision/Black & White)
                    if (cameraId.equals("1")) {
                        param.args[0] = "0"; 
                    }
                }
            }
        );
    }
          }
