package com.TaskManage.Service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.TaskManage.Repository.AttachmentRepository;
import com.TaskManage.Entity.Attachment;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;
import com.TaskManage.Storage.StorageService;


@Service
public class AttachmentService {
@Autowired
    private AttachmentRepository attachRepo;

    @Autowired
    private StorageService storage;
    @Transactional
    public Attachment upload(String issueId,MultipartFile file,String uploadBy){
        String cloudURL=storage.store(file,"issues/"+issueId);
        Attachment attach=new Attachment();
        attach.setFileName(file.getOriginalFilename());
        attach.setContentType(file.getContentType());
        attach.setSizeBytes(file.getSize());
        attach.setStoragePath(cloudURL);
        attach.setUploadedBy(uploadBy);
        return attachRepo.save(attach);
    }
public String download(Long id){
    throw new UnsupportedOperationException("User Cloudinary URL diretly for downloading files.");
}

}
