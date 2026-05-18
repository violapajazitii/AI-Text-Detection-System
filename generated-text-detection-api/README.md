# generated-text-detection-api

Generated REST API entries from io.backend.generated.text.detection

## User
- Resource path: /api/users
- id (Integer)
- username (String)
- email (String)
- password (String)
- role (UserRole)

## Role
- Resource path: /api/roles
- id (Integer)
- name (String)
- description (String)

## TextSubmission
- Resource path: /api/text-submissions
- id (Integer)
- text (String)
- submissionDate (LocalDateTime)
### Relationships
- ManyToOne -> User

## PreprocessedText
- Resource path: /api/preprocessed-texts
- id (Integer)
- text (String)
### Relationships
- ManyToOne -> TextSubmission

## DetectionResult
- Resource path: /api/detection-results
- id (Integer)
- result (String)
- confidenceScore (BigDecimal)
- analysisDate (LocalDateTime)
### Relationships
- ManyToOne -> TextSubmission
- ManyToOne -> DetectionModel

## DetectionModel
- Resource path: /api/detection-models
- id (Integer)
- name (String)
- description (String)
### Relationships
- OneToMany -> DetectionResult
- OneToMany -> ModelEvaluation

## Dataset
- Resource path: /api/datasets
- id (Integer)
- name (String)
- description (String)
### Relationships
- OneToMany -> DatasetRecord

## DatasetRecord
- Resource path: /api/dataset-records
- id (Integer)
- text (String)
### Relationships
- ManyToOne -> Dataset

## ModelEvaluation
- Resource path: /api/model-evaluations
- id (Integer)
- accuracy (BigDecimal)
- precision (BigDecimal)
- recall (BigDecimal)
- f1Score (BigDecimal)
### Relationships
- ManyToOne -> DetectionModel
- ManyToOne -> Dataset

