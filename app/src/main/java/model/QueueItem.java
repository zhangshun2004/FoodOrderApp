package com.example.foodorder.model;

import java.io.Serializable;
import java.util.Date;

public class QueueItem implements Serializable {
    private long id;
    private long merchantId;
    private long userId;
    private String queueNumber;  // 排队号，如 A001
    private int peopleCount;     // 人数
    private String status;       // 等待中、已叫号、已过号、已就餐
    private Date createTime;
    private Date callTime;       // 叫号时间
    private int estimatedWaitTime; // 预计等待时间（分钟）

    public QueueItem() {}

    public QueueItem(long id, long merchantId, long userId, String queueNumber,
                     int peopleCount, String status, Date createTime,
                     Date callTime, int estimatedWaitTime) {
        this.id = id;
        this.merchantId = merchantId;
        this.userId = userId;
        this.queueNumber = queueNumber;
        this.peopleCount = peopleCount;
        this.status = status;
        this.createTime = createTime;
        this.callTime = callTime;
        this.estimatedWaitTime = estimatedWaitTime;
    }

    // Getter 和 Setter
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getMerchantId() { return merchantId; }
    public void setMerchantId(long merchantId) { this.merchantId = merchantId; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getQueueNumber() { return queueNumber; }
    public void setQueueNumber(String queueNumber) { this.queueNumber = queueNumber; }

    public int getPeopleCount() { return peopleCount; }
    public void setPeopleCount(int peopleCount) { this.peopleCount = peopleCount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getCallTime() { return callTime; }
    public void setCallTime(Date callTime) { this.callTime = callTime; }

    public int getEstimatedWaitTime() { return estimatedWaitTime; }
    public void setEstimatedWaitTime(int estimatedWaitTime) { this.estimatedWaitTime = estimatedWaitTime; }
}