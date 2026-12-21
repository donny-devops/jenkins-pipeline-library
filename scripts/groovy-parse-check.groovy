/*
 * Parse-only syntax check for every Groovy source in the library.
 *
 * Compiles each file up to Phases.CONVERSION (parse + AST build) so real
 * syntax errors fail CI, without needing Jenkins/CPS jars on the classpath.
 *
 * Usage: java -cp groovy-2.4.21.jar groovy.ui.GroovyMain scripts/groovy-parse-check.groovy <files...>
 */
import org.codehaus.groovy.control.CompilationFailedException
import org.codehaus.groovy.control.CompilationUnit
import org.codehaus.groovy.control.Phases

int failures = 0
args.each { String path ->
    def unit = new CompilationUnit()
    unit.addSource(new File(path))
    try {
        unit.compile(Phases.CONVERSION)
        println "  [OK] ${path}"
    } catch (CompilationFailedException e) {
        failures++
        System.err.println("  [FAIL] ${path}\n${e.message}")
    }
}

if (failures > 0) {
    System.err.println("${failures} of ${args.length} Groovy file(s) failed to parse")
    System.exit(1)
}
println "Parsed ${args.length} Groovy file(s) successfully"
