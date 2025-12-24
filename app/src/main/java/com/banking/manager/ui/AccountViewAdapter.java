package com.banking.manager.ui;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.banking.manager.R;
import com.banking.manager.models.BankAccount;

import java.util.ArrayList;
import java.util.List;

public class AccountViewAdapter extends RecyclerView.Adapter<AccountViewAdapter.AccountViewHolder> {
    
    private List<BankAccount> accountsList;
    private OnAccountActionListener actionListener;

    public AccountViewAdapter(OnAccountActionListener listener) {
        this.accountsList = new ArrayList<>();
        this.actionListener = listener;
    }

    public void updateAccountList(List<BankAccount> newAccounts) {
        this.accountsList.clear();
        if (newAccounts != null) {
            this.accountsList.addAll(newAccounts);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.account_card_item, parent, false);
        return new AccountViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        BankAccount account = accountsList.get(position);
        holder.bindAccount(account);
    }

    @Override
    public int getItemCount() {
        return accountsList.size();
    }

    class AccountViewHolder extends RecyclerView.ViewHolder {
        private CardView cardContainer;
        private TextView tvAccountId;
        private TextView tvBalance;
        private TextView tvAccountType;
        private TextView tvCreationDate;
        private Button btnModify;
        private Button btnRemove;

        public AccountViewHolder(@NonNull View itemView) {
            super(itemView);
            cardContainer = itemView.findViewById(R.id.cardContainer);
            tvAccountId = itemView.findViewById(R.id.tvAccountId);
            tvBalance = itemView.findViewById(R.id.tvBalance);
            tvAccountType = itemView.findViewById(R.id.tvAccountType);
            tvCreationDate = itemView.findViewById(R.id.tvCreationDate);
            btnModify = itemView.findViewById(R.id.btnModify);
            btnRemove = itemView.findViewById(R.id.btnRemove);
        }

        public void bindAccount(final BankAccount account) {
            tvAccountId.setText("ID: " + account.getAccountId());
            tvBalance.setText(String.format("%.2f DH", account.getBalance()));
            tvAccountType.setText(account.getAccountType());
            tvCreationDate.setText("Créé le: " + account.getCreationDate());

            // Couleur selon le type
            if ("COURANT".equals(account.getAccountType())) {
                cardContainer.setCardBackgroundColor(Color.parseColor("#E3F2FD"));
            } else {
                cardContainer.setCardBackgroundColor(Color.parseColor("#F1F8E9"));
            }

            btnModify.setOnClickListener(v -> {
                if (actionListener != null) {
                    actionListener.onModifyAccount(account);
                }
            });

            btnRemove.setOnClickListener(v -> {
                if (actionListener != null) {
                    actionListener.onRemoveAccount(account);
                }
            });
        }
    }

    public interface OnAccountActionListener {
        void onModifyAccount(BankAccount account);
        void onRemoveAccount(BankAccount account);
    }
}
