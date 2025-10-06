package com.mycompany.irr00_group_project.observer;

import java.util.Set;

public class PushPullAdapter implements GeneratorObserver<Set<String>> {

    private final GeneratorListener listener;
    private final boolean pull;

    public PushPullAdapter(GeneratorListener listener, boolean pull) {
        this.listener = listener;
        this.pull = pull;
    }

    @Override
    public void objectGenerated(Generator<Set<String>> generator) {
        if (pull) {
            Set<String> data = generator.getObject();
            listener.combinationGenerated(data);
        } else {
            listener.combinationGenerated(null);
        }
    }
}
