package com.banking.manager.network;

import com.banking.manager.models.AccountListWrapper;
import com.banking.manager.models.BankAccount;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface BankingApiService {
    
    @GET("banque/comptes")
    @Headers("Accept: application/json")
    Call<List<BankAccount>> fetchAccountsJson();

    @GET("banque/comptes")
    @Headers("Accept: application/xml")
    Call<AccountListWrapper> fetchAccountsXml();

    @GET("banque/comptes/{id}")
    @Headers("Accept: application/json")
    Call<BankAccount> fetchAccountById(@Path("id") Long id);

    @POST("banque/comptes")
    @Headers("Content-Type: application/json")
    Call<BankAccount> createAccount(@Body BankAccount account);

    @PUT("banque/comptes/{id}")
    @Headers("Content-Type: application/json")
    Call<BankAccount> modifyAccount(@Path("id") Long id, @Body BankAccount account);

    @DELETE("banque/comptes/{id}")
    Call<Void> removeAccount(@Path("id") Long id);
}
