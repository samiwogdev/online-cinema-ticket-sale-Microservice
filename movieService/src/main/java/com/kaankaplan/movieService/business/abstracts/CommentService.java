package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.Comment;
import com.samiwogdev.movieService.entity.dto.CommentRequestDto;
import com.samiwogdev.movieService.entity.dto.DeleteCommentRequestDto;

import java.util.List;

public interface CommentService {

    List<Comment> getCommentsByMovieId(int movieId, int pageNo, int pageSize);

    void deleteComment(DeleteCommentRequestDto deleteCommentRequestDto);

    Comment addComment(CommentRequestDto commentRequestDto);

    int getNumberOfCommentsByMovieId(int movieId);
}
