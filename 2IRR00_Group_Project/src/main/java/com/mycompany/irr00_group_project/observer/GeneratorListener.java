package com.mycompany.irr00_group_project.observer;

import java.util.EventListener;
import java.util.Set;

/**
 * Interface with events that can be triggered by a chore filter.
 */
public interface GeneratorListener extends EventListener {

    /**
     * Reports a generated list.
     * @param list the new generated list.
     */
    void combinationGenerated(Set<String> list);
}
