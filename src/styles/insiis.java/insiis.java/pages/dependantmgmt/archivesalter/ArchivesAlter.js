/**
 * 模块:供养档案变更
 * 作者 郭文峰
 * 时间:2008-3-18
 *功能:检查能否享受该待遇，录入变更信息
 */

/**
检索能否享受待遇
*/
function retrieveArchiveInfo(response){
		var aac001=response.aac001;	   
		odin.formClear(document.DependantmgmtArchivesAlterForm);
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			retrieveDependantArchive(aac001,retrieveDependantArchiveSuccess,doFail);
		}
} 	
/*
能享受待遇
*/
function retrieveDependantArchiveSuccess(response){
	document.all.eae007.value=response.data.eae007;
	if(response.data.eae008==0){
		document.all.eae008.value="";
	}else{
		document.all.eae008.value=response.data.eae008;
	}
	document.all.aae008.value=response.data.aae008;
	document.all.aae010.value=response.data.aae010;
	document.all.eac014.value=response.data.eac014;
	document.all.eac015.value=response.data.eac015;  
	document.all.eac016.value=response.data.eac016;
	document.all.aae013.value=response.data.aae013;	
	document.all.aaz001.value=response.data.aaz001;	
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	
	document.all.eae003.value=response.data.eae003;	
	var eae003 = response.data.eae003;
	odin.loadDataForSelectStore('eac049','EAC049',null,"aaa105='"+eae003+"'");
	
	document.all.aae005.value=response.data.aae005; 
	//document.all.eac101.value=response.data.eac101;
	document.all.aae006.value=response.data.aae006;
	document.all.aae007.value=response.data.aae007;
	
	document.all.eaz049.value=response.data.eaz049;
	document.all.aae009.value=response.data.aae009;
	odin.setSelectValue("eac049",response.data.eac049);
	odin.setSelectValue("aae144",response.data.aae144);
	odin.setSelectValue("aic333",response.data.aic333);
	odin.setSelectValue("aae008",response.data.aae008); 
	odin.setSelectValue("aae145",response.data.aae145); 
}
/*
校验失败
*/
function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
/*
保存

*/
function save(){
 	odin.submit(document.DependantmgmtArchivesAlterForm,doSuccess,doFail);
}
/*
提交数据并保存,审批成功

*/
function doSuccess(){
	odin.alert("修改成功",refresh);
	
}
/*
刷新
*/
function refresh(){
	odin.reset();
}
function query(){
	
}
function clear(){
	
}
function compute(){
	
}

