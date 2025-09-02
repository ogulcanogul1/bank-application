package com.oglcn.bank.kafka;

public class KafkaTopics {
    public static final String TRANSACTION_CREATED_EVENT = "transaction-created-event-topic";
    public static final String TRANSACTION_REVERSED_EVENT = "transaction-reversed-event-topic";

    public static final String ACCOUNT_TRANSACTION_FAILED_EVENT = "account-transaction-failed-event-topic";
    public static final String ACCOUNT_TRANSACTION_SUCCESS_EVENT = "account-transaction-success-event-topic";

    public static final String ACCOUNT_TRANSACTION_REVERSED_SUCCESS_EVENT = "account-transaction-reversed-success-event";

}
