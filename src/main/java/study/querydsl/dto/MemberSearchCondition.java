package study.querydsl.dto;

import lombok.Data;

@Data
public class MemberSearchCondition {
    //회원명, 팀명, 나이(ageGoe, ageLoe)

    private String username;
    private String teamName;
    private Integer ageGoe; //int 말고 Integer쓰는 이유 -> 값이 null일 수도 있기 때문.
    private Integer ageLoe;
}
