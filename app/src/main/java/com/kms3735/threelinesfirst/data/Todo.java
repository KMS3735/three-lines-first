package com.kms3735.threelinesfirst.data;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.util.List;

/** 할 일 체크박스 한 줄. 안내문을 지우면 함께 지워진다 */
@Entity(tableName = "todo",
        foreignKeys = @ForeignKey(entity = Notice.class, parentColumns = "id", childColumns = "noticeId",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("noticeId"))
public class Todo {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long noticeId;
    public String content;
    public boolean done;

    /** 할 일이 하나 이상 있고 모두 체크했으면 그 안내문은 "다 했어요". 할 일이 없으면 다 했다고 보지 않는다 */
    public static boolean allDone(int total, int done) {
        return total > 0 && done == total;
    }

    public static boolean allDone(List<Todo> todos) {
        int done = 0;
        for (Todo t : todos) if (t.done) done++;
        return allDone(todos.size(), done);
    }
}
