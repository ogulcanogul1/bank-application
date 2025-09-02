package com.oglcn.bank.valueobject;

public enum TransactionStatus {
    PENDING,          // İşlem başlatıldı
    SUCCESS,          // Para çekildi, işlem tamamlandı
    FAILED,           // İşlem başarısız
    REVERSE_PENDING,  // İade talebi başlatıldı, para henüz gelmedi
    REVERSED,          // Para geri ödendi, işlem tamamlandı
    REVERSE_FAILED
}
