Resume Android Phase 01 of Mantra from checkpoint P01-B.\
\
Use GPT-6.2 Sol with High reasoning effort and Standard speed. Follow AGENTS.md and the repository's implementation instructions.\
\
Read the following before beginning:\
\- AGENTS.md\
\- docs/platforms/android/STATE.md\
\- docs/platforms/android/PROGRESS.md\
\- docs/platforms/android/ROADMAP.md\
\- docs/platforms/android/phases/PHASE_01.md\
\- docs/platforms/android/MODEL_RECOMMENDATIONS.md\
\- Applicable architecture, performance, requirements matrix and Stage 09 audit entries referenced by the checkpoint.\
\
Archive this complete prompt under a unique filename in docs/planning/prompts/ before substantial work.\
\
Current implementation status:\
\- P01-A is complete.\
\- P01-B is partially complete.\
\- P01-C has supporting implementation and emulator evidence but remains unqualified.\
\- Phase 02 has not started.\
\
Begin with P01-B physical device and signed package qualification.\
\
Recheck the actual implementation, Gradle wrapper and distribution checksums, dependency locks, verification metadata, source fingerprints, signed APK receipts, signing certificates, instrumentation packages and previous verification evidence before trusting the saved checkpoint.\
\
Existing external evidence is located at:\
%LOCALAPPDATA%/Mantra/phase01/\
\
Preserve the existing lab signer, v1 and v2 qualification APKs, test markers, verification results and valid implementation work. Do not regenerate signing identities unnecessarily.\
\
Address requirements U-PLT-001, U-PLT-002, U-PLT-003 and U-PER-004.\
\
Verify:\
1\. Application identity, process roles, merged manifests, exported components and initialization boundaries.\
2\. Release-equivalent R8 shrinking and package integrity.\
3\. ARM64, ARM32 and universal APK identity, signatures, checksums, version continuity and native-library inventory.\
4\. Installation and same-signer upgrades with retained application-owned test data.\
5\. Wrong-signer rejection without uninstalling or downgrading existing installations.\
6\. Actual installed APK, native, compiled-code and code-cache sizes against the published budgets.\
7\. Physical device eligibility and compatibility across the required lanes, beginning with A23-ARM32, followed by GO-ARM32, AOSP-NONGMS and MOD-ARM64, including 16 KiB page-size qualification.\
\
Inspect available hardware and measurement capabilities first. Use only dedicated authorized test targets for installation, network changes and disruptive testing.\
\
If physical hardware is unavailable, complete all independently achievable P01-B implementation, verification, harness improvements and evidence reviews. Clearly identify the remaining hardware-dependent checks, their owners and the exact procedure required to resume.\
\
Do not substitute emulator evidence for physical acceptance. Do not fabricate measurements, infer process bitness from CPU specifications or relax acceptance criteria to close a checkpoint.\
\
Investigate failures to their root cause. Preserve unsuccessful runs and distinguish application failures from tooling, observer and environmental failures.\
\
Keep low-end hardware, older 32-bit Android devices, no-GMS compatibility, performance, privacy, reliability and accessibility as primary engineering targets.\
\
Persist findings immediately after meaningful checkpoints. Update Android STATE.md, PROGRESS.md and the affected REQUIREMENTS_MATRIX.md entries with actual changes, commands, evidence, results, unresolved blockers and the exact next action.\
\
Request independent Astra High review if an unresolved signing, application identity, initializer or permission discrepancy requires escalation.\
\
Scope boundary:\
\- Complete P01-B only to the extent supported by actual evidence.\
\- Do not repeat completed P01-A work unless a verified regression requires it.\
\- Do not begin independent P01-C benchmark qualification or Phase 02 implementation.\
\- Do not introduce unrelated features or architectural changes.\
\
At the end, report what was implemented, what was verified, what remains blocked, whether P01-B satisfies its published acceptance criteria, and the exact next checkpoint.\
\
Stop at the P01-B boundary.