/**
 * 异地转入联系函登记模块
 * @author 周兆巍
 *
 */
 
    //////////////////桌面清屏/////////////////
	function clear()
	{
       	odin.reset();	
	}
	
	/////////////////保存异地转入信息////////////////////////
	function save(){
		odin.submit(document.transinWarrantRegForm_ins,saveSuccess,saveFail);
	}
	
	///////////////////////保存成功////////////////////////////////
	var rs;
	function saveSuccess(response){	
		rs=response;
		odin.alert("保存成功",doOther2);	
	}
	
	function doOther2(){
		odin.billPrint("YW01010041","","AAZ002 "+rs.data,true);
		odin.reset();
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
		return false;
		//odin.reset();
	}
	
	/////////////////////获取人员的异地转入登记信息/////////////////////////////////
	function getTransinWarrantRegInfo(rs){
		var aac001=rs.aac001;
		document.all.aac001.value=aac001;
		document.all.aae135.value=rs.aae135;
		document.all.aac003.value=rs.aac003;
		if(aac001!=null&&aac001!=""){
			getPersonTransinWarrantInfo(aac001,getPersonTransinWarrantInfoSuccess,failfun,true,true);
		}
	}
	
	function getPersonTransinWarrantInfoSuccess(response){
		if(response.data!=""){
			odin.confirm(document.all.aac003.value+"已经有做过转入函登记，分别是："+response.data+"是否继续？",doOther);
		}
	}
	
	/////////////////////返回失败信息///////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	///////////////////////////////////////////////
	function doOther(btn){
		if(btn!="ok"){
			odin.reset();
		}
	}
	
	/////////////////////获取社保账户ID///////////////////////
	function changeAae140qiye(){
		var aae140qiye=document.all.aae140qiye.value;
		var filter = "";
		var ead014qiye = "";
		switch(aae140qiye){
			case "10" : filter=" aaa102 = '51'"; ead014qiye ="51";break;
			default   : filter=" aaa102 = '241'";ead014qiye ="241";
			
		}
	    odin.loadDataForSelectStore('ead014qiye','EAD014',null,filter);
	    odin.setSelectValue('ead014qiye',ead014qiye);
	}
    function changeAae140jiguan(){
		var aae140jiguan=document.all.aae140jiguan.value;
		var filter = "";
		var ead014jiguan = "";
		switch(aae140jiguan){
			case "11" : filter=" aaa102 in ('50','102')";ead014jiguan ="102";break;
			default   : filter=" aaa102 = '241'";ead014jiguan ="241";
			
		}
	    odin.loadDataForSelectStore('ead014jiguan','EAD014',null,filter);
	    odin.setSelectValue('ead014jiguan',ead014jiguan);
	}
	function changeAae140yiliao(){
		var aae140yiliao=document.all.aae140yiliao.value;
		var filter = "";
		var ead014yiliao = "";
		switch(aae140yiliao){
			default   : filter=" aaa102 = '241'";ead014yiliao ="241";
		}
	    odin.loadDataForSelectStore('ead014yiliao','EAD014',null,filter);
	    odin.setSelectValue('ead014yiliao',ead014yiliao);
	}
	
	////////////////////获取社保账户ID回调成功/////////////////////////
//	function getCommunityBulwarkAccountSuccess(response){
//		odin.reSetSelectData('ead014',response.data);  	
//		odin.setSelectValue('ead014',response.data[0].value);
//		alert(response.data[0].key);
//	}
	
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        OrgIntelligentSearch();
    }
    
    function query(){  	
    }	
    function compute(){}	
	
	
	
	

