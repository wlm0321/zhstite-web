function setInfo(response){
///	var aac001=document.all.aac001.value;
	
//	seleReceipt(aac001,seleReceiptSucc,null);
	document.all.aae135.value=response.aae135;
	setgrid2();
}
function setgrid2(){
       var sql="select a.aaz341 aaz341f, a.aab301 aab301f,a.aab299 aab299f,a.aae270 aae270f,a.aae405 aae405f,a.aae140 aae140f,a.aic113 aic113f,a.aae173 aae173f,"
       +"a.aae473 aae473f,a.aac028 aac028f,a.aac001 aac001f,a.aac003 aac003f,a.aac004 aac004f,a.aac006 aac006f,a.aac002 aac002f,a.aac010 aac010f,"
       +"a.aab004 aab004f,a.aac007 aac007f,a.aab305 aab305f,a.aac049 aac049f,a.aac032 aac032f,a.aae030 aae030f,a.aae031 aae031f,a.aae201 aae201f,"
       +"a.aae035 aae035f,a.aae011 aae011f,a.aae036 aae036f,a.aic093 aic093f,a.aic089 aic089f,a.aic082 aic082f,a.aic083 aic083f, a.aic084 aic084f,"
       +"a.aic102 aic102f,a.aad109 aad109f,a.aae013 aae013f,lxhlx2 "
 	   +"from Bpt_ic90 a where a.lxhlx2 is not null and not exists(select 1 from bpt_sbpz_ae85 where aac002=a.aac002 and aae270=a.aae270) and aac002='"
 	   +document.all.aae135.value+"'";

 	   odin.loadPageGridWithQueryParams("list2",{querySQL:sql,sqlType:"SQL"});
    }
function setInfo2(grid,rowIndex,event){
	var gridItemStore=Ext.getCmp("list2").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		odin.ext.getCmp('list2').store.data.itemAt(i).set('isselect',false);
		}
	var aa= odin.ext.getCmp('list2').store.data.itemAt(rowIndex);
	aa.set('isselect',true);
//	alert(response.data.aab301);
	document.all.aaz341.value=aa.get("aaz341f");//response.data.aaz341;
	odin.setSelectValue('aab301',aa.get("aab301f"));//response.data.aab301);
	odin.setSelectValue('aab299',aa.get("aab299f"));//response.data.aab299);
	odin.setSelectValue('aae140',aa.get("aae140f"));//response.data.aae140);
	document.all.aae270.value=aa.get("aae270f");//response.data.aae270;
	document.all.aac003.value=aa.get("aac003f");//response.data.aac003;
	document.all.aac002.value=aa.get("aac002f");//response.data.aac002;
	document.all.aae011.value=aa.get("aae011f");//response.data.aae011;
	document.all.aae036.value=aa.get("aae036f");//response.data.aae036;
	document.all.aae013.value=aa.get("aae013f");//response.data.aae013;
	document.all.aac001.value=aa.get("aac001f");
	if(aa.get("lxhlx2")=="T0102"){
		odin.setSelectValue('lxhlx',"T01031");
	}
	if(aa.get("lxhlx2")=="T0403"){
		odin.setSelectValue('lxhlx',"T04041");
	}
	if(aa.get("lxhlx2")=="T0502"){
		odin.setSelectValue('lxhlx',"T05031");
	}
}

function save(){
odin.submit(ReceiptFrom,saveSucc,null);
}
function saveSucc(response){
	alert("保存成功");
}
function saveFail(response){
 alert(response.data);
}
function clear(){
odin.reset();
}
function compute(){}
function query(){}

