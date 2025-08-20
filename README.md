# OAuth Demo

Spring Boot application demonstrating OAuth2 authentication with Gmail.

## Features

- Public API endpoint (no authentication)
- Private API endpoint (OAuth2 required)
- User registration and login tracking
- Token validation

## Endpoints

- `GET /api/public` - Public access
- `GET /api/private` - Requires OAuth2 authentication

## Setup

1. Configure OAuth2 credentials in `application.yml`
2. Run: `mvn spring-boot:run`
3. Access: `http://localhost:8080`


## Authentication Flow

1. New users automatically registered on first Gmail login
2. Existing users recognized by stored email
3. Token validation ensures email presence



### OAuth2 Setup
Add your Google OAuth2 credentials in `application.yml`:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: your-google-client-id
            client-secret: your-google-client-secret
```

### Get Google OAuth2 Credentials
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create/select project
3. Enable Google+ API
4. Create OAuth2 credentials
5. Add `http://localhost:8080/login/oauth2/code/google` as redirect URI