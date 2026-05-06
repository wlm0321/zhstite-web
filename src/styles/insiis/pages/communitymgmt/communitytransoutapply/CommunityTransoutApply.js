/**
 * 社区转移管理（转出）模块
 * @author 周兆巍
 */
 
    ////////////清屏///////////
    function clear(){
    	odin.reset();
    }
    
    function save(){
    	document.all.aae013.value=document.all.aae013_2.value;
    	odin.submit(document.communityTransoutApplyForm_comm,saveSuccess,null);
    }
    
    function saveSuccess(response){
    	odin.alert("保存成功!",doOther);
    }
    
    function doOther(){
    	odin.reset();
    }
    
    function getTransinPerson(response){
    	var aac001=response.aac001;
    	document.all.aac001.value=aac001;
    	getTransinPersonInfo(aac001,getTransinPersonInfoSuccess,getTransInEventInfoFail,true,true);
    	getTransInEventInfo(aac001,getTransInEventInfoSuccess,getTransInEventInfoFail,true,true);
    }
    
    function getTransinPersonInfoSuccess(response){
    	odin.setSelectValue("eab009_old",response.data.eab009);
    	odin.setSelectValue("eaz076_old",response.data.eaz076);    	
    }
    
    function getTransInEventInfoSuccess(response){
    	odin.setSelectValue("eab009",response.data.eab009);
    	odin.setSelectValue("eaz076",response.data.eaz076);
    	document.all.aae013_2.value=response.data.aae013;
    	var time=""+response.data.aae035;
    	document.all.aae035_in.value=time.substr(0,4)+"-"+time.substr(5,2)+"-"+time.substr(6,2);
    }
    
    function getTransInEventInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    //////////////////根据变动类型过滤变动原因////////////////////
	function filterEaz076(){
	   var eab009=document.all.eab009.value;
	   odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
	}     
	
	function insertAae035(){
	 	var aae035=SysParam.sysdate;
        //var time=date.substr(0,4)+"-"+date.substr(4,2)+"-01";
	 	document.all.aae035.value=aae035.format('Y-m-d');		
	}

