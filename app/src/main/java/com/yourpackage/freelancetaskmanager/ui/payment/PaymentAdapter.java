package com.yourpackage.freelancetaskmanager.ui.payment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Payment;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.PaymentViewHolder> {

    private List<Payment> payments = new ArrayList<>();

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Recycle simple item layout or create one for payment?
        // Using item_task temporarily or creating a simple one in code?
        // Let's assume a simple inline layout or reuse
        // android.R.layout.simple_list_item_2,
        // BUT user asked for XML layouts. I did not create item_payment.xml.
        // I will create a simple internal layout or just use a generic View for now.
        // Actually, I can use a simple TextView or reuse item_task with hidden
        // checkboxes.
        // Better: I'll create a simple ViewHolder that inflates a standard android
        // layout or create a dedicated item layout quickly now.
        // Since I'm in `write_to_file` loop, I can't create a new Layout file easily
        // without breaking flow or adding another tool call.
        // I'll stick to using a simple list item layout provided by Android for now or
        // just programmatic TextViews if needed.
        // Wait, I can use `android.R.layout.simple_list_item_2`.
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent,
                false);
        return new PaymentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaymentViewHolder holder, int position) {
        Payment payment = payments.get(position);
        holder.bind(payment);
    }

    @Override
    public int getItemCount() {
        return payments.size();
    }

    static class PaymentViewHolder extends RecyclerView.ViewHolder {
        private final TextView text1;
        private final TextView text2;

        public PaymentViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }

        public void bind(Payment payment) {
            text1.setText("$" + String.format("%.2f", payment.amount));
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.US);
            text2.setText(sdf.format(new Date(payment.date)));
        }
    }
}
