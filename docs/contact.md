# Contact Api Spec

## Create Contact 

Enpoint : POST /api/contacts

Request Header :

- X-API-TOKEN : Token (Mandatory)

Request Body  :

```json
{
    "firstName" : "Riki"
    "lastName" : "Maulana"
    "email" : "arillalbuhori@gmail.com"
    "phone" : "081411079334"
}
```

Response Body (succes) :

```json
{
"data" : {
        "id" : "random string"
        "firstName" : "Riki"
        "lastName" : "Maulana"
        "email" : "arillalbuhori@gmail.com"
        "phone" : "081411079334"
  }
}
```
Response Body (failed) :

```json
{
    "error" : "email dll invalid"
} 
```

## Update Contact 

Enpoint : PUT /api/contacts/{idContact}

Request Header :

- X-API-TOKEN : Token (Mandatory)

Request Body  :

```json
{
    "firstName" : "Riki"
    "lastName" : "Maulana"
    "email" : "arillalbuhori@gmail.com"
    "phone" : "081411079334"
}
```

Response Body (succes) :

```json
{
"data" : {
        "id" : "random string"
        "firstName" : "Riki"
        "lastName" : "Maulana"
        "email" : "arillalbuhori@gmail.com"
        "phone" : "081411079334"
    }
}
```

Response Body (failed) :

```json
{
    "error" : "email dll invalid"
} 
```

## Get Contact 

Enpoint : GET /api/contacts/{idContact}

Request Header :

- X-API-TOKEN : Token (Mandatory)

Response Body (succes) :

```json
{
"data" : {
        "id" : "random string"
        "firstName" : "Riki"
        "lastName" : "Maulana"
        "email" : "arillalbuhori@gmail.com"
        "phone" : "081411079334"
  }
}
```

Response Body (failed 404) :

```json
{
    "error" : "contact is not found"
} 
```

## Search Contact

Enpoint : GET /api/contacts

Request param :

- name : String, contact first name or last name, using like query. (optional)

- phone : String, using like qury. (optional)

- email : String, usring like query. (optional)

- page : integer, start from 0, default

- size : integer, default 10

Request Header :

- X-API-TOKEN : Token (Mandatory)

Request Body  :

Response Body (succes) :

```json
{
    "data" : {
    {
        "id" : "random string"
        "firstName" : "Riki"
        "lastName" : "Maulana"
        "email" : "arillalbuhori@gmail.com"
        "phone" : "081411079334"
    }
  },
  "paging" : {
    "curentPage" : 0,
    "totalPage" : 10,
    "size" : 10
  }
}

```

Response Body (failed) :


```json
{
    "error" : "unaouthorized"
} 
```

## Remove Contact

Enpoint : DELETE /api/contact/{idContact}

Request Header :

- X-API-TOKEN : Token (Mandatory)

Response Body (succes) :

```json
{
    "data" : "Ok
}
```

Response Body (failed 404) :

```json
{
    "error" : "contact is not found"
} 
```