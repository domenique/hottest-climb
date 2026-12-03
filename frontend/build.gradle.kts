plugins {
    base
}

val npmInstall = tasks.register<Exec>("npmInstall") {
    inputs.files("package.json", "package-lock.json")
    outputs.dir("node_modules")
    commandLine("npm", "ci")
}

val npmBuild = tasks.register<Exec>("npmBuild") {
    dependsOn(npmInstall)
    inputs.files("package.json", "package-lock.json", "index.html", "vite.config.ts", "postcss.config.js", "tsconfig.json")
    inputs.dir("src")
    // VITE_PUBLIC_URL is baked into the bundle, so a different value must rebuild it.
    inputs.property("publicUrl", providers.environmentVariable("VITE_PUBLIC_URL").orElse(""))
    outputs.dir("dist")
    commandLine("npm", "run", "build")
}

configurations.consumable("dist") {
    attributes {
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named("frontend-dist"))
    }
    outgoing.artifact(layout.projectDirectory.dir("dist")) { builtBy(npmBuild) }
}

tasks.assemble { dependsOn(npmBuild) }
tasks.clean { delete("dist") }
