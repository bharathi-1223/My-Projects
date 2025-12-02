package Task_03_Hometask_Strategy_pattern;

import CameraApp.BasicCameraApp;
import CameraApp.CameraPlusApp;
import CameraApp.PhoneCameraApp;
import Photosharing.EmailShare;
import Photosharing.SocialMediaShare;
import Photosharing.TextShare;

public class CameraAppTest {

	public static void main(String[] args) {
		PhoneCameraApp basicApp = new BasicCameraApp();
		basicApp.takePhoto();
		basicApp.editPhoto();
		basicApp.savePhoto();
		
		basicApp.setShareStrategy(new TextShare());
		basicApp.savePhoto();
		
		basicApp.setShareStrategy(new EmailShare());
		basicApp.sharePhoto();
		
		basicApp.setShareStrategy(new SocialMediaShare());
		basicApp.sharePhoto();
		
		System.out.println();
		
		PhoneCameraApp plusApp= new CameraPlusApp();
		plusApp.takePhoto();
		plusApp.editPhoto();
		plusApp.savePhoto();
		
		plusApp.setShareStrategy(new SocialMediaShare());
		plusApp.sharePhoto();
	}

}
