package com.board.api.entities;

import java.time.OffsetDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@Entity
// 변경된 컬럼만 UPDATE합니다. 전체 컬럼 UPDATE 시 글 수정이 동시에 증가한 조회수(view_count)를 이전 값으로 덮어쓸 수 있습니다.
@DynamicUpdate
@Table(name = "app_board")
@ToString
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class AppBoard {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String boardTypeCode;
  private String title;
  private String content;
  private String writerId;
  @Builder.Default
  private Integer viewCount = 0;
  @Builder.Default
  private boolean isDeleted = false;

  // --- 계층형 답글 관련 필드 추가 ---
  private Long groupId;
  @Builder.Default
  private Integer groupSeq = 0;
  @Builder.Default
  private Integer groupDepth = 0;
  // ----------------------------------

  @CreationTimestamp
  @Column(updatable = false)
  private OffsetDateTime createdAt;
  @UpdateTimestamp
  private OffsetDateTime updatedAt;

  public void update(String title, String content) {
    this.title = title;
    this.content = content;
  }

}
