package org.mantra.domain.data;

import java.util.UUID;
import java.util.concurrent.Future;

public interface PreferenceStore {
    Future<StoreResult<String>> read(PreferenceKey key);
    Future<StoreResult<CommandReceipt>> set(PreferenceKey key, String value, UUID id, long expected);
}
