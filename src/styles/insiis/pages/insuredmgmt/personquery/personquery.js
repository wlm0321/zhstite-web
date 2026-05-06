var aac001;
var flag=false;
var aae135;
var aac003;
var aac004;
function findPersonInfo(response){
	aac001=response.aac001;
	document.all.aac001.value=aac001;
	aac003=response.aac003;
	aac004=response.aac004;
	aae135=response.aae135;
	flag=true;
	if(response.aac004=='1')
	{
		aac004='男';
	}
	else if(response.aac004=='2')
	{
		aac004='女';
	}
	else
	{
		aac004='性别不明';
	}
	document.all.erweima.src="http://10.82.13.10:8080/DataMatrixLinux/imagetobase.do?name=erweima&aac157='+"+aae135+"+'&aac003='+"+aac003+"+'&aac004='+"+aac004+"+'";
}
//
function getPersonQueryInfo(){
	if(aac001!=null&&aac001!=""){
		getQueryInfo(aac001,getPersonQueryInfoSuccess,null,null);
	}
}

function getPersonQueryInfoSuccess(response){
	flag =response.data;
	if(flag){
		///odin.billPrint("JX01010022",""," aac001 "+aac001,true);
		odin.billPrint("JX01010124",""," aac001 "+aac001,true);
	}else{
		alert('没有此人职工基本养老保险的信息');
	}
}
function printPerson()
{
	if(aac001==''||aac001==null)
	{
		alert('请先进行人员查询！');
		return;
	}
	else
	{
		///alert(aac001)
		var path_s=document.all.erweima.src;
		//var path=window.encodeURIComponent(window.encodeURIComponent(path_s));
		var path=window.encodeURIComponent(path_s);//编码
		//alert(path)
		saveErweima(path,aac001,saveErSucc,saveErfail);
	}
}
function saveErSucc(response)
{
	//odin.alert(response.data);
	odin.billPrint("JX04210018",""," jym "+response.data,true);	
}
function saveErfail(response)
{
	odin.showErrorMessage(respons);
}
function printHistory()
{
	if(aac001==''||aac001==null)
	{
		alert('请先进行人员查询！');
		return;
	}
	else
	{
		var path_s=document.all.erweima.src;		
		var path=window.encodeURIComponent(path_s);//编码
		saveLn(aac001,path,saveLnSucc,saveLnFail);
	}
}
function printHistoryyb()
{   

	if(aac001==''||aac001==null)
	{
		alert('请先进行人员查询！');
		return;
	}
	else
	{//alert("-22-");
		var path_s=document.all.erweima.src;		
		var path=window.encodeURIComponent(path_s);//编码
		saveybLn(aac001,path,saveLnybSucc,saveLnFail);
	}
}

function saveLnybSucc(response)
{
	//odin.alert(response.data);
	odin.billPrint("YB0000008",""," jym "+response.data,true);	
}
function saveLnSucc(response)
{
	///odin.alert(response.data);
	odin.billPrint("JX04210016",""," jym "+response.data,true);	
}
function saveLnFail(response)
{
	odin.showErrorMessage(respons);
}

