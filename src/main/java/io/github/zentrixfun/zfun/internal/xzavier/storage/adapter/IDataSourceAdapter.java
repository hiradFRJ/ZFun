package io.github.zentrixfun.zfun.internal.xzavier.storage.adapter;

import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataType;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.RecordKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.RecordSet;
import java.util.List;

public interface IDataSourceAdapter<T> {
    /**
     * Current database schema version. Update this when the database structure changes.
     */
    int DATABASE_VERSION = 2;

    void prepare(T config);

    void initStorage(DataType type);

    void shutdown();

    void setData(RecordKey key, RecordSet item);

    default List<RecordSet> getData(RecordKey key) {
        return getData(key, false);
    }

    List<RecordSet> getData(RecordKey key, boolean distinct);

    void deleteData(RecordKey key);

    void patch();
}
