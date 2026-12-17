# Kotlin and Compose · State-driven UI

Start with the wallet lab. The older four-week plan below is optional.

## Session 1 · Data classes, sealed classes and Compose

Open [WalletLab.kt](app/src/debug/java/com/example/mycomposeapp/practice/WalletLab.kt) in Android Studio on the debug variant. Select Split and enable Interactive Mode on WalletLab. The preview buttons simulate a server response. There is no network request.

1. Tap **Fail**, then **Retry**. Notice that the error disappears when the screen returns to loading.
2. Tap **Load 70 points**, then **Redeem 50 points**. Expect 20 points and a disabled button.
3. Read [WalletState.kt](app/src/debug/java/com/example/mycomposeapp/practice/WalletState.kt). Trace the click from WalletEvent.Redeem through reduce to the Ready branch in WalletScreen.

### Data classes hold values

Member groups a name and a Rewards balance. Kotlin generates value equality and copy. Like copyWith in Dart, copy is shallow. To change the balance without changing the original member, replace the nested value.

```kotlin
val before = Member("Seyha", Rewards(70))
val after = before.copy(rewards = before.rewards.redeem())
check(before.rewards.points == 70)
check(after == Member("Seyha", Rewards(20)))
```

### Sealed classes define alternatives

WalletState is like a Freezed union. Loading needs no payload, Failed needs a message, and Ready needs a member. A single state cannot be both loading and failed. WalletEvent describes what happened. The reducer is a pure function that returns the next state.

### Compose renders the current state

WalletLab holds the state with remember. WalletScreen receives it and sends events upward, much like a BlocBuilder child with callbacks. The exhaustive when has no else, so adding a state makes the compiler point out missing UI branches.

### Your challenge · First-time member

Add a data object Empty to WalletState and a NoMembership event to WalletEvent. Accept it only during Loading. Add a preview button that sends it. Show “No membership yet” with a button returning to Loading. Keep the redeem button out of this state. Add a check that Redeem leaves Empty unchanged.

### Run the model checks

With Kotlin 2.x and a JDK installed, run from the repository root.

```sh
kotlinc app/src/debug/java/com/example/mycomposeapp/practice/Rewards.kt app/src/debug/java/com/example/mycomposeapp/practice/WalletState.kt learning/WalletCheck.kt -include-runtime -d wallet-check.jar
java -jar wallet-check.jar
```

[Read the checks](learning/WalletCheck.kt) · [Review the balance rule](app/src/debug/java/com/example/mycomposeapp/practice/Rewards.kt)

---

## Optional foundation plan

Build a coffee rewards card, then turn it into a small Android app. Allow 30 minutes per session. The starter lives in the debug source set so the normal app launch and release code stay unchanged.

## First session · 30 minutes

1. **5 min** · Open the repository root in Android Studio on branch `learning/kotlin-compose`. Sync Gradle, install Android SDK Platform 37 if prompted, and select the debug build variant.
2. **10 min** · Open [Rewards.kt](app/src/debug/java/com/example/mycomposeapp/practice/Rewards.kt). Predict what happens at 49, 50 and 70 points. Look at how `copy` returns a new value and leaves the old balance unchanged.
3. **10 min** · Open [RewardsPractice.kt](app/src/debug/java/com/example/mycomposeapp/practice/RewardsPractice.kt) in Split view. Build the preview and enable Interactive Mode. Earn four times. Redeem should still be disabled. Earn once more and redeem. The balance should return to zero.
4. **5 min** · Change the reward cost to 60. Define one shared constant for the rule and UI. Update the labels, progress message and checks. Verify five taps leave redemption disabled and six enable it.

### Check the Kotlin logic without Android

With Kotlin CLI and a JDK installed, run from the repository root.

```sh
kotlinc app/src/debug/java/com/example/mycomposeapp/practice/Rewards.kt learning/RewardsCheck.kt -include-runtime -d rewards-check.jar
java -jar rewards-check.jar
```

The [checks](learning/RewardsCheck.kt) are a standalone Kotlin program. Expect `Rewards checks passed`. The Android app does not run these checks on launch.

## Flutter concepts to reuse

| Flutter | Compose | What to notice |
| --- | --- | --- |
| Immutable state with copyWith | data class with copy | Keep validation in the model |
| StatelessWidget | Stateless composable | RewardsCard receives values and callbacks |
| useState | remember or rememberSaveable | Save the integer balance across activity recreation |
| BlocBuilder | collectAsStateWithLifecycle | Observe a StateFlow from a ViewModel |
| ListView.builder | LazyColumn | Give each transaction a stable key |

## Four weeks · five sessions each

Use one session per numbered task. Keep changes in the practice package.

| Week | Sessions | Finish line |
| --- | --- | --- |
| 1 · Kotlin | 1. Run the card. 2. Extract point constants. 3. Add a nullable member name. 4. Model earn and redeem as sealed events. 5. Test boundaries. | Redemption never makes points negative. |
| 2 · Compose | 1. Style the card. 2. Add a progress bar. 3. Add previews for 0, 49 and 50. 4. Add a LazyColumn history. 5. Add Khmer and English string resources. | Each accepted action adds one row. |
| 3 · State | 1. Move state to a ViewModel. 2. Expose read-only StateFlow. 3. Collect with lifecycle awareness. 4. Simulate a delayed redemption. 5. Handle failure and retry. | A double tap during loading cannot redeem twice. |
| 4 · Integration | 1. Add a debug-only activity. 2. Connect the card and history. 3. Add a fake repository. 4. Test earn and redeem with Compose UI tests. 5. Record a demo and document the design. | A failed request preserves the balance and a retry deducts once. |

Later sessions are exercises to implement. Add test dependencies when you reach UI testing. For a real loyalty app the server must validate balances and redemptions.

## Official lessons

- [Kotlin Tour](https://kotlinlang.org/docs/kotlin-tour-welcome.html)
- [Android Basics with Compose](https://developer.android.com/courses/jetpack-compose/course)
- [State and state hoisting](https://developer.android.com/develop/ui/compose/state)
- [Compose previews](https://developer.android.com/develop/ui/compose/tooling/previews)
