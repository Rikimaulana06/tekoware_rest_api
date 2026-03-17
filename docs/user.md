# user api specs

# Register

Endpoint : POST /api/users

Request Body :

```json
{
    "username" : "Riki"
    "password" : "tidak tahu"
    "Name" : "Riki Maulana"
}


```

Response Body (succes)

```json
{
  "data": "OK"
}
```

Response Body (failed, 404)

```json
{
  "error": "username or password is wrong"
}
```

# Login

Endpoint : POST /api/auth/login

Request Body :

```json
{
    "username" : "Riki"
    "password" : "tidak tahu"
}


```

Response Body (succes)

```json
{
    "data" {
        "token" : "TOKEN"
        "expiredAt" : "793797219793" //milsec
    }
}
```

Response Body (failed, 401)

```json
{
  "error": "username or password is wrong"
}
```

# Get user

Endpoint : GET /api/users/current

Request Header :

- X-API-TOKEN : Token (Mandatory)

Response Header :

```json 
{
    "data" : {
        "username" : "Riki"
        "name" : "Riki maulana"
    }
}


```

Response Body (failed, 401)

```json
{
  "error": "Unauthorized"
}
```

# Uptade user

Endpoint : PATCH /api/users/current

Request Header :

- X-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
    "name" : "Riki maulana" // only if you want to update name
    "password" : "new password" // only if you want to update password
}
```

Response Body :

```json
{
    "data" : {
        "username" : "Riki"
        "name" : "Riki maulana"
    }
}

```

Response Body (failed, 401)

```json
{
  "error": "Unauthorized"
}
```

# Logout

Enpoint : DELETE /api/auth/logout

Request Header :

- X-API-TOKEN : Token (Mandatory)

Response Body (succes)

```json
"data" : "OK"
```