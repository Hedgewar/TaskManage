package com.TaskManage.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.TaskManage.Entity.Board;
import com.TaskManage.Entity.BoardCard;
import com.TaskManage.Entity.BoardColumn;
import com.TaskManage.Service.BoardService;




@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
    @Autowired
    private BoardService boardService;

    @PostMapping("/create")
    public ResponseEntity<Board>createBoard(@RequestBody Board board){
        return ResponseEntity.ok(boardService.createBoard(board));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Board>> getBoard(@PathVariable Long id){
        return ResponseEntity.ok(boardService.getByBoardId(id));
    }
    @GetMapping("/{id}/column")
    public ResponseEntity<List<BoardColumn>>getBoardColumn(@PathVariable Long id){
        return ResponseEntity.ok(boardService.getColumns(id));
    }
    @PostMapping("/{id}/column")
    public ResponseEntity<Board> addColumn(@PathVariable Long id,@RequestBody BoardColumn column){
        return ResponseEntity.ok(boardService.createBoard(column.getBoard()));
    }
    @PostMapping("/{id}/card")
    public ResponseEntity<BoardCard>addCard(@PathVariable Long boardId,@PathVariable Long columnId,@PathVariable Long issueId){
        return ResponseEntity.ok(boardService.addIssueToBoard(boardId,columnId,issueId));
    }
    @PostMapping("/{id}/cards/{cardId}/move")
    public ResponseEntity<String>moveCard(@PathVariable Long boardId,@PathVariable Long columnId,@PathVariable Long cardId,@PathVariable int position,@PathVariable String performBy){
        boardService.moveCards(boardId,columnId,cardId,position,performBy);
        return ResponseEntity.ok("Card moved successfully");
    }
    @PostMapping("/sprints/{sprintId}/start")
    public ResponseEntity<String>startSprint(@PathVariable Long sprintId){
        boardService.startSprint(sprintId);
        return ResponseEntity.ok("Sprint started successfully");
    }
    @PostMapping("/sprints/{sprintId}/complete")
    public ResponseEntity<String>completeSprint(@PathVariable Long sprintId){
        boardService.completeSprint(sprintId);
        return ResponseEntity.ok("Sprint completed successfully");
    }
}

