function tj(){
var aac003=document.all.aac003.value;
var aaz341=document.all.aaz341.value;
var aae270=document.all.aae270.value;
var aac001=document.all.aac001.value;
var aac002=document.all.aac002.value;
var aae030=document.all.aae030.value;
var aae031=document.all.aae031.value;
var aae158=document.all.aae158.value;
var aab301=document.all.aab301.value;
var aab299=document.all.aab299.value;
var flag=document.all.flag.value;
var	lxhlx=document.all.lxhlx.value;
var str=lxhlx+";;";
if(aac003!=null&&aac003!="") str=str+"aac003,"+aac003+";";
if(aaz341!=null&&aaz341!="") str=str+"aaz341,"+aaz341+";";
if(aae270!=null&&aae270!="") str=str+"aae270,"+aae270+";";
if(aac001!=null&&aac001!="") str=str+"aac001,"+aac001+";";
if(aac002!=null&&aac002!="") str=str+"aac002,"+aac002+";";
if(aae030!=null&&aae030!="") str=str+"aae030,"+aae030+";";
if(aae031!=null&&aae031!="") str=str+"aae031,"+aae031+";";
if(aae158!=null&&aae158!="") str=str+"aae158,"+aae158+";";
if(aab301!=null&&aab301!="") str=str+"aab301,"+aab301+";";
if(aab299!=null&&aab299!="") str=str+"aab299,"+aab299+";";
if(flag!=null&&flag!="") str=str+"falg,"+flag+";";
sele(str,selectic89Succ,null);
}
function selectic89Succ(response){
	var AlertQueryLst=response.data;
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array(AlertQueryLst.length);	
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aae270f = AlertQueryLst[i].aae270;
	itemData[i].data.aae405f = AlertQueryLst[i].aae405;
	itemData[i].data.aae140f = AlertQueryLst[i].aae140;
	itemData[i].data.aic113f = AlertQueryLst[i].aic113;
	itemData[i].data.aae173f = AlertQueryLst[i].aae173;
	itemData[i].data.aae473f = AlertQueryLst[i].aae473;
	itemData[i].data.aac028f = AlertQueryLst[i].aac028;
	itemData[i].data.aac001f = AlertQueryLst[i].aac001;
	itemData[i].data.aac003f = AlertQueryLst[i].aac003;
	itemData[i].data.aac004f = AlertQueryLst[i].aac004;
	itemData[i].data.aac006f = AlertQueryLst[i].aac006;
	itemData[i].data.aac002f = AlertQueryLst[i].aac002;
	itemData[i].data.aac010f = AlertQueryLst[i].aac010;
	itemData[i].data.aab004f = AlertQueryLst[i].aab004;
	itemData[i].data.aac007f = AlertQueryLst[i].aac007;
	itemData[i].data.aab305f = AlertQueryLst[i].aab305;
	itemData[i].data.aac049f = AlertQueryLst[i].aac049;
	itemData[i].data.aac032f = AlertQueryLst[i].aac032;
	itemData[i].data.aae030f = AlertQueryLst[i].aae030;
	itemData[i].data.aae031f = AlertQueryLst[i].aae031;
	itemData[i].data.aae201f = AlertQueryLst[i].aae201;
	itemData[i].data.aae035f = AlertQueryLst[i].aae035;
	itemData[i].data.aae011f = AlertQueryLst[i].aae011;
	itemData[i].data.aae036f = AlertQueryLst[i].aae036;
	itemData[i].data.aic093f = AlertQueryLst[i].aic093;
	itemData[i].data.aic089f = AlertQueryLst[i].aic089;
	itemData[i].data.aic082f = AlertQueryLst[i].aic082;
	itemData[i].data.aic083f = AlertQueryLst[i].aic083;
	itemData[i].data.aic084f = AlertQueryLst[i].aic084;
	itemData[i].data.aic102f = AlertQueryLst[i].aic102;
	itemData[i].data.aad019f = AlertQueryLst[i].aad109;
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;
	itemData[i].data.flagf = i+"|"+AlertQueryLst[i].flag;
	itemData[i].data.ic91 = AlertQueryLst[i].ic91;
	itemData[i].data.ic91baowen = AlertQueryLst[i].ic91baowen;
	itemData[i].data.ic90baowen = AlertQueryLst[i].baowen;
	//alert(AlertQueryLst[i].aac003);
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
}
function ywcl(flagf){

var strs=flagf.split("|");
var aa=strs[0];
var data=Ext.getCmp("list1").store.data.itemAt(aa);
if(data.get("aab301f")=='330499'){
if(strs[1]=="0"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01011";
		return "<input type='button' value='撤销' onclick='revoke1("+aa+")'/>";}
	if(strs[1]=="1"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01021";
		return "<input type='button' value='申请撤销' onclick='revoke2("+aa+")'/>";}
	if(strs[1]=="2"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01031";
		//return "<input type='button' value='确认撤销' onclick='print("+aa+")'/><input type='button' value='拒绝业务' onclick='print("+aa+")'/>";
		return '我方已申请撤销';
		}
	if(strs[1]=="3"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "我方业务已撤销";		
		}
	if(strs[1]=="4"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "我方业务已拒绝";		
		}	
		}
if(data.get("aab301f")!='330499'){
	if(strs[1]=="0"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01011";
		//return "<input type='button' value='撤销' onclick='print("+aa+")'/>";
		return "未下载 <input type='button' value='业务拒绝' onclick='refuse1("+aa+")'/>";
		}
	if(strs[1]=="1"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01021";
		return "<input type='button' value='业务拒绝' onclick='refuse1("+aa+")'/><input type='button' value='业务办结' onclick='receipt1("+aa+")'/>";}
	if(strs[1]=="2"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01031";
		return "<input type='button' value='确认撤销' onclick='revoke3("+aa+")'/><input type='button' value='业务办结' onclick='receipt1("+aa+")'/><input type='button' value='拒绝业务' onclick='refuse1("+aa+")'/>";}
	if(strs[1]=="3"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "他方业务已撤销";		
		}
	if(strs[1]=="4"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "他方业务已拒绝";		
		}	
	}
}
function receipt1(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
	var lxhlx=document.all.lxhlx.value;
	if(lxhlx=='T0102') lxhlx="T01031";
	if(lxhlx=='T0403') lxhlx="T04041";
	if(lxhlx=='T0502') lxhlx="T05031";
	var strs=aa.get("aae270f")+"|"+aa.get('aab301f')+"|"+aa.get("aae140f")+"|"+aa.get("aac001f")+"|"+aa.get("aac003f")+"|"+aa.get("aac002f")+"|"+lxhlx;
	receipt(strs,revokeSucc,null);
}
function revoke1(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+lxhlx+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
		strs=strs+"C01011|"+bb;
	revoke(strs,revokeSucc,null);
}
function revoke2(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+lxhlx+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
		strs=strs+"C01021|"+bb;
	revoke(strs,revokeSucc,null);
}
function revoke3(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+lxhlx+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
		strs=strs+"C01031|"+bb;
	revoke(strs,revokeSucc,null);
}
function refuse1(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab301f')+"|"+lxhlx+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
		strs=strs+"C02011|"+bb;
	refuse(strs,revokeSucc,null);
}
function revokeSucc(response){
	alert(response.data);
}
function expPersonInfo(){
}
function download(rowIndex,colIndex,dataIndex,grid){
var gridItemStore=Ext.getCmp("list1").store;
var	lxhlx=document.all.lxhlx.value;
var check="";
var str1="";
for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('isselect')==true){
		var aa=gridItemStore.data.itemAt(i);
		check=check+aa.get("ic90baowen")+";#"+aa.get('ic91baowen')+";&";
		str1=str1+aa.get("aac001f")+","+aa.get("aac002f")+","+aa.get("aac003f");		
	}}
	document.all.str1.value=str1;
	document.all.str.value=check;
	//down(check,downSucc,null);
	save();
	}
function save(){
   odin.submit(InformationDownForm,saveSucc,null);
}
function saveSucc(response){
	alert("保存成功");
}
function downSucc(response){
alert(response.data);
}
function seleAll(){
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',true);
			}
			}
}
function showwin(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
test=grid.store.data.itemAt(rowIndex);
var rs=window.showModalDialog(contextPath+"/pages/transfer/normal/Information/InformationWin.jsp?",test,"help:no;status:no;dialogWidth:300;dialogHeight:400");
}
function query(){}
function clear(){}
function compute(){}

