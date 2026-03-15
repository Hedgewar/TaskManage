package com.TaskManage.Entity;

import jakarta.persistence.*;
import com.TaskManage.Enum.IssueStatus;

@Entity
@Table(name="board_column",indexes={@Index(columnList="board_id,position")})
public class BoardColumn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="board_id")
    private Board board;

    private String name;
    private IssueStatus statusKey;
    private int position;
    private int wipLimit;

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return this.id;
    }
    public void setBoard(Board board) {
        this.board = board;
    }
    public Board getBoard() {
        return this.board;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void setStatusKey(IssueStatus statusKey) {
        this.statusKey = statusKey;
    }
    public IssueStatus getStatusKey() {
        return this.statusKey;
    }
    public void setPosition(int position) {
        this.position = position;
    }
    public int getPosition() {
        return this.position;
    }
    public void setWipLimit(int wipLimit) {
        this.wipLimit = wipLimit;
    }
    public int getWipLimit() {
        return this.wipLimit;
    }
    
}
