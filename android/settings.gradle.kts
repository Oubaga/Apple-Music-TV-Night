pluginManagement {
    // 国内本地编译默认先走阿里云镜像（Google Maven 直连不通）；
    // CI 上设 MAVEN_MIRRORS=off，改走官方仓库，避免镜像解析不到插件。
    val mirrors = System.getenv("MAVEN_MIRRORS") != "off"
    repositories {
        if (mirrors) {
            maven("https://maven.aliyun.com/repository/google")
            maven("https://maven.aliyun.com/repository/central")
            maven("https://maven.aliyun.com/repository/gradle-plugin")
        }
        maven("https://repo1.maven.org/maven2")
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    val mirrors = System.getenv("MAVEN_MIRRORS") != "off"
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        if (mirrors) {
            maven("https://maven.aliyun.com/repository/google")
            maven("https://maven.aliyun.com/repository/central")
        }
        maven("https://repo1.maven.org/maven2")
        google()
        mavenCentral()
    }
}
rootProject.name = "AppleMusicTV"
include(":app")
