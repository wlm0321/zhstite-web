
	var EN_AXSCER_OPEN                      = 0;
    var EN_AXSCER_SetMoveImageEnablse       = 1;
    var EN_AXSCER_SetPostilEnablse          = 2;
    var EN_AXSCER_SetWaterMarkImageEnablse  = 3;
    var EN_AXSCER_GetScanner                = 4;
    var EN_AXSCER_ChangedShowModle          = 5;
    var EN_AXSCER_GetFileList               = 6;
    var EN_AXSCER_GetCurrentIndexFileName   = 7;
    var EN_AXSCER_DelFileList               = 8;
    var EN_AXSCER_ShowNetworkImages         = 9;
    var EN_AXSCER_SetImageSaveDir           = 10;
    var EN_AXSCER_SetImageSaveFormat        = 11;
    var EN_AXSCER_UploadFile                = 12;
	var ret = null;
    function DemoTest()
    {
        var ret = document.all.TestMfcAtl_Control.AddFun(1300, 550);
        alert(ret);
    }
    function GetObjectName()
    {
        var ret = document.all.TestMfcAtl_Control.GetObjectName();
        alert(ret);
    }
    function InitView()
    {
        document.all.TestMfcAtl_Control.AxScannerInit();
    }
    function CleanAxScanner()
    {
        document.all.TestMfcAtl_Control.AxScannerClean();
    }
    
    //打开影像组件 model:0-扫描模式，1-浏览模式
    function openScanner(model)
    {	
    	if(model==1){
    		ret = document.all.TestMfcAtl_Control.AxScannerOpen(EN_AXSCER_OPEN, "true");
    		
    		ChangedShowModle(model);
    	}else{
    		ret = document.all.TestMfcAtl_Control.AxScannerOpen(EN_AXSCER_OPEN, "true");
    		ChangedShowModle(0);
    	}
      
    }
    //设置图像移动
    function SetMoveImageEnablse()
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_SetMoveImageEnablse, "false");
        alert(ret);
    }
    
    //设置图像的批注的功能
    function SetPostilEnablse()
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_SetPostilEnablse, "false");
        alert(ret);
    }
    
    //加水印
    //function SetWaterMarkImageEnablse()
   // {
   //     var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_SetWaterMarkImageEnablse, "false");
   //     alert(ret);
   // }
    
    //切换影像组件模式：0-扫描模式 ，1-浏览模式
    function ChangedShowModle(model)
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_ChangedShowModle, model);
        return ret;
    }
    
    //返回影像组件所有文件列表
    function GetFileList()
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_GetFileList, "true");
        if(ret.indexOf("/")> 0){
        	ret=ret.replace(new RegExp('/',"gm"),'\\');
        }
        
       	return ret;
    }
    
    //返回当前所选文件
    function GetCurrentIndexFileName()
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_GetCurrentIndexFileName, "true");
        
        return ret;
    }
    
    //组件影像清空
    function DelFileList(filename)
    {
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_DelFileList, filename);
       	return ret;
    }
    
    //影像浏览
    //参数：path-影像http访问路径
    function ShowNetworkImages(path)
    {
        ChangedShowModle(1);
        var ret = document.all.TestMfcAtl_Control.CallAxScanner(EN_AXSCER_ShowNetworkImages,path);
        //alert(ret);
        return ret;
        
    }
   
   
  
    
   	//影像http上传
   	//参数：url-上传响应路径；filepath-上传文件本地路径；param-上传参数：文件名|受理号
    function UploadFile(url,param,callBackFun)
    {
        var filepath = null;
        var filename = null;
        var array = GetFileList().split("|");
		
        
		for (var i=0 ; i< array.length ; i++){
			filepath = array[i];
			filename = filepath.substring(filepath.lastIndexOf('\\') + 1);
			document.all.TestMfcAtl_Control.UploadFile(url, filepath, "false", "param", filename+'|'+param);
		}
		listen();
    }
    
    function test(){
    	alert(123);
    }


