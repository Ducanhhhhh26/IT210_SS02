package book.springwebmvc_jstl.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class MyWebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
            return null; // Không dùng root config trong bài này
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { WebConfig.class }; // Chỉ định file cấu hình WebConfig
    }

    @Override
    protected String[] getServletMappings() {
        // Đã sửa: Bắt toàn bộ URL
        return new String[] { "/" };
    }
}
