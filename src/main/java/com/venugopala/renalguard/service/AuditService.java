package com.venugopala.renalguard.service;

import com.venugopala.renalguard.domain.AuditEvent;
import com.venugopala.renalguard.repository.AuditEventRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {
    private final AuditEventRepository events;
    public AuditService(AuditEventRepository events) { this.events = events; }
    @Transactional
    public void record(String actor, String action, String target, String details) {
        events.save(new AuditEvent(actor, action, target, details));
    }
    @Transactional(readOnly = true)
    public List<AuditEvent> recentEvents() { return events.findTop100ByOrderByOccurredAtDesc(); }
    @Transactional(readOnly = true)
    public long count() { return events.count(); }
}
