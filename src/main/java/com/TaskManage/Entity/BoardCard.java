package com.TaskManage.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="board_card",indexes={@Index(columnList="board_id,column_id,position")})
public class BoardCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    

    private  Long issueId;
    private Long boardId;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="column_id")
    private BoardColumn column;

    private int position;

    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }
    public Long getIssueId() {
        return this.issueId;
    }
    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }
    public Long getBoardId() {
        return this.boardId;
    }
    public void setColumn(BoardColumn column) {
        this.column = column;
    }
    public BoardColumn getColumn() {
        return this.column;
    }
    public void setPosition(int position) {
        this.position = position;
    }
    public int getPosition() {
        return this.position;
    }

}
