package az.medicine_tracker.utils.enums;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
public enum NotificationType {
    VERIFICATION_CODE("verification-email", "Your Medicine-Tracker Application Verification Code"),
    ACCOUNT_VERIFIED("account-verified-email", "Your Medicine-Tracker Application Verified Successfully"),
    MEDICINE_APPROVED("medicine-addition-request-approved-email", "Your Medicine Addition Request Approved"),
    MEDICINE_REJECTED("medicine-addition-request-rejected-email", "Your Medicine Addition Request Rejected"),
    MEDICINE_TIME("medicine-time-email.html", "Your Medicine Time");

    private final String template;
    private final String subject;
}
