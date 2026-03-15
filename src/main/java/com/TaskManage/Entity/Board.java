package com.TaskManage.Entity;

import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;


import com.TaskManage.Enum.BoardType;

@Entity
@Table(name="boards")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String boardName;
    private String projectKey;

    @Enumerated(EnumType.STRING)
    private BoardType boardType;

    @Builder.Default
    private LocalDateTime createdAt=LocalDateTime.now();

    @Builder.Default
    @OneToMany(mappedBy="board")
    @OrderBy("position")
    private List<BoardColumn> columns=new ArrayList<>();

    public void setBoardName(String boardName) {
        this.boardName = boardName;
    }
    public String getBoardName() {
        return this.boardName;
    }
    public void setProjectKey(String projectKey) {
        this.projectKey = projectKey;
    }
    public String getProjectKey() {
        return this.projectKey;
    }
    public void setBoardType(BoardType boardType) {
        this.boardType = boardType;
    }
    public BoardType getBoardType() {
        return this.boardType;
    }
    public void setColumns(List<BoardColumn> columns) {
        this.columns = columns;
    }
    public List<BoardColumn> getColumns() {
        return this.columns;
    }


}
