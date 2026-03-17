# Address api spec

## Create Address

Enpoint : POST /api/contact/{idContact}/addresses

Request Header

- X-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
    "street" : "jalan apa"
    "city" : "kota"
    "province" : "provinsi"
    "country" : "Negara"
    "postalcode" : "1234"
}
```

Response Body (succes):

```json
{
    "data" : {
        "id" : "random string"
        "street" : "jalan apa"
        "city" : "kota"
        "province" : "provinsi"
        "country" : "Negara"
        "postalcode" : "1234"
    }
}
```
Response Body (failed):
```json
{
    "error" : "contact is not found"
}
```

## Update Address

Enpoint : PUT /api/contacts/{idContact}/addresses/{idAddress}

Request Header

- X-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
    "street" : "jalan apa"
    "city" : "kota"
    "province" : "provinsi"
    "country" : "Negara"
    "postalcode" : "1234"
}
```

Response Body (succes):

```json
{
    "data" : {
        "id" : "random string"
        "street" : "jalan apa"
        "city" : "kota"
        "province" : "provinsi"
        "country" : "Negara"
        "postalcode" : "1234"
    }
}
```
Response Body (failed):
```json
{
    "error" : "contact is not found"
}
```

## Get Address 

Enpoint : GET /api/contacts/{idContact}/addresses/{idAddress}

Request Header

- X-API-TOKEN : Token (Mandatory)

Response Body (succes):

```json
{
    "data" : {
        "id" : "random string"
        "street" : "jalan apa"
        "city" : "kota"
        "province" : "provinsi"
        "country" : "Negara"
        "postalcode" : "1234"
    }
}
```
Response Body (failed):
```json
{
    "error" : "contact is not found"
}
```

## Remove Address

Enpoint : DELETE /api/contacts/{idContact}/addresses/{idAddresses}

Request Header

- X-API-TOKEN : Token (Mandatory)

Response Body (succes):

```json
{
    "data" : "OK"
}
```

Response Body (failed):
```json
{
    "error" : "contact is not found"
}
```

# List Addres

Enpoint : GET /api/contacts/{idContact}/addresses

Request Header

- X-API-TOKEN : Token (Mandatory)

Response Body (succes):

```json
{
    "data" : {
        "id" : "random string"
        "street" : "jalan apa"
        "city" : "kota"
        "province" : "provinsi"
        "country" : "Negara"
        "postalcode" : "1234"
    }
}
```
Response Body (failed):
```json
{
    "error" : "contact is not found"
}
```