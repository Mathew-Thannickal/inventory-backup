# Security Notes

- API endpoints under `/api/**` are CSRF-ignored to support stateless JWT.
- Forms (if any) outside `/api/**` keep CSRF protection on by default.
- Passwords stored as BCrypt hashes.
- JWT secret must be at least 32 chars.
