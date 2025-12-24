package com.banking.manager.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.banking.manager.R;
import com.banking.manager.data.AccountDataManager;
import com.banking.manager.models.BankAccount;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.chip.ChipGroup;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AccountListActivity extends AppCompatActivity implements AccountViewAdapter.OnAccountActionListener {
    
    private RecyclerView rvAccounts;
    private AccountViewAdapter accountAdapter;
    private AccountDataManager dataManager;
    private FloatingActionButton fabAddAccount;
    private ChipGroup chipFormatGroup;
    private String currentFormat = "JSON";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_list);

        initializeComponents();
        setupRecyclerView();
        setupFormatSelector();
        setupAddButton();
        
        loadAccountsData();
    }

    private void initializeComponents() {
        rvAccounts = findViewById(R.id.rvAccounts);
        fabAddAccount = findViewById(R.id.fabAddAccount);
        chipFormatGroup = findViewById(R.id.chipFormatGroup);
        dataManager = new AccountDataManager();
        accountAdapter = new AccountViewAdapter(this);
    }

    private void setupRecyclerView() {
        rvAccounts.setLayoutManager(new LinearLayoutManager(this));
        rvAccounts.setAdapter(accountAdapter);
    }

    private void setupFormatSelector() {
        chipFormatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chipJson) {
                currentFormat = "JSON";
            } else if (checkedId == R.id.chipXml) {
                currentFormat = "XML";
            }
            loadAccountsData();
        });
    }

    private void setupAddButton() {
        fabAddAccount.setOnClickListener(v -> displayAddAccountDialog());
    }

    private void loadAccountsData() {
        if ("JSON".equals(currentFormat)) {
            loadJsonAccounts();
        } else {
            loadXmlAccounts();
        }
    }

    private void loadJsonAccounts() {
        dataManager.loadAccountsInJsonFormat(new AccountDataManager.DataCallback<List<BankAccount>>() {
            @Override
            public void onSuccess(List<BankAccount> data) {
                accountAdapter.updateAccountList(data);
                showMessage("Comptes chargés (JSON)");
            }

            @Override
            public void onError(String errorMessage) {
                showMessage("Erreur: " + errorMessage);
            }
        });
    }

    private void loadXmlAccounts() {
        dataManager.loadAccountsInXmlFormat(new AccountDataManager.DataCallback<List<BankAccount>>() {
            @Override
            public void onSuccess(List<BankAccount> data) {
                accountAdapter.updateAccountList(data);
                showMessage("Comptes chargés (XML)");
            }

            @Override
            public void onError(String errorMessage) {
                showMessage("Erreur: " + errorMessage);
            }
        });
    }

    private void displayAddAccountDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_account_form, null);
        
        EditText etBalance = dialogView.findViewById(R.id.etBalance);
        RadioGroup rgAccountType = dialogView.findViewById(R.id.rgAccountType);

        new AlertDialog.Builder(this)
                .setTitle("Nouveau Compte")
                .setView(dialogView)
                .setPositiveButton("Créer", (dialog, which) -> {
                    String balanceStr = etBalance.getText().toString();
                    if (balanceStr.isEmpty()) {
                        showMessage("Veuillez saisir un solde");
                        return;
                    }

                    int selectedTypeId = rgAccountType.getCheckedRadioButtonId();
                    RadioButton selectedType = dialogView.findViewById(selectedTypeId);
                    String accountType = selectedType.getText().toString();

                    double balance = Double.parseDouble(balanceStr);
                    String currentDate = getTodayDate();
                    
                    BankAccount newAccount = new BankAccount(null, balance, accountType, currentDate);
                    createAccount(newAccount);
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void createAccount(BankAccount account) {
        dataManager.createNewAccount(account, new AccountDataManager.DataCallback<BankAccount>() {
            @Override
            public void onSuccess(BankAccount data) {
                showMessage("Compte créé avec succès");
                loadAccountsData();
            }

            @Override
            public void onError(String errorMessage) {
                showMessage("Erreur création: " + errorMessage);
            }
        });
    }

    @Override
    public void onModifyAccount(BankAccount account) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_account_form, null);
        
        EditText etBalance = dialogView.findViewById(R.id.etBalance);
        RadioGroup rgAccountType = dialogView.findViewById(R.id.rgAccountType);
        
        etBalance.setText(String.valueOf(account.getBalance()));
        
        if ("COURANT".equals(account.getAccountType())) {
            rgAccountType.check(R.id.rbCourant);
        } else {
            rgAccountType.check(R.id.rbEpargne);
        }

        new AlertDialog.Builder(this)
                .setTitle("Modifier le Compte")
                .setView(dialogView)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    String balanceStr = etBalance.getText().toString();
                    if (balanceStr.isEmpty()) {
                        showMessage("Veuillez saisir un solde");
                        return;
                    }

                    int selectedTypeId = rgAccountType.getCheckedRadioButtonId();
                    RadioButton selectedType = dialogView.findViewById(selectedTypeId);
                    String accountType = selectedType.getText().toString();

                    double balance = Double.parseDouble(balanceStr);
                    
                    BankAccount updatedAccount = new BankAccount(
                            account.getAccountId(),
                            balance,
                            accountType,
                            account.getCreationDate()
                    );
                    
                    updateAccount(updatedAccount);
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void updateAccount(BankAccount account) {
        dataManager.updateExistingAccount(account.getAccountId(), account, 
                new AccountDataManager.DataCallback<BankAccount>() {
            @Override
            public void onSuccess(BankAccount data) {
                showMessage("Compte modifié avec succès");
                loadAccountsData();
            }

            @Override
            public void onError(String errorMessage) {
                showMessage("Erreur modification: " + errorMessage);
            }
        });
    }

    @Override
    public void onRemoveAccount(BankAccount account) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmer la suppression")
                .setMessage("Voulez-vous vraiment supprimer ce compte ?")
                .setPositiveButton("Supprimer", (dialog, which) -> {
                    deleteAccount(account.getAccountId());
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void deleteAccount(Long accountId) {
        dataManager.deleteAccount(accountId, new AccountDataManager.DataCallback<Void>() {
            @Override
            public void onSuccess(Void data) {
                showMessage("Compte supprimé");
                loadAccountsData();
            }

            @Override
            public void onError(String errorMessage) {
                showMessage("Erreur suppression: " + errorMessage);
            }
        });
    }

    private String getTodayDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(Calendar.getInstance().getTime());
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
