package com.example.a20210820_choiyein

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.example.a20210820_choiyein.databinding.ActivityMainBinding // 1. 바인딩 클래스 import

class MainActivity : AppCompatActivity() {

    // 2. 모든 뷰 변수 선언을 binding 변수 하나로 대체
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 3. 뷰 바인딩으로 레이아웃 설정
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "안드로이드 사진 보기"

        // '시작함' 스위치의 상태 변경 리스너를 설정합니다.
        // 4. 모든 뷰의 접근을 'binding.'으로 변경
        binding.switchStart.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // 스위치가 켜지면 숨겨뒀던 모든 위젯들을 보이게 합니다.
                binding.contentGroup.visibility = View.VISIBLE
            } else {
                // 스위치가 꺼지면 모든 위젯들을 숨기고 초기화합니다.
                binding.contentGroup.visibility = View.INVISIBLE
                binding.rdoGroup.clearCheck() // 라디오 버튼 선택 해제
                binding.imgAndroid.setImageResource(0) // 이미지 초기화
            }
        }

        // 라디오 그룹의 선택 변경 리스너를 설정합니다.
        binding.rdoGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rdo_oreo -> binding.imgAndroid.setImageResource(R.drawable.oreo)
                R.id.rdo_pie -> binding.imgAndroid.setImageResource(R.drawable.pie)
                R.id.rdo_q -> binding.imgAndroid.setImageResource(R.drawable.q10)
            }
        }

        // '종료' 버튼의 클릭 리스너를 설정합니다.
        binding.btnExit.setOnClickListener {
            finish() // 현재 액티비티(앱)를 종료합니다.
        }

        // '처음으로' 버튼의 클릭 리스너를 설정합니다.
        binding.btnReset.setOnClickListener {
            // 스위치를 끄고, 라디오 버튼 선택을 해제하며, 이미지를 초기화합니다.
            binding.switchStart.isChecked = false
            binding.rdoGroup.clearCheck()
            binding.imgAndroid.setImageResource(0)
        }
    }
}