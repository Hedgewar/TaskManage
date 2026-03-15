package com.TaskManage.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import com.TaskManage.Service.AttachmentService;
import com.TaskManage.Entity.Attachment;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/attachments")

public class AttachmentController {
    @Autowired
    private AttachmentService attachmentService;

    @PostMapping(consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Attachment> upload(
            @PathVariable String issueId,
            @RequestParam("file") MultipartFile file,
            @RequestHeader(value="X-User-Email,required=false") String email) {
                String author = (email == null || email.isEmpty())? "system@gmail.com" : email;
        Attachment attach = attachmentService.upload(issueId, file, author);
        return ResponseEntity.ok(attach);
    }
    @GetMapping("/{attachmentId}/download")
    public ResponseEntity<byte[]>download(@PathVariable Long issueId,@PathVariable Long attachmentId){
        String attachment =attachmentService.download(attachmentId);
        return ResponseEntity.status(302).header(HttpHeaders.LOCATION,attachment).build();
    }

}