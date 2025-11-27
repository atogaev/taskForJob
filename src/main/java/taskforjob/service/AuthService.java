package taskforjob.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import taskforjob.dto.AuthorizationRequest;
import taskforjob.dto.AuthorizationResponse;
import taskforjob.entities.ProfileEntity;
import taskforjob.enums.GeneralStatus;
import taskforjob.exceptions.APIException;
import taskforjob.repository.ProfileRepository;
import taskforjob.utils.JwtTokenService;
import taskforjob.utils.PhoneUtil;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final ProfileRepository profileRepository;
    private final ProfileService profileService;
    private final JwtTokenService jwtTokenService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
//    private final SmsHistoryService smsHistoryService;
//    private final MailSendingService mailSendingService;
//    private final SmsSenderService smsSenderService;

    /**
     * Registration
     */

//    public ApiResponse<?> registration(RegistrationUserRequest registrationUserRequest, AppLanguage lang) {
////        String phone = PhoneUtil.correctPhone(registrationUserRequest.userName());
//        Optional<ProfileEntity> profile = profileRepository.findByUserNameAndVisible(registrationUserRequest.userName(), true);
//        if (profile.isPresent() && profile.get().getStatus().equals(GeneralStatus.ACTIVE)) {
//            throw new AppBedException(resourceBundleService.getMessage("this.phone.is.already.registered", lang.name()));
//        }
//        if (profile.isPresent() && profile.get().getStatus().equals(GeneralStatus.IN_REGISTRATION)) {
//            profileRoleService.deleteProfileRole(profile.get().getId());
//            profileRepository.deleteById(profile.get().getId());
//        }
//
//        ProfileEntity profileEntity = new ProfileEntity();
//        profileEntity.setName(registrationUserRequest.name());
//        profileEntity.setUserName(registrationUserRequest.userName());
//        profileEntity.setPassword(bCryptPasswordEncoder.encode(registrationUserRequest.password()));
//        profileEntity.setStatus(GeneralStatus.IN_REGISTRATION);
//        profileRepository.save(profileEntity);
//        // create role for user
//        profileRoleService.create(profileEntity.getId(), ProfileRole.ROLE_USER);
//        // send sms or mail
//        mailSendingService.sendRegistrationMail(profileEntity.getUserName(), profileEntity.getId());
////        smsSenderService.sendRegistrationSms(entity.getPhone(), entity.getSignature(), lang);
//        return ApiResponse.ok();
//    }

    public AuthorizationResponse login(AuthorizationRequest authorizationRequest) {
        String phone = PhoneUtil.correctPhone(authorizationRequest.phone());
        System.out.println(bCryptPasswordEncoder.encode(authorizationRequest.password()));
        Optional<ProfileEntity> byLoginAndPassword = profileRepository.findByPhoneAndVisible(phone, true);
        if (byLoginAndPassword.isEmpty())
            throw new APIException("Username or password is incorrect");
        if (!bCryptPasswordEncoder.matches(authorizationRequest.password(), byLoginAndPassword.get().getPassword()))
            throw new APIException("Username or password is incorrect");
        if (!byLoginAndPassword.get().getStatus().equals(GeneralStatus.ACTIVE))
            throw new APIException("Profile is blocked");
        return getClientAuthorizationResponse(byLoginAndPassword.get());
    }

//    public ApiResponse<AuthorizationResponse> registrationVerification(SmsVerificationDTO dto, AppLanguage appLanguage) {
//        String phone = PhoneUtil.correctPhone(dto.getPhone());
//        Optional<ProfileEntity> optional = profileRepository.findByUserNameAndVisible(phone, Boolean.TRUE);
//        if (optional.isEmpty()) {
//            log.warn("Profile not found! phone = {}", phone);
//            throw new AppBedException(resourceBundleService.getMessage("profile.not.found", appLanguage.name()));
//        }
//        ProfileEntity profile = optional.get();
//        if (!profile.getStatus().equals(GeneralStatus.BLOCKED)) {
//            log.warn("Profile Status Blocked! phone = {}", phone);
//            throw new AppBedException(resourceBundleService.getMessage("profile.is.blocked", appLanguage.name()));
//        }
//        // check sms code
//        smsHistoryService.checkSmsCode(phone, dto.getCode(), appLanguage);
//        // change client status
//        profileRepository.updateStatus(profile.getId(), GeneralStatus.ACTIVE);
//        // change the visibilities to true for profile roles
//        profileRoleService.updateVisible(profile.getId(), true);
//
//        return ApiResponse.ok(getClientAuthorizationResponse(profile));
//    }

    /**
     * Reset Password
     */
//    public ApiResponse<String> resetPasswordRequest(AuthResetProfileDTO dto, AppLanguage appLanguage) {
//        String phone = PhoneUtil.correctPhone(dto.phone());
//        Optional<ProfileEntity> optional = profileRepository.findByUserNameAndVisible(phone, Boolean.TRUE);
//        if (optional.isEmpty()) {
//            log.warn("Profile not found! phone = {}", phone);
//            return new ApiResponse<>(resourceBundleService.getMessage("profile.not.found", appLanguage.name()), 400, true);
//        }
//        ProfileEntity profile = optional.get();
//        if (!profile.getStatus().equals(GeneralStatus.ACTIVE)) {
//            log.warn("Profile Status Blocked! phone = {}", phone);
//            return new ApiResponse<>(resourceBundleService.getMessage("profile.is.blocked", appLanguage.name()), 400, true);
//        }
//        // send sms
////        smsSenderService.sendResetPswd(phone, dto.getSignature(), appLanguage);
//        return ApiResponse.ok();
//    }

//    public ApiResponse<AuthorizationResponse> resetPasswordConfirm(ResetPasswordConfirmDTO dto, AppLanguage language) {
//        String phone = PhoneUtil.correctPhone(dto.phone());
//        Optional<ProfileEntity> optional = profileRepository.findByUserNameAndVisible(phone, Boolean.TRUE);
//        // check phone number;
//        if (optional.isEmpty()) {
//            log.warn("Profile not found! phone = {}", phone);
//            return new ApiResponse<>(resourceBundleService.getMessage("profile.not.found", language.name()), 400, true);
//        }
//        // check status of profile
//        ProfileEntity profile = optional.get();
//        if (!profile.getStatus().equals(GeneralStatus.ACTIVE)) {
//            log.warn("Profile Status Blocked! phone = {}", phone);
//            return new ApiResponse<>(resourceBundleService.getMessage("profile.is.blocked", language.name()), 400, true);
//        }
//        // check new password with repeat new password
//        if (!dto.newPassword().equals(dto.repeatNewPassword())) {
//            log.warn("New password is not same with  Repeated new password {} ", dto.newPassword(), dto.repeatNewPassword());
//            return new ApiResponse<>(resourceBundleService.getMessage("profile.is.blocked", language.name()), 400, true);
//        }
//
//        // check sms code
//        smsHistoryService.checkSmsCode(phone, dto.code(), language);
//        // update password
//        profileRepository.updatePassword(profile.getId(), SHA256Util.sha256(dto.newPassword()));
//        return new ApiResponse<>(200, false, getClientAuthorizationResponse(profile));
//    }

    private AuthorizationResponse getClientAuthorizationResponse(ProfileEntity profile) {
        return new AuthorizationResponse(
                profile.getId(),
                profile.getName(),
                profile.getRole(),
                jwtTokenService.generateAccessToken(profile.getPhone(), profile.getRole()),
                profile.getPhone()
        );
    }

}
