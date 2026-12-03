tasks.register("dist") {
    group = "distribution"
    description = "Builds the runnable jar with the frontend bundled in."
    dependsOn(":backend:buildFatJar")
}

// Not named `run`: `./gradlew run` would then also start `:backend:run` on the same port.
tasks.register("runApp") {
    group = "application"
    description = "Runs the fat jar, serving frontend and API on :8080."
    dependsOn(":backend:runFatJar")
}
