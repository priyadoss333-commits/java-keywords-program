class ApplicationConfig {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "My Application";
        version = "2.0";
        maxSessions = 100;
        System.out.println("Configuration Loaded!");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }

    public static void main(String[] args) {
        ApplicationConfig.display();
        System.out.println("Version Supported: "
                + ApplicationConfig.checkVersion("2.0"));
    }
}
