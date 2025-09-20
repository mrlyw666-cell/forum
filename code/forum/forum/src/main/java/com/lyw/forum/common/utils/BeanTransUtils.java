package com.lyw.forum.common.utils;


import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.common.exception.ApplicationException;
import com.lyw.forum.pojo.dataobject.Article;
import com.lyw.forum.pojo.dataobject.Board;
import com.lyw.forum.pojo.dataobject.User;
import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.request.ArticleUpdateRequest;
import com.lyw.forum.pojo.request.UserRegisterRequest;
import com.lyw.forum.pojo.response.AppResult;
import com.lyw.forum.pojo.response.ArticleSelectResponse;
import com.lyw.forum.pojo.response.BoardSelectResponse;
import com.lyw.forum.pojo.response.UserSelectResponse;
import org.springframework.beans.BeanUtils;

import java.util.List;

public class BeanTransUtils {

    public static User transUser(UserRegisterRequest userRegisterRequest) {
        if (userRegisterRequest == null){
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        User user = new User();
        BeanUtils.copyProperties(userRegisterRequest, user);
        return user;
    }

    public static UserSelectResponse transUser(User user) {
        if (user == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        UserSelectResponse userSelectResponse = new UserSelectResponse();
        BeanUtils.copyProperties(user, userSelectResponse);

        return userSelectResponse;
    }

    public static List<BoardSelectResponse> transBoard(List<Board> boards) {
        if (boards == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        return boards.stream().map(board -> {
            BoardSelectResponse boardSelectResponse = new BoardSelectResponse();
            BeanUtils.copyProperties(board, boardSelectResponse);
            return boardSelectResponse;
        }).toList();

    }

    public static Article transArticleCreateRequest(ArticleCreateRequest articleCreateRequest) {
        if (articleCreateRequest == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        Article article = new Article();
        BeanUtils.copyProperties(articleCreateRequest, article);

        return article;
    }

    public static BoardSelectResponse transToBoardSelectResponse(Board board) {
        if (board == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        BoardSelectResponse boardSelectResponse = new BoardSelectResponse();
        BeanUtils.copyProperties(board, boardSelectResponse);

        return boardSelectResponse;
    }

    public static List<ArticleSelectResponse> transArticle(List<Article> articles) {
        if (articles == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        return articles.stream().map(article -> {
            ArticleSelectResponse articleSelectResponse = new ArticleSelectResponse();
            BeanUtils.copyProperties(article, articleSelectResponse);
            return articleSelectResponse;
        }).toList();
    }

    public static ArticleSelectResponse transArticle(Article articles) {
        if (articles == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        ArticleSelectResponse articleSelectResponse = new ArticleSelectResponse();
        BeanUtils.copyProperties(articles, articleSelectResponse);

        return articleSelectResponse;
    }

    public static Article transArticleUpdateRequest(ArticleUpdateRequest articleUpdateRequest) {
        if (articleUpdateRequest == null) {
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        Article article = new Article();
        BeanUtils.copyProperties(articleUpdateRequest, article);

        return article;
    }
}
