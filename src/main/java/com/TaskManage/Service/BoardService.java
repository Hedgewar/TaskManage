package com.TaskManage.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.TaskManage.Entity.Board;
import com.TaskManage.Entity.BoardCard;
import com.TaskManage.Entity.BoardColumn;
import com.TaskManage.Entity.Issue;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Repository.BoardCardRepository;
import com.TaskManage.Repository.BoardColumnRepository;
import com.TaskManage.Repository.BoardRepository;
import com.TaskManage.Repository.IssueRepository;



@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepo;

    @Autowired
    private BoardColumnRepository columnRepo;

    @Autowired
    private BoardCardRepository cardRepo;

    @Autowired
    private IssueRepository issueRepo;

    @SuppressWarnings("null")
    public Board createBoard(Board br) {
        return boardRepo.save(br);
    }
    @SuppressWarnings("null")
    public Optional<Board> getByBoardId(Long id){
        return boardRepo.findById(id);
    }
    public List<BoardColumn>getColumns(Long boardId){
        return columnRepo.findByBoardIdOrderByPosition(boardId);
    }
    public List<BoardCard>getCardsForColumn(Long boardId,Long columnId){
        return cardRepo.findByBoardIdAndColumn_IdOrderByPosition(boardId,columnId);
    }
    @Transactional
    public BoardCard addIssueToBoard(Long boardId,Long columnId,Long issueId){
        @SuppressWarnings("null")
        Issue issue = issueRepo.findById(issueId).orElseThrow(() -> new RuntimeException("Issue not found"));

        cardRepo.findByIssueId(issueId).ifPresent(cardRepo::delete);
        @SuppressWarnings("null")
        BoardColumn column= columnRepo.findById(columnId).orElseThrow(()->new RuntimeException("Column not found"));

        if(column.getWipLimit() > 0){
            long count = cardRepo.countByBoardIdAndColumn_Id(boardId,columnId);
            if(count >= column.getWipLimit()){
                throw new RuntimeException("WIP limit reached for column:"+column.getName());
            }
        }
        List<BoardCard> existing = cardRepo.findByBoardIdAndColumn_IdOrderByPosition(boardId,columnId);
        int position = existing.size();
        BoardCard card= new BoardCard();
        card.setBoardId(boardId);
        card.setColumn(column);
        card.setIssueId(issueId);
        card.setPosition(position);
        card=cardRepo.save(card);

        if(column.getStatusKey() !=null){
            issue.setIssueStatus(column.getStatusKey());
            issueRepo.save(issue);
        }
        return card;
    }

    @SuppressWarnings("null")
    @Transactional
    public void moveCards(Long boardId, Long columnId, Long CardId, int position, String performedBy){
        @SuppressWarnings("null")
        BoardCard movedCard = cardRepo.findById(CardId).orElseThrow(()->new RuntimeException("Card not found"));
        BoardColumn fromColumn=movedCard.getColumn();
        @SuppressWarnings("null")
        BoardColumn toColumn= columnRepo.findById(columnId).orElseThrow(()->new RuntimeException("Column not found"));
        if(toColumn.getWipLimit()>0){
            long count = cardRepo.countByBoardIdAndColumn_Id(boardId,columnId);
            if(!Objects.equals(fromColumn.getId(),toColumn.getId()) && count >= toColumn.getWipLimit()){
                throw new RuntimeException("WIP limit reached for column:"+toColumn.getName());
            }
        }
        List<BoardCard>toCards=cardRepo.findByBoardIdAndColumn_IdOrderByPosition(boardId,fromColumn.getId());
        for(BoardCard c : toCards){
            if(c.getPosition()>movedCard.getPosition()){
                c.setPosition(c.getPosition()+1);
                cardRepo.save(c);
            }
        }
        issueRepo.findById(movedCard.getIssueId()).ifPresent(issue->updateIssueStatus(issue,toColumn.getStatusKey()));
    }

    private void updateIssueStatus(Issue issue, IssueStatus issueStatus){
        if(issueStatus==null){
            return;
        }
        try{
            issue.setIssueStatus(issueStatus);
            issueRepo.save(issue);
        }catch(Exception e){
            throw new RuntimeException("Failed to update issue status:"+e.getMessage());
        }
    }
    @Transactional
    public void startSprint(Long sprintId){}
    @Transactional
    public void completeSprint(Long sprintId){}
}
