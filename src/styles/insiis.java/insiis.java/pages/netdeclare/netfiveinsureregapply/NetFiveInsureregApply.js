/**
 * 单位5险网上申报模块
 * @author 周兆巍
 *
 */
    ////////////获取单位信息///////////
	function getOrgInf(response){
		var eab001=document.all.eab001.value;
		document.all.eab001.value=eab001;
		if(eab001!=""){
			 getHistoryApplyInfo(document.all.aaz001.value,getHistoryApplyInfoSuccess,saveFail,true,true);      
		}
	}
	
	////////////////获取单位历史申报信息////////////////////////////////
	var rs;
	function getHistoryApplyInfoSuccess(response){
		if(response.data!=null){
			rs=response;
			odin.confirm("已经申报过，是否进行修改？",doOther2)
		}else{
			var eab001=document.all.eab001.value;
			findOrgInfo(eab001,getOrgInfoSuccess,getOrgInfoFail);
		}
	}
	function doOther2(btn){
		if(btn=="ok"){
			document.all.aab030.value=rs.data.aab030;
			document.all.aae045.value=rs.data.aae045;
			document.all.aae011.value=rs.data.aae011;
			document.all.aae005.value=rs.data.aae005;
			document.all.eac101.value=rs.data.eac101;
			document.all.aae006.value=rs.data.aae006;
			odin.setSelectValue("ezb001",rs.data.ezb001);
			if(rs.data.aae016=='9'){
				odin.setSelectValue("flag",'9');
			}
		}else{
			odin.reset();
		}
	}
	
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInf(rs);
	}
	
	////////////////////////////////////////////////////////////
	function clear(){
		odin.reset();
	}
	
	//////////////////////保存单位5险网上申报/////////////////////////////
	function save(){
		odin.submit(document.netFiveInsureregApplyForm_net,saveSuccess,saveFail);
	}
	
	/////////////////////获取单位信息成功//////////////////////
	function getOrgInfoSuccess(response){
		document.all.aab030.value=response.data.aab030;
		document.all.aae045.value=response.data.aae045;
		document.all.aae006.value=response.data.aae006;
	}
	
	/////////////////////获取单位信息失败////////////////////////////
	function getOrgInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function saveSuccess(response){
		odin.alert("保存成功",doOther);
	}
	function doOther(){
		odin.reset();
	}
	function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();		
	}
    function query(){  	
    }	
    function compute(){}	

