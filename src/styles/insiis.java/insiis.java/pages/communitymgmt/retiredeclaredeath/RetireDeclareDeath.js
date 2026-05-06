/**
 * 退休死亡人员申报模块
 * @author 周兆巍
 */

    ////////////清屏///////////
    function clear(){
    	odin.reset();
    }
    
    function save(){
    	odin.submit(document.retireDeclareDeathForm_comm,saveSuccess,null);
    }
    
    function saveSuccess(response){
    	odin.alert("保存成功!",doOther);
    }
    
    function doOther(){
    	odin.reset();
    }
    
    ////////////////////获取人员街道信息////////////////////
    function getRetirePerson(response){
    	var aac001=response.aac001;
    	document.all.aac001.value=aac001;
    	getRetirePersonInfo(aac001,getRetirePersonInfoSuccess,getRetirePersonInfoFail,true,true);
    }
    
    /////////////////////获取街道信息成功////////////////////////////
    function getRetirePersonInfoSuccess(response){
    	odin.setSelectValue("eaz076",response.data.eaz076);
    	odin.setSelectValue("eab009",response.data.eab009);
    }
    
    ///////////////////获取街道信息失败/////////////////////
    function getRetirePersonInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
	///////////////////变动时间付初值////////////////////////////
	function insertAlc040(){
	 	var alc040=SysParam.sysdate;
        //var time=date.substr(0,4)+"-"+date.substr(4,2)+"-01";
	 	document.all.alc040.value=alc040.format('Y-m-d');
	}	    

