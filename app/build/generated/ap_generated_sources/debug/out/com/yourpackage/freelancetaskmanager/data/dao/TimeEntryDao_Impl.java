package com.yourpackage.freelancetaskmanager.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class TimeEntryDao_Impl implements TimeEntryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TimeEntry> __insertionAdapterOfTimeEntry;

  private final EntityDeletionOrUpdateAdapter<TimeEntry> __deletionAdapterOfTimeEntry;

  private final EntityDeletionOrUpdateAdapter<TimeEntry> __updateAdapterOfTimeEntry;

  public TimeEntryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTimeEntry = new EntityInsertionAdapter<TimeEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `time_entries` (`id`,`firestoreId`,`projectId`,`taskId`,`startTime`,`endTime`,`duration`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TimeEntry entity) {
        statement.bindLong(1, entity.id);
        if (entity.firestoreId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.firestoreId);
        }
        statement.bindLong(3, entity.projectId);
        if (entity.taskId == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.taskId);
        }
        statement.bindLong(5, entity.startTime);
        statement.bindLong(6, entity.endTime);
        statement.bindLong(7, entity.duration);
      }
    };
    this.__deletionAdapterOfTimeEntry = new EntityDeletionOrUpdateAdapter<TimeEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `time_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TimeEntry entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfTimeEntry = new EntityDeletionOrUpdateAdapter<TimeEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `time_entries` SET `id` = ?,`firestoreId` = ?,`projectId` = ?,`taskId` = ?,`startTime` = ?,`endTime` = ?,`duration` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final TimeEntry entity) {
        statement.bindLong(1, entity.id);
        if (entity.firestoreId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.firestoreId);
        }
        statement.bindLong(3, entity.projectId);
        if (entity.taskId == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.taskId);
        }
        statement.bindLong(5, entity.startTime);
        statement.bindLong(6, entity.endTime);
        statement.bindLong(7, entity.duration);
        statement.bindLong(8, entity.id);
      }
    };
  }

  @Override
  public long insert(final TimeEntry timeEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfTimeEntry.insertAndReturnId(timeEntry);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final TimeEntry timeEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfTimeEntry.handle(timeEntry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final TimeEntry timeEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfTimeEntry.handle(timeEntry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<TimeEntry>> getTimeEntriesForProject(final int projectId) {
    final String _sql = "SELECT * FROM time_entries WHERE projectId = ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, projectId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"time_entries"}, false, new Callable<List<TimeEntry>>() {
      @Override
      @Nullable
      public List<TimeEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFirestoreId = CursorUtil.getColumnIndexOrThrow(_cursor, "firestoreId");
          final int _cursorIndexOfProjectId = CursorUtil.getColumnIndexOrThrow(_cursor, "projectId");
          final int _cursorIndexOfTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "taskId");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final List<TimeEntry> _result = new ArrayList<TimeEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TimeEntry _item;
            _item = new TimeEntry();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfFirestoreId)) {
              _item.firestoreId = null;
            } else {
              _item.firestoreId = _cursor.getString(_cursorIndexOfFirestoreId);
            }
            _item.projectId = _cursor.getInt(_cursorIndexOfProjectId);
            if (_cursor.isNull(_cursorIndexOfTaskId)) {
              _item.taskId = null;
            } else {
              _item.taskId = _cursor.getInt(_cursorIndexOfTaskId);
            }
            _item.startTime = _cursor.getLong(_cursorIndexOfStartTime);
            _item.endTime = _cursor.getLong(_cursorIndexOfEndTime);
            _item.duration = _cursor.getLong(_cursorIndexOfDuration);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<TimeEntry>> getTimeEntriesForTask(final int taskId) {
    final String _sql = "SELECT * FROM time_entries WHERE taskId = ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, taskId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"time_entries"}, false, new Callable<List<TimeEntry>>() {
      @Override
      @Nullable
      public List<TimeEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFirestoreId = CursorUtil.getColumnIndexOrThrow(_cursor, "firestoreId");
          final int _cursorIndexOfProjectId = CursorUtil.getColumnIndexOrThrow(_cursor, "projectId");
          final int _cursorIndexOfTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "taskId");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final List<TimeEntry> _result = new ArrayList<TimeEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TimeEntry _item;
            _item = new TimeEntry();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfFirestoreId)) {
              _item.firestoreId = null;
            } else {
              _item.firestoreId = _cursor.getString(_cursorIndexOfFirestoreId);
            }
            _item.projectId = _cursor.getInt(_cursorIndexOfProjectId);
            if (_cursor.isNull(_cursorIndexOfTaskId)) {
              _item.taskId = null;
            } else {
              _item.taskId = _cursor.getInt(_cursorIndexOfTaskId);
            }
            _item.startTime = _cursor.getLong(_cursorIndexOfStartTime);
            _item.endTime = _cursor.getLong(_cursorIndexOfEndTime);
            _item.duration = _cursor.getLong(_cursorIndexOfDuration);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
