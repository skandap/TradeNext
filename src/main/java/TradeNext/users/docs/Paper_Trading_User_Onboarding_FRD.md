# Paper Trading Platform — User Onboarding & Lifecycle FRD

**Version:** 2.2  
**Status:** Draft for Approval  
**Scope:** User onboarding and account lifecycle  
**Document type:** Functional Requirements only

---

## 1. Purpose

Define the expected user-facing behaviour for registration, verification, sign-in, profile setup, paper-account creation and account lifecycle management.

## 2. Core Business Rules

1. Every user must have one persistent, unique identity.
2. Email verification is mandatory before paper trading.
3. A closed account retains its identity and historical references.
4. Eligible voluntarily closed accounts can be reopened using the same identity.
5. Suspended or permanently restricted users cannot bypass restrictions by reopening.
6. Account closure and personal-data deletion are separate processes.
7. Existing trading history must remain consistent after closure.
8. Reopening must never automatically reactivate old pending orders.

## 3. User Account Statuses

| Status | Meaning |
|---|---|
| `PENDING_VERIFICATION` | Registration completed; email not verified |
| `ACTIVE` | User can access permitted platform features |
| `SUSPENDED` | Access restricted temporarily |
| `CLOSURE_REQUESTED` | User has requested account closure |
| `CLOSED` | Account voluntarily closed |
| `PERMANENTLY_RESTRICTED` | User permanently blocked from access |

---

# Phase 1 — User Registration

### Functional Requirements

- User must register using name, email, phone number and password.
- User must accept the platform's terms and conditions.
- Email address must be unique across all account statuses.
- Successful registration creates a user identity in `PENDING_VERIFICATION`.
- User must not access trading functionality before email verification.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Valid registration details | Account created; verification email sent |
| Missing required field | Registration rejected with field-level validation |
| Invalid email format | Registration rejected |
| Weak password | Registration rejected with password requirements |
| Email already registered to an active user | Duplicate registration rejected |
| Email belongs to a pending user | User directed to continue verification or resend email |
| Email belongs to a closed user | User directed to account reopening |
| Email belongs to a suspended/restricted user | New registration blocked |
| Terms not accepted | Registration rejected |
| User submits registration multiple times | No duplicate account created |
| Registration interrupted | User can safely retry |
| User attempts trading before verification | Access denied |

---

# Phase 2 — Email Verification

### Functional Requirements

- A verification link must be sent after successful registration.
- Verification links must expire after a defined period.
- Users must be able to request a new verification email.
- Successful verification changes the account status to `ACTIVE`.
- Verification must not override suspension or permanent restrictions.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Valid verification link | Email verified; account activated |
| Expired link | Verification rejected; resend option shown |
| Invalid link | Verification rejected |
| Link already used | Inform user that email is already verified |
| Link used for another account | Verification rejected |
| Multiple verification requests | Only valid, eligible links accepted |
| Resend requested | New verification email sent, subject to limits |
| Email delivery fails | User can retry or request another email |
| User attempts sign-in before verification | Trading access denied; verification prompted |
| Email changed before verification | Old link invalidated; new address requires verification |
| Account becomes restricted | Verification cannot remove the restriction |

---

# Phase 3 — Sign-in & Sign-out

### Functional Requirements

- Users must sign in using registered credentials.
- Only eligible users can access the platform.
- Users must be able to sign out.
- Repeated failed sign-in attempts may trigger temporary protection.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Correct credentials, active account | Sign-in successful |
| Incorrect email or password | Sign-in rejected with safe error message |
| Unverified account | Verification prompted |
| Suspended account | Access denied with appropriate message |
| Closure-requested account | Access restricted according to closure policy |
| Closed account | Reopening option presented |
| Permanently restricted account | Access denied |
| Repeated failed attempts | Temporary sign-in protection applied |
| User signs out | Session ended |
| Session expires | User asked to sign in again |
| Account restricted during an active session | Restricted access enforced |
| User signs in from another device | Behaviour follows the platform's session policy |

---

# Phase 4 — Profile Setup & Management

### Functional Requirements

- First-time users must complete mandatory profile information.
- Optional profile information may be skipped.
- Users must be able to view and update permitted profile details.
- Changes to the registered email require verification.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Valid mandatory profile details | Profile saved |
| Missing mandatory details | Save rejected |
| Invalid field values | Relevant validation displayed |
| Optional information skipped | Profile saved without optional details |
| User exits setup midway | User can resume later |
| User updates valid information | Changes saved |
| User cancels changes | Existing information retained |
| Save operation fails | User informed; no partial update |
| User changes email | New email verification required |
| Restricted user updates profile | Only permitted actions allowed |

---

# Phase 5 — Paper-Trading Account Initialization

### Functional Requirements

- Every eligible new user must receive one paper-trading account.
- The account must be initialized with the approved virtual capital.
- Initialization must happen only once per onboarding journey.
- Users must not trade until account initialization is complete.
- Repeated requests must not create duplicate accounts or duplicate capital credits.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| First-time eligible user | Paper account created |
| Account created successfully | Approved virtual capital credited |
| Account initialization fails | User informed; safe retry available |
| Initialization retried | No duplicate account or capital credit |
| User refreshes or repeats setup | Existing initialization reused |
| User attempts trading during initialization | Trading access denied |
| Suspended/restricted user | Account creation blocked or held according to policy |
| Closed user returns | Reopening rules apply; no automatic new registration |

---

# Phase 6 — Password Recovery & Change

### Functional Requirements

- Users must be able to reset forgotten passwords through their registered email.
- Authenticated users must be able to change their password.
- Password reset must not change the user's account status.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Registered email submitted | Password reset link sent |
| Unknown email submitted | Generic response shown; account existence not disclosed |
| Invalid or expired reset link | Reset rejected; user can request another |
| Previously used reset link | Reset rejected |
| Valid reset link and password | Password updated successfully |
| Weak new password | Validation error displayed |
| Password change by authenticated user | Password updated after required verification |
| Repeated reset requests | Rate limits applied |
| User is suspended | Password may be reset, but suspension remains |
| User is closed | Password reset does not reopen account |
| Password successfully changed | Existing sessions handled according to security policy |

---

# Phase 7 — Preferences & Notifications

### Functional Requirements

- Users must be able to view and update available preferences.
- Users must be able to manage optional notifications.
- Essential security and account-related communications must remain enabled.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| User views preferences | Current settings displayed |
| User updates valid preferences | Changes saved |
| Invalid preference value | Update rejected |
| User cancels changes | Existing settings retained |
| Save fails | User informed; previous settings retained |
| User disables promotional notifications | Promotional messages stopped |
| Essential security notification required | Notification still delivered |
| User reopens account | Preferences handled according to reopening policy |

---

# Phase 8 — Account Suspension & Administrative Restrictions

### Functional Requirements

- Authorised administrators must be able to suspend or restrict accounts.
- Suspended users must not perform restricted activities.
- Only authorised actions can remove restrictions.
- Password reset or email verification must not remove suspension.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Authorised administrator suspends account | Status changes to `SUSPENDED` |
| Unauthorised suspension attempt | Action rejected |
| Suspended user signs in | Access restricted with appropriate message |
| Suspended user attempts trading | Trading blocked |
| Suspended user resets password | Password updated; suspension remains |
| Suspended user verifies email | Email verified; suspension remains |
| Administrator removes suspension | Account reactivated if eligible |
| Suspended user requests closure | Request handled according to closure policy |
| Administrator closes account | Account closed with administrative reason |
| Permanently restricted user requests reopening | Reopening rejected |

---

# Phase 9 — Account Closure

### Functional Requirements

- Users must be able to request voluntary account closure.
- Closure must require explicit confirmation.
- Users must be informed of the consequences before confirming.
- Closure must not delete the user's identity or historical trading records.
- Closure must prevent further trading activity.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| User selects close account | Closure information and confirmation displayed |
| User cancels closure | Account remains active |
| User confirms closure | Status changes to `CLOSURE_REQUESTED` |
| User repeats closure request | Duplicate request not created |
| User has pending simulated orders | Orders cancelled or handled according to closure policy |
| User has open simulated positions | Handled according to disclosed closure policy |
| User participates in competitions/shared activities | Participation handled according to platform rules |
| Closure is pending | New trading activity blocked |
| User requests cancellation before completion | Cancellation allowed if policy permits |
| Closure completed | Status changes to `CLOSED` |
| Closure fails | User informed; request remains recoverable |
| Closed user attempts sign-in | Reopening option presented |
| Closed user requests password reset | Password may be reset, but account remains closed |
| Closed user tries registering again | Duplicate identity prevented; reopening offered |
| User requests personal-data deletion | Request handled separately under applicable retention and privacy rules |

---

# Phase 10 — Account Reopening

### Functional Requirements

- Eligible voluntarily closed users must be allowed to request reopening.
- Reopening must use the original user identity.
- Users must verify control of their registered email.
- Reopening must not bypass suspension or administrative restrictions.
- Old pending orders must never be reactivated automatically.

### Scenarios & Expected Outcomes

| Scenario | Expected Outcome |
|---|---|
| Eligible user requests reopening | Reopening process initiated |
| User tries registering with the same email | Existing closed account identified; reopening offered |
| User abandons reopening | Account remains closed |
| Valid email verification | Email ownership confirmed |
| Invalid/expired/reused link | Reopening rejected; retry option provided |
| User no longer has access to registered email | Identity recovery process required |
| User requests reopening with changed email | Additional identity verification required |
| Suspended user requests reopening | Reopening rejected |
| Administratively closed user requests reopening | Authorised review required |
| Permanently restricted user requests reopening | Reopening rejected |
| User has unresolved restrictions | Reopening held until resolved |
| User accepts reopening terms | Request proceeds |
| User cancels reopening | Account remains closed |
| Reopening approved | Original user identity reactivated |
| Reopening pending review | Account remains restricted until approval |
| Reopening rejected | Account remains closed; reason communicated where permitted |
| Reopening fails | User informed; retry or support option provided |
| User repeats reopening request | Duplicate request prevented |
| Profile or terms have changed | Required details and updated terms presented |

### Paper Account Reopening Policy

Choose one approach before implementation:

| Option | Expected Behaviour |
|---|---|
| Fresh paper account | Old account becomes read-only; new account receives approved virtual capital |
| Resume old account | Existing balance and history restored; no fresh capital credited |

**Recommended default:** Create a fresh paper account on reopening