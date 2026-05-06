/**
 * 模块:失业登记变更
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:修改登记信息，录入变更信息
 */

/**
检索人员信息
*/
	

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}  
	

function retrieveArchiveInfo(response){
		var aac001=response.aac001;	   
		odin.formClear(document.UnemploymentRegAlterForm);
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			retrieveArchive(aac001,retrieveArchiveSuccess,doFail);
		}
} 	
/*
检索成功
*/
function retrieveArchiveSuccess(response){
	if(response.data.ejc005=='1'){
		if(!confirm("该人员为登记注销状态，是否继续")){
			odin.reset();
		}
	}
	document.all.eac053.value=response.data.eac053;
	document.all.ejc001.value=response.data.ejc001;
	document.all.ajc092.value=response.data.ajc092;  
	document.all.ajc090.value=odin.Ajax.formatDate(response.data.ajc090);
	document.all.ejc006.value=response.data.ejc006;
	document.all.aaz001.value=response.data.aaz001;
	document.all.aab001.value=response.data.aab001;
	aab001Change();
	document.all.aae005.value=response.data.aae005; 
	document.all.aae007.value=response.data.aae007;
	document.all.ajc059.value=response.data.ajc059;
	document.all.aae006.value=response.data.aae006;
	document.all.aae013.value=response.data.aae013;
	
	document.all.eae007.value=response.data.eae007;
	document.all.eae008.value=response.data.eae008;
	document.all.ajc097.value=response.data.ajc097;
	
	
	
	odin.setSelectValue("aae116",response.data.aae116); 
	odin.setSelectValue("ejc004",response.data.ejc004); 
	odin.setSelectValue("ajc093",response.data.ajc093); 
	odin.setSelectValue("ejc005",response.data.ejc005);
	
	odin.setSelectValue("ejc013",response.data.ejc013); 
	odin.setSelectValue("eab036",response.data.eab036); 
	eab036Change();
	//odin.setSelectValue("eab037",response.data.eab037);
}
/*
校验失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

/*
保存

*/
function save()
{
 	odin.submit(document.UnemploymentRegAlterForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess()
{
	alert("修改成功");
	odin.reset();
}
function ajc090Date(obj){
	var ajc090=document.all.ajc090.value;
	if(controlDate(obj,ajc090.length)==false){
		document.all.ajc090.value="";
	}
	
}
//检索失业证号是否已经存在
function checkEjc001Info(){
	var ejc001=document.all.ejc001.value;
	checkEjc001(ejc001,checkEjc001Succ,doFail);
}
function checkEjc001Succ(response){
	if(response.data){
		alert("该失业证号在库里已经存在，请重新输入");
	}
}
//获取失业证号
function ejc004Change(){  
 var ejc004 = document.all.ejc004.value;
 getEjc001(ejc004,getEjc001Succ,doFail);
}

function getEjc001Succ(response){
	document.all.ejc001.value=response.data;
}
//检查该人是否在待遇享受期内
function ejc005Change(){
	if(document.all.ejc005.value==1){
		document.all.enjoy.value="1";   //注销
		var aac001=document.all.aac001.value;
		checkEnjoy(aac001,checkEnjoySucc,doFail);
		
	}else{
		document.all.enjoy.value="0";   //有效
	}
	
}
function checkEnjoySucc(response){
	if(response.data){
		alert("该失业人员还在待遇享受期内");
	}
}

	function eab036Change(){
		var eab036 = document.all.eab036.value;
		filter="aaa105='"+eab036+"'";
		odin.loadDataForSelectStore('eab037','EAB037',null,filter);
		odin.setSelectValue("eab037","");
	}
	
function query(){}
function clear(){}
function compute(){}


	
	function eae008Change(){
		var eae007=document.all.eae007.value;
		var eae008=document.all.eae008.value;
		var ajc097=document.all.ajc097.value;
		
		var bt=(eae008.substr(0,4)*12+Number(eae008.substr(5,2)))-(eae007.substr(0,4)*12+Number(eae007.substr(5,2)));
		
//		if((eae008-eae007)>(Number(ajc097)-1)){
//			alert("待遇享受终止年月超过范围");
//			document.all.eae008.value="";
//		}else if(eae008<eae007){
//			alert("终止年月小于开始年月");
//			document.all.eae008.value="";
//		}else if((eae008-eae007)<(Number(ajc097)-1)){
//			alert("待遇享受终止年月超过范围");
//			document.all.eae008.value="";
//		}	

		if(bt>(Number(ajc097)-1)){
			alert("待遇享受终止年月超过范围");
			document.all.eae008.value="";
		}else if(eae008<eae007){
			alert("终止年月小于开始年月");
			document.all.eae008.value="";
		}else if(bt<(Number(ajc097)-1)){
			alert("待遇享受终止年月超过范围");
			document.all.eae008.value="";
		}	
		
	}

