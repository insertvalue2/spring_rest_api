package com.newtenco.blog.user;

import java.util.List;

public class UserResponse {

    public record JoinDTO(Integer id, String username, String email) {

        public JoinDTO(User user) {
            this(user.getId(), user.getUsername(), user.getEmail());
        }
    }

    // 로그인한 회원의 정보. 로그인 응답의 본문이 된다
    public record UserDTO(Integer id, String username, String email) {

        public UserDTO(User user) {
            this(user.getId(), user.getUsername(), user.getEmail());
        }
    }

    // 로그인 결과. Controller가 두 토큰은 응답 헤더로, 회원 정보는 본문으로 나눈다
    public record LoginDTO(String accessToken, String refreshToken, UserDTO user) {
    }

    public record AvailableDTO(boolean available) {
    }

    // 역할을 바꾼 결과
    public record RolesDTO(Integer id, String username, List<Role> roles) {

        public RolesDTO(User user) {
            this(user.getId(), user.getUsername(), user.roleList());
        }
    }
}