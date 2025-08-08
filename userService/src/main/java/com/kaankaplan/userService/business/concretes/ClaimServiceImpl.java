package com.samiwogdev.userService.business.concretes;

import com.samiwogdev.userService.business.abstracts.ClaimService;
import com.samiwogdev.userService.dao.ClaimDao;
import com.samiwogdev.userService.entity.Claim;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClaimServiceImpl implements ClaimService {

    private final ClaimDao claimDao;

    @Override
    public Claim getClaimByClaimName(String claimName) {
        return claimDao.getClaimByClaimName(claimName);
    }
}
