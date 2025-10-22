package com.example.springboot.Controller;

import cn.hutool.core.io.FileUtil;
import com.example.springboot.Common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@RequestMapping("/file")
public class FileController
{
    @PostMapping("/upload")
    public Result uploading(MultipartFile file)
    {
        String originalfilename=file.getOriginalFilename();//文件的原始名称
        String mainname=FileUtil.mainName(originalfilename);
        FileUtil.extName("文件的后缀");
        return Result.success("");//返回文件的链接 提供的地址
    }

    @GetMapping("/download{filename}")

        public void download(@PathVariable String filename, HttpServletResponse response) throws IOException
        {
            ServletOutputStream out = response.getOutputStream();
            out.write(new byte[1024]);
        }
    }

}
