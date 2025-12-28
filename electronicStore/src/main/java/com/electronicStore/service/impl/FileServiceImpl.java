package com.electronicStore.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.electronicStore.exceptions.BadApiRequestException;
import com.electronicStore.services.FileService;

@Service
public class FileServiceImpl implements FileService {

	@Override
	public String uploadImage(MultipartFile file, String path) throws IOException {
		@Nullable
		String originalFilename = file.getOriginalFilename();
		String fileName = UUID.randomUUID().toString();
		String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
		String fileNameWithExtension=fileName+extension;
		String fullPathWithFileName=path+fileNameWithExtension;
		
		if(extension.equals(".png")||extension.equals(".jpg")||extension.equals(".jpeg")) {
			
			//file save 
			File folder=new File(path);
			if(!folder.exists()) {
				//create folder
				folder.mkdirs();
			}
			
			Files.copy(file.getInputStream(), Paths.get(fullPathWithFileName));
			
			return fileNameWithExtension;
			
		}else {
			throw new BadApiRequestException("File With this Extension not Allowed ..!");
		}
		
		
	}

	@Override
	public InputStream getResource(String path, String name) throws IOException {
		String fullPath=path+File.separator+name;
		InputStream inputStream= new FileInputStream(fullPath);
		return inputStream;
	}

}
