package com.middleware.shramik.entity.worker;

import com.middleware.shramik.entity.BaseEntity;
import com.middleware.shramik.entity.RequestStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bulk_worker_request_responses")
@Data
public class BulkWorkerRequestResponse extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bulk_request_id", nullable = false)
    private BulkWorkerRequest bulkRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id")
    private WorkerProfile worker;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;
}
