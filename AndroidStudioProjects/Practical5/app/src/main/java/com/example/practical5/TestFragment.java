package com.example.practical5;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
    public class TestFragment extends Fragment {

        @Override
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            Log.d("ABCDEFG","onActivityCreated");
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

            View v = inflater.inflate(R.layout.fragment_test, container, false);
            Log.d("ABCDEFG","onCreateView");

            return v;
        }

        @Override
        public void onDestroy() {
            super.onDestroy();
            Log.d("ABCDEFG","onDestroy");
        }

        @Override
        public void onDestroyView() {
            super.onDestroyView();
            Log.d("ABCDEFG","onDestroyView");
        }

        @Override
        public void onDetach() {
            super.onDetach();
            Log.d("ABCDEFG","onDetach");
        }
        @Override
        public void onPause() {
            super.onPause();
            Log.d("ABCDEFG","onPause");
        }

        @Override
        public void onResume() {
            super.onResume();
            Log.d("ABCDEFG","onResume");
        }

        @Override
        public void onStart() {
            super.onStart();
            Log.d("ABCDEFG","onStart");
        }
        @Override
        public void onStop() {
            super.onStop();
            Log.d("ABCDEFG","onStop");
        }

    }