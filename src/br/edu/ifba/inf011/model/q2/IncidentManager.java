package br.edu.ifba.inf011.model.q2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public enum IncidentManager {
    INSTANCE;

    private final Map<IncidentSource, Set<IncidentHandler>> dictObservers = new HashMap<>();
    private Boolean isNotifying = Boolean.FALSE;

    public void register(IncidentSource subject, IncidentHandler observer) {
        this.checkSubjectAndObserver(subject, observer);

        if(subject == observer)
            throw new IllegalArgumentException("Subject não pode monitorar a si mesmo");
        
        if (canReach(subject, observer, new HashSet<>()))
            throw new IllegalArgumentException("Dependências circulares não são permitidas");

        this.dictObservers.computeIfAbsent(subject, _ -> new LinkedHashSet<>()).add(observer);
    }

    public void unregister(IncidentSource subject, IncidentHandler observer) {
        checkSubjectAndObserver(subject, observer);
        
        Set<IncidentHandler> observers = this.dictObservers.get(subject);
        if (observers == null)
            return;

        observers.remove(observer);
        if (observers.isEmpty())
            this.dictObservers.remove(subject);
    }

    public void notifyObservers(IncidentSource subject) {
        Objects.requireNonNull(subject, "Subject não pode ser nulo.");
        
        if (this.isNotifying)
            return;

        this.isNotifying = Boolean.TRUE;
        
        try {
            List<Object> order = new ArrayList<>();
            deepFirstSearch(subject, new HashSet<Object>(), order);

            Collections.reverse(order);
            for (Object object : order)
                if (object != subject && object instanceof IncidentHandler) {
                    IncidentHandler observer = (IncidentHandler) object;
                    observer.update();
                }
        } finally {
            this.isNotifying = Boolean.FALSE;
        }
    }

    private void deepFirstSearch(Object current,  Set<Object> visited, List<Object> order) {
        if (visited.contains(current))
            return;
        
        visited.add(current);

        if (current instanceof IncidentSource) {
            Set<IncidentHandler> observers = dictObservers.getOrDefault(current, Collections.emptySet());
            for (IncidentHandler observer : observers) {
                deepFirstSearch(observer, visited, order);
            }
        }

        order.add(current);
    }

    private boolean canReach(Object current,  Object target, Set<Object> visited) {
       
        if (current == target)
            return true;
        
        if (!visited.add(current) || !(current instanceof IncidentSource))
            return false;

        Set<IncidentHandler> observers = dictObservers.getOrDefault(current, Collections.emptySet());
        for (IncidentHandler observer : observers) {
            if (canReach(observer, target, visited))
                return true;
        }

        return false;
    }

    private void checkSubjectAndObserver(IncidentSource subject, IncidentHandler observer) {
        Objects.requireNonNull(subject, "Subject não pode ser nulo.");
        Objects.requireNonNull(observer, "Observer não pode ser nulo.");
    }
}
