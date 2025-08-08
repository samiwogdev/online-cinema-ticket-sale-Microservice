package com.samiwogdev.userService.business.abstracts;

import com.samiwogdev.userService.entity.Claim;

public interface ClaimService {

    Claim getClaimByClaimName(String claimName);
}
