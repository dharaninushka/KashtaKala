package com.kashtakala.app.database;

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
import com.kashtakala.app.models.Quote;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class QuoteDao_Impl implements QuoteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Quote> __insertionAdapterOfQuote;

  private final EntityDeletionOrUpdateAdapter<Quote> __deletionAdapterOfQuote;

  public QuoteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQuote = new EntityInsertionAdapter<Quote>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `quotes` (`id`,`customerName`,`furnitureType`,`woodType`,`length`,`width`,`height`,`surfaceArea`,`boardCount`,`materialCost`,`labourCost`,`profitPercent`,`totalCost`,`notes`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Quote entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCustomerName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCustomerName());
        }
        if (entity.getFurnitureType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getFurnitureType());
        }
        if (entity.getWoodType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getWoodType());
        }
        statement.bindDouble(5, entity.getLength());
        statement.bindDouble(6, entity.getWidth());
        statement.bindDouble(7, entity.getHeight());
        statement.bindDouble(8, entity.getSurfaceArea());
        statement.bindLong(9, entity.getBoardCount());
        statement.bindDouble(10, entity.getMaterialCost());
        statement.bindDouble(11, entity.getLabourCost());
        statement.bindDouble(12, entity.getProfitPercent());
        statement.bindDouble(13, entity.getTotalCost());
        if (entity.getNotes() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getNotes());
        }
        statement.bindLong(15, entity.getTimestamp());
      }
    };
    this.__deletionAdapterOfQuote = new EntityDeletionOrUpdateAdapter<Quote>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `quotes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Quote entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public void insertQuote(final Quote quote) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfQuote.insert(quote);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteQuote(final Quote quote) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfQuote.handle(quote);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Quote>> getAllQuotes() {
    final String _sql = "SELECT * FROM quotes ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"quotes"}, false, new Callable<List<Quote>>() {
      @Override
      @Nullable
      public List<Quote> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
          final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
          final int _cursorIndexOfLength = CursorUtil.getColumnIndexOrThrow(_cursor, "length");
          final int _cursorIndexOfWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "width");
          final int _cursorIndexOfHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "height");
          final int _cursorIndexOfSurfaceArea = CursorUtil.getColumnIndexOrThrow(_cursor, "surfaceArea");
          final int _cursorIndexOfBoardCount = CursorUtil.getColumnIndexOrThrow(_cursor, "boardCount");
          final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
          final int _cursorIndexOfLabourCost = CursorUtil.getColumnIndexOrThrow(_cursor, "labourCost");
          final int _cursorIndexOfProfitPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "profitPercent");
          final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<Quote> _result = new ArrayList<Quote>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Quote _item;
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final String _tmpFurnitureType;
            if (_cursor.isNull(_cursorIndexOfFurnitureType)) {
              _tmpFurnitureType = null;
            } else {
              _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
            }
            final String _tmpWoodType;
            if (_cursor.isNull(_cursorIndexOfWoodType)) {
              _tmpWoodType = null;
            } else {
              _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
            }
            final double _tmpLength;
            _tmpLength = _cursor.getDouble(_cursorIndexOfLength);
            final double _tmpWidth;
            _tmpWidth = _cursor.getDouble(_cursorIndexOfWidth);
            final double _tmpHeight;
            _tmpHeight = _cursor.getDouble(_cursorIndexOfHeight);
            final double _tmpSurfaceArea;
            _tmpSurfaceArea = _cursor.getDouble(_cursorIndexOfSurfaceArea);
            final int _tmpBoardCount;
            _tmpBoardCount = _cursor.getInt(_cursorIndexOfBoardCount);
            final double _tmpMaterialCost;
            _tmpMaterialCost = _cursor.getDouble(_cursorIndexOfMaterialCost);
            final double _tmpLabourCost;
            _tmpLabourCost = _cursor.getDouble(_cursorIndexOfLabourCost);
            final double _tmpProfitPercent;
            _tmpProfitPercent = _cursor.getDouble(_cursorIndexOfProfitPercent);
            final double _tmpTotalCost;
            _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new Quote(_tmpCustomerName,_tmpFurnitureType,_tmpWoodType,_tmpLength,_tmpWidth,_tmpHeight,_tmpSurfaceArea,_tmpBoardCount,_tmpMaterialCost,_tmpLabourCost,_tmpProfitPercent,_tmpTotalCost,_tmpNotes,_tmpTimestamp);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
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
  public Quote getQuoteById(final int id) {
    final String _sql = "SELECT * FROM quotes WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
      final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
      final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
      final int _cursorIndexOfLength = CursorUtil.getColumnIndexOrThrow(_cursor, "length");
      final int _cursorIndexOfWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "width");
      final int _cursorIndexOfHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "height");
      final int _cursorIndexOfSurfaceArea = CursorUtil.getColumnIndexOrThrow(_cursor, "surfaceArea");
      final int _cursorIndexOfBoardCount = CursorUtil.getColumnIndexOrThrow(_cursor, "boardCount");
      final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
      final int _cursorIndexOfLabourCost = CursorUtil.getColumnIndexOrThrow(_cursor, "labourCost");
      final int _cursorIndexOfProfitPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "profitPercent");
      final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final Quote _result;
      if (_cursor.moveToFirst()) {
        final String _tmpCustomerName;
        if (_cursor.isNull(_cursorIndexOfCustomerName)) {
          _tmpCustomerName = null;
        } else {
          _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
        }
        final String _tmpFurnitureType;
        if (_cursor.isNull(_cursorIndexOfFurnitureType)) {
          _tmpFurnitureType = null;
        } else {
          _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
        }
        final String _tmpWoodType;
        if (_cursor.isNull(_cursorIndexOfWoodType)) {
          _tmpWoodType = null;
        } else {
          _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
        }
        final double _tmpLength;
        _tmpLength = _cursor.getDouble(_cursorIndexOfLength);
        final double _tmpWidth;
        _tmpWidth = _cursor.getDouble(_cursorIndexOfWidth);
        final double _tmpHeight;
        _tmpHeight = _cursor.getDouble(_cursorIndexOfHeight);
        final double _tmpSurfaceArea;
        _tmpSurfaceArea = _cursor.getDouble(_cursorIndexOfSurfaceArea);
        final int _tmpBoardCount;
        _tmpBoardCount = _cursor.getInt(_cursorIndexOfBoardCount);
        final double _tmpMaterialCost;
        _tmpMaterialCost = _cursor.getDouble(_cursorIndexOfMaterialCost);
        final double _tmpLabourCost;
        _tmpLabourCost = _cursor.getDouble(_cursorIndexOfLabourCost);
        final double _tmpProfitPercent;
        _tmpProfitPercent = _cursor.getDouble(_cursorIndexOfProfitPercent);
        final double _tmpTotalCost;
        _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
        final String _tmpNotes;
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _tmpNotes = null;
        } else {
          _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
        }
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _result = new Quote(_tmpCustomerName,_tmpFurnitureType,_tmpWoodType,_tmpLength,_tmpWidth,_tmpHeight,_tmpSurfaceArea,_tmpBoardCount,_tmpMaterialCost,_tmpLabourCost,_tmpProfitPercent,_tmpTotalCost,_tmpNotes,_tmpTimestamp);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
