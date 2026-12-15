package com.example.cogopractice;

import android.app.Activity;

import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    ArrayList<Animation> anii = new ArrayList<Animation>(); //anii = [instance, instance, ..]
    ArrayList<ImageView> img = new ArrayList<ImageView>();  //img = [instance, ...]


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Animation을 추가(translateanimation) -> 이동
        for(int i=0; i<4; i++) {
            anii.add(new TranslateAnimation(Animation.RELATIVE_TO_PARENT, 0f, Animation.RELATIVE_TO_PARENT, .65f, Animation.ABSOLUTE, 0f, Animation.ABSOLUTE, 0f));    //anii=[instance]
            anii.get(i).setDuration(3000);
            anii.get(i).setFillAfter(true);
            anii.get(i).setRepeatCount(-1);
            anii.get(i).setRepeatMode(Animation.REVERSE);
            anii.get(i).setStartOffset(1000);
        }
        //RotateAnimation
        //Animation rot = new RotateAnimation( ,,,,)
        //회전의 중심이 0,0 일때의 rotateanimation
        anii.add(new RotateAnimation(0,45));
        anii.get(4).setDuration(3000);
        anii.get(4).setFillAfter(true);
        anii.get(4).setRepeatCount(-1);
        anii.get(4).setRepeatMode(Animation.REVERSE);
        anii.get(4).setStartOffset(1000);

        //회전의 중심이 모양의 중심일때
        anii.add(new RotateAnimation(0,360, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f));
        anii.get(5).setDuration(3000);
        anii.get(5).setFillAfter(true);
        anii.get(5).setRepeatCount(-1);
        anii.get(5).setRepeatMode(Animation.REVERSE);
        anii.get(5).setStartOffset(1000);

        //회전의 중심이 모양의 중심일때
        anii.add(new RotateAnimation(0,360, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f));
        anii.get(6).setDuration(3000);
        anii.get(6).setFillAfter(true);
        anii.get(6).setRepeatCount(-1);
        anii.get(6).setRepeatMode(Animation.REVERSE);
        anii.get(6).setStartOffset(1000);

        //movingfl에 대해서 수평이동하기 위한 translateanimation
        anii.add(new TranslateAnimation(Animation.RELATIVE_TO_PARENT, 0f, Animation.RELATIVE_TO_PARENT, .6f, Animation.RELATIVE_TO_PARENT, 0f, Animation.RELATIVE_TO_PARENT, .45f));
        anii.get(7).setDuration(3000);
        anii.get(7).setFillAfter(true);
        anii.get(7).setRepeatCount(-1);
        anii.get(7).setRepeatMode(Animation.REVERSE);
        anii.get(7).setStartOffset(1000);

        LinearInterpolator linear = new LinearInterpolator();
        AccelerateInterpolator acc = new AccelerateInterpolator();
        DecelerateInterpolator dcc = new DecelerateInterpolator();
        AccelerateDecelerateInterpolator adcc = new AccelerateDecelerateInterpolator();

        anii.get(0).setInterpolator(linear);
        anii.get(1).setInterpolator(acc);
        anii.get(2).setInterpolator(dcc);
        anii.get(3).setInterpolator(adcc);

        //회전 애니메이션에 대한 가속도를 지정
        anii.get(4).setInterpolator(linear);
        anii.get(5).setInterpolator(linear);
        anii.get(6).setInterpolator(linear);

        //movingfl에 적용될 애니메이션의 모드
        anii.get(7).setInterpolator(adcc);

        //XML에서 이미지 가져오기
        img.add((ImageView) findViewById(R.id.iv1));
        img.add((ImageView) findViewById(R.id.iv2));
        img.add((ImageView) findViewById(R.id.iv3));
        img.add((ImageView) findViewById(R.id.iv4));
        img.add((ImageView) findViewById(R.id.iv5));
        img.add((ImageView) findViewById(R.id.iv6));
        img.add((ImageView) findViewById(R.id.iv7));

        // 7번째 박스는 movingfl에 꽉차있기(match_parent) 때문에 스케일을 약간 줄여준다
        img.get(6).setScaleX(0.6f);
        img.get(6).setScaleY(0.6f);

        //가져온 이미지가 애니메이션을 시작한다.
        for(int i=0;i<7;i++){
            img.get(i).startAnimation(anii.get(i));
        }

        //movingfl을 xml로부터 가져온다
        FrameLayout movingfl = (FrameLayout)findViewById(R.id.movingfl);
        movingfl.startAnimation(anii.get(7));

//        //Animation을 정의한다
//        Animation ani = new TranslateAnimation(0,800,0,0);
//        //setDuration은 움직이는 시간을 지정(1/1000초)
//        ani.setDuration(3000);
//        //끝난 후 그 자리에 멈춰있음
//        ani.setFillAfter(true);
//        //몇번을 반복할 것인지 (-1은 무한반복)
//        ani.setRepeatCount(-1);
//        //모드
//        ani.setRepeatMode(Animation.REVERSE);
//        // 처음시작 시 delay
//        ani.setStartOffset(1000);

//        // Animation Interpolator를 지정한다
//        LinearInterpolator linear = new LinearInterpolator();
//
//        //interpolator된 instance를 기존 anmation에 접목시키낟
//        ani.setInterpolator(linear);

//        //Animation을 정의한다
//        Animation ani1 = new TranslateAnimation(0,800,0,0);
//        //setDuration은 움직이는 시간을 지정(1/1000초)
//        ani1.setDuration(3000);
//        //끝난 후 그 자리에 멈춰있음
//        ani1.setFillAfter(true);
//        //몇번을 반복할 것인지 (-1은 무한반복)
//        ani1.setRepeatCount(-1);
//        //모드
//        ani1.setRepeatMode(Animation.REVERSE);
//        // 처음시작 시 delay
//        ani1.setStartOffset(1000);
//
//        // Animation Interpolator를 지정한다
//        AccelerateInterpolator acc = new AccelerateInterpolator();
//
//        //interpolator된 instance를 기존 anmation에 접목시키낟
//        ani1.setInterpolator(acc);

//        //XML에서 이미지 가져오기
//        ImageView iv1 = (ImageView) findViewById(R.id.iv1);
//        ImageView iv2 = (ImageView) findViewById(R.id.iv2);
//
//
//        //가져온 이미지가 애니메이션을 시작한다.
//        iv1.startAnimation(anii.get(0));
//        iv2.startAnimation(ani1);
    }
}
