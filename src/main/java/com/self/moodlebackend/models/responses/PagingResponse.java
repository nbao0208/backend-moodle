package com.self.moodlebackend.models.responses;

import java.util.Collection;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PagingResponse<T> {
  Collection<T> content;
  private Integer totalPages;
  private long totalElements;
  private Integer page;
  private Integer size;
  private boolean isEmpty;
}
