plugins {
    id("dev.prism")
}

group = "com.leclowndu93150"
version = "1.0.0"

prism {
    metadata {
        modId = "fabrictabs"
        name = "Fabric Tabs"
        description = "Brings Fabric API's paginated creative tabs UI to Forge and NeoForge."
        license = "MIT"
        author("Leclowndu93150")
    }

    version("1.18.2") {
        forge {
            loaderVersion = "40.2.0"
            loaderVersionRange = "[40,)"
        }
    }

    version("1.19.2") {
        forge {
            loaderVersion = "43.3.0"
            loaderVersionRange = "[43,)"
        }
    }

    version("1.20.1") {
        forge {
            loaderVersion = "47.4.18"
            loaderVersionRange = "[47,)"
        }
    }

    version("1.21.1") {
        neoforge {
            loaderVersion = "21.1.222"
            loaderVersionRange = "[4,)"
        }
    }

    version("26.1.2") {
        neoforge {
            loaderVersion = "26.1.2.30-beta"
            loaderVersionRange = "[26,)"
        }
    }

    publishing {
        changelogFile = "CHANGELOG.md"
        type = STABLE

        curseforge {
            accessToken = providers.environmentVariable("CURSEFORGE_TOKEN")
            projectId = ""
        }

        modrinth {
            accessToken = providers.environmentVariable("MODRINTH_TOKEN")
            projectId = ""
        }

        github {
            repository = "Leclowndu93150/fabrictabs"
        }
    }
}
