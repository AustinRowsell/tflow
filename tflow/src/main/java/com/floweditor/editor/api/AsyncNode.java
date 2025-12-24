package com.floweditor.editor.api;

import java.util.concurrent.CompletableFuture;

public interface AsyncNode extends ExecutableNode {
    CompletableFuture<Object> executeAsync(Object input);
}
