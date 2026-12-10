pluginManagement {
    repositories {
        // GitHub Actions 跑在海外，阿里云镜像可能 502；CI 里只用官方仓库，本地继续走镜像加速
        if (!System.getenv("GITHUB_ACTIONS").equals("true")) {
            maven("https://maven.aliyun.com/repository/gradle-plugin")
            maven("https://maven.aliyun.com/repository/google")
            maven("https://maven.aliyun.com/repository/public")
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        if (!System.getenv("GITHUB_ACTIONS").equals("true")) {
            maven("https://maven.aliyun.com/repository/google")
            maven("https://maven.aliyun.com/repository/public")
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "LianWenQi"
include(":app")
