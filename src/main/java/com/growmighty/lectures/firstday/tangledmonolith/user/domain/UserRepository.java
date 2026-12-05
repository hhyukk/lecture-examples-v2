package com.growmighty.lectures.firstday.tangledmonolith.user.domain;

import java.util.Optional;

// 이 파일 → user/domain/ (save, findById) + infrastructure/ 에 UserJpaRepository, UserRepositoryAdapter 새로 만들기
public interface UserRepository {
    User save(User user);

    Optional<User> findById(Long userId);
}
