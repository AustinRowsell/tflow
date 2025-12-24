package com.floweditor.editor.api;

import java.util.Map;

public interface BranchingNode extends ExecutableNode {
    Map<String, Object> executeWithBranches(Object input);
}
