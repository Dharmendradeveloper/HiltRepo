package com.aidl.test2

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class HiltDI {

    @Provides
    @Singleton
    fun provideRetrofit():Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    @Provides
    fun provideRemoteAPI(retrofit:Retrofit): RemoteAPI {
        return retrofit.create(RemoteAPI::class.java)
    }

    @Provides
    fun getWeatherRepository(remoteAPI: RemoteAPI): WeatherRepository {
        return WeatherRepository(remoteAPI = remoteAPI)
    }
}