package TradeNext.users.entity;


import TradeNext.common.entity.BaseEntity;
import TradeNext.common.enums.UserStatus;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Builder
@Table(name = "users")
public class UserEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long immutableUserId;


    private String userName;

    private String email;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.PENDING;

}
