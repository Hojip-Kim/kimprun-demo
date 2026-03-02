### kimprun project의 Base Project

MSA 아키텍처를 따름에 따라 공통화된 Base project를 제공합니다.

멀티 모듈로 이루어져 있으며, 크게
1. Application
2. Batch
3. Consumer

로 나뉩니다.

Batch는 Spring Batch 등을 사용하지 않고, 배치가 필요한 시간마다 pod를 띄워 배치 시스템을 시작합니다.
