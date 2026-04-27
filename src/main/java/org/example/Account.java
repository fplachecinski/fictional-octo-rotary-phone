package org.example;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Account {
    private String id;
    private volatile BigDecimal amount;
    private Lock lock;

    public Account(String id, BigDecimal amount, Lock lock) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Account Id cannot be null or empty");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance should be positive");
        }
        this.id = id;
        this.amount = amount;
        this.lock = new ReentrantLock();
    }

    public void debit(BigDecimal amount) throws InsufficentMoneyOnAccountExecption {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }

        if (this.amount.compareTo(amount) < 0) {
            throw new InsufficentMoneyOnAccountExecption();
        }

        lock.lock();
        try {
            if (this.amount.compareTo(amount) < 0) {
                throw new InsufficentMoneyOnAccountExecption();
            }
            this.amount = amount.subtract(amount);
        } finally {
            lock.unlock();
        }
    }

    public void credit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }

        lock.lock();
        try {
            this.amount = amount.add(amount);
        } finally {
            lock.unlock();
        }
    }

    public BigDecimal getAmount() {
        lock.lock();
        try {
            return amount;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(id, account.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
