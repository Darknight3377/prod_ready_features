# Lecture notes
Auditing
- allows to automatically populate certain fields, such as creation modification timestamps in as well as user who created or modified the entry.
- Internal working of Auditing
  - When an entity is persisted or updated, the AuditingEntityListener triggers & perform two actions: PrePersist, PreUpdate
  - The AuditorAware interface provides the information about the current user
- RestClient
  - a sync HTTP client that offers a modern, fluent API, offers an abstraction over HTTP libraries that allows for convenient conversion from a Java object to an HTTP request, and creation of objects from an HTTP response
  - 4xx errors means client related error, 5xx means some server related errors, onStatus we can track these errors