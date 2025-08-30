package com.mpg.appkotest.sample.model

val dummyData1: List<UserModelItem> = List(5) {
    UserModelItem(
        address = Address(
            city = "city $it",
            geo = Geo(
                lat = "lat $it",
                lng = "lng $it"
            ),
            street = "street $it",
            suite = "suite $it",
            zipcode = "zipcode $it"
        ),
        company = Company(
            bs = "bs $it",
            catchPhrase = "catchPhrase $it",
            name = "name $it"
        ),
        email = "email $it",
        id = it,
        name = "name $it",
        phone = "phone $it",
        username = "username $it",
        website = "website $it"
    )
}
