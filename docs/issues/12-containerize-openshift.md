# Containerise the application and add OpenShift manifests

Size: M · Labels: devops

Acceptance criteria
- Container images for backend and frontend that run as a non-root, arbitrary UID (OpenShift restricted SCC)
- Manifests or a Helm chart: Deployments, Services, Route, health probes via actuator
- README section describing how to deploy
