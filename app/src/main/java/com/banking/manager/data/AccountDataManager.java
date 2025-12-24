package com.banking.manager.data;

import android.util.Log;

import com.banking.manager.models.AccountListWrapper;
import com.banking.manager.models.BankAccount;
import com.banking.manager.network.ApiClient;
import com.banking.manager.network.BankingApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AccountDataManager {
    private static final String LOG_TAG = "AccountDataManager";
    private BankingApiService jsonService;
    private BankingApiService xmlService;

    public AccountDataManager() {
        jsonService = ApiClient.getJsonClient().create(BankingApiService.class);
        xmlService = ApiClient.getXmlClient().create(BankingApiService.class);
    }

    public void loadAccountsInJsonFormat(final DataCallback<List<BankAccount>> callback) {
        Call<List<BankAccount>> call = jsonService.fetchAccountsJson();
        call.enqueue(new Callback<List<BankAccount>>() {
            @Override
            public void onResponse(Call<List<BankAccount>> call, Response<List<BankAccount>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erreur lors du chargement: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<BankAccount>> call, Throwable t) {
                Log.e(LOG_TAG, "Erreur réseau: " + t.getMessage());
                callback.onError("Échec de connexion: " + t.getMessage());
            }
        });
    }

    public void loadAccountsInXmlFormat(final DataCallback<List<BankAccount>> callback) {
        Call<AccountListWrapper> call = xmlService.fetchAccountsXml();
        call.enqueue(new Callback<AccountListWrapper>() {
            @Override
            public void onResponse(Call<AccountListWrapper> call, Response<AccountListWrapper> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<BankAccount> accounts = response.body().getItem();
                    callback.onSuccess(accounts != null ? accounts : new ArrayList<>());
                } else {
                    callback.onError("Erreur lors du chargement XML: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<AccountListWrapper> call, Throwable t) {
                Log.e(LOG_TAG, "Erreur réseau XML: " + t.getMessage());
                callback.onError("Échec de connexion XML: " + t.getMessage());
            }
        });
    }

    public void createNewAccount(BankAccount account, final DataCallback<BankAccount> callback) {
        Call<BankAccount> call = jsonService.createAccount(account);
        call.enqueue(new Callback<BankAccount>() {
            @Override
            public void onResponse(Call<BankAccount> call, Response<BankAccount> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erreur lors de la création: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<BankAccount> call, Throwable t) {
                Log.e(LOG_TAG, "Erreur création: " + t.getMessage());
                callback.onError("Échec de création: " + t.getMessage());
            }
        });
    }

    public void updateExistingAccount(Long id, BankAccount account, final DataCallback<BankAccount> callback) {
        Call<BankAccount> call = jsonService.modifyAccount(id, account);
        call.enqueue(new Callback<BankAccount>() {
            @Override
            public void onResponse(Call<BankAccount> call, Response<BankAccount> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erreur lors de la mise à jour: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<BankAccount> call, Throwable t) {
                Log.e(LOG_TAG, "Erreur mise à jour: " + t.getMessage());
                callback.onError("Échec de mise à jour: " + t.getMessage());
            }
        });
    }

    public void deleteAccount(Long id, final DataCallback<Void> callback) {
        Call<Void> call = jsonService.removeAccount(id);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(null);
                } else {
                    callback.onError("Erreur lors de la suppression: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e(LOG_TAG, "Erreur suppression: " + t.getMessage());
                callback.onError("Échec de suppression: " + t.getMessage());
            }
        });
    }

    public interface DataCallback<T> {
        void onSuccess(T data);
        void onError(String errorMessage);
    }
}
