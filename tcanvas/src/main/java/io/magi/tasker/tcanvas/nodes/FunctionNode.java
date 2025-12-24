package io.magi.tasker.tcanvas.nodes;

import javax.script.*;
import java.nio.file.*;
import java.util.*;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;
import org.graalvm.polyglot.*;

public class FunctionNode extends BaseNode {
    private String script;
    private String scriptPath;

    public FunctionNode() {
        super("Function Node");
    }

    public void setScript(String script) {
        this.script = script;
    }

    public void setScriptPath(String path) {
        this.scriptPath = path;
    }

    @Override
    public void execute() {
        outputs = new HashMap<>();
        String actualScript = script;

        try {
            if ((actualScript == null || actualScript.isEmpty()) && scriptPath != null) {
                actualScript = Files.readString(Paths.get(scriptPath));
            }

            if (actualScript == null || actualScript.isEmpty()) {
                outputs.put("error", "No script or scriptPath provided.");
                return;
            }

            if (isRunningOnGraalVM()) {
                runWithGraalVM(actualScript);
            } else {
                runWithNashorn(actualScript);
            }

        } catch (Exception e) {
            outputs.put("error", "Script execution error: " + e.getMessage());
        }
    }

    private void runWithGraalVM(String script) {
        try (Context context = Context.newBuilder("js")
                .allowAllAccess(true)
                .build()) {
            context.getBindings("js").putMember("input", inputs);
            Value result = context.eval("js", script);
            outputs.put("result", result != null ? result.as(Object.class) : null);
        }
    }

    private void runWithNashorn(String script) throws ScriptException {
        ScriptEngine engine = new ScriptEngineManager().getEngineByName("nashorn");
        engine.put("input", inputs);
        Object result = engine.eval(script);
        outputs.put("result", result);
    }

    private boolean isRunningOnGraalVM() {
        String vmName = System.getProperty("java.vm.name");
        return vmName != null && vmName.toLowerCase().contains("graal");
    }
}
