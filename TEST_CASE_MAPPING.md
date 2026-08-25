# Supplied Test Case Mapping

| Cases | Automation |
|---|---|
| TC057-TC061 | `GoalSmokeTest`, `SubscriptionPlanTest`, visible Chrome execution |
| TC062 | UPI success in `PaymentMatrixTest` |
| TC063 | Debit card success in `PaymentMatrixTest` |
| TC064 | Credit card success in `PaymentMatrixTest` |
| TC065 | Net banking success in `PaymentMatrixTest` |
| TC066 | Invalid card rejection in `PaymentMatrixTest` |
| TC067 | Insufficient balance failure in `PaymentMatrixTest` |
| TC068 | Network interruption failure in `PaymentMatrixTest` |
| TC069-TC082 | `SubscriptionLifecycleTest`, requires authorized test subscription state |
| TC083-TC090 | `SubscriptionLifecycleTest`, requires authorized renewal/upgrade sandbox |
| TC091-TC097 | `SubscriptionLifecycleTest`, requires authorized cancellation/expiry sandbox |

The final three groups are intentionally guarded instead of pretending that an unauthenticated public browser can mutate subscription state.
