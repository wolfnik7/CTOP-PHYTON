package ETL.service.extractor.transformer;

import ETL.model.Post;
import ETL.util.LoggingUtils;
import ETL.util.DateUtil;
import java.time.LocalDateTime;
import java.util.List;

public class DataTransformer {


    public List<Post> transformData(List<Post> posts) {
        LoggingUtils.logInfo("🔄 Iniciando transformación de " + posts.size() + " posts");

        LocalDateTime extractionTime = DateUtil.now();

        posts.forEach(this::transformPost);
        posts.forEach(post -> post.setExtractionDate(extractionTime));

        LoggingUtils.logSuccess("Transformación completada para " + posts.size() + " posts");
        return posts;
    }


    private void transformPost(Post post) {

        post.setTitleUpper(
                post.getTitle() != null ? post.getTitle().toUpperCase() : ""
        );


        String body = post.getBody() != null ? post.getBody() : "";
        post.setBodyTruncated(
                TransformationRules.truncateText(body, TransformationRules.MAX_BODY_LENGTH)
        );


        post.setLongPost(
                TransformationRules.isLongPost(body.length())
        );


        TransformationRules.Category category =
                TransformationRules.determineCategory(post.getUserId());
        post.setCategory(category.getValue());
    }
}