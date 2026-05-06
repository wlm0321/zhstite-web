function tj(){
var aac003=document.all.aac003.value;
var aaz341=document.all.aaz341.value;
var aac004=document.all.aac004.value;
var aae140=document.all.aae140.value;
var aac002=document.all.aac002.value;
var aaz345=document.all.aaz345.value;
var lxhlx=document.all.lxhlx.value;
if(lxhlx==null||lxhlx==""||lxhlx==" ") {alert("请选择业务类型");return;}
var aae158=document.all.aae158.value;
var aab301=document.all.aab301.value;
var aab299=document.all.aab299.value;
var flag=document.all.flag.value;
var str=lxhlx+"| ";
if(aac003!=null&&aac003!="") str=str+"aac003,"+aac003+";";
if(aaz341!=null&&aaz341!="") str=str+"aaz341,"+aaz341+";";
if(aaz345!=null&&aaz345!="") str=str+"aaz345,"+aaz345+";";
if(aae140!=null&&aae140!="") str=str+"aae140,110;";
if(aac002!=null&&aac002!="") str=str+"aac002,"+aac002+";";
if(aae158!=null&&aae158!="") str=str+"aae158,"+aae158+";";
if(aab301!=null&&aab301!="") str=str+"aab301,"+aab301+";";
if(aab299!=null&&aab299!="") str=str+"aab299,"+aab299+";";
if(flag!=null&&flag!="") str=str+"falg,"+flag+";";
seleAe86(str,selectAe86Succ,selectAe86Fail);
}
function selectAe86Succ(response){
	var AlertQueryLst=response.data;
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array(AlertQueryLst.length);	
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aaz345f = AlertQueryLst[i].aaz345;
	itemData[i].data.aae803f = AlertQueryLst[i].aae803;
	itemData[i].data.aae186f = AlertQueryLst[i].aae186;
	itemData[i].data.aae011f = AlertQueryLst[i].aae011;
	itemData[i].data.aae036f = AlertQueryLst[i].aae036;
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;
	itemData[i].data.ae86baowen = AlertQueryLst[i].ae86baowen;
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
}
function selectAe86Fail(){
}
function download(rowIndex,colIndex,dataIndex,grid){
var gridItemStore=Ext.getCmp("list1").store;
//var kind=document.all.kind.value;
var check="";//kind+";";
var saveData=new Array();
var j=0;
var rizhi="";
for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('isselect')==true){
//		var aa=gridItemStore.data.itemAt(i);
//		check=check+aa.get("ae86baowen")+"\n";	
		saveData[j]={};
		for(k in gridItemStore.data.itemAt(i).data){
			saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
			if(k=="aac002f"){
			
				rizhi=rizhi+"身份证:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aac003f"){
				rizhi=rizhi+"姓名:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			
		}
		j++;		
	}}
//	alert(check);
//	document.all.str.value=check;
//	downAe86(check,downSucc,null);
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
    document.all.str2.value=store;
    document.all.str.value=rizhi;
	save();
	}
function save(){
   odin.submit(RevokeDownForm,saveSucc,null);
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
function clear(){
odin.reset();
}
function compute(){}
function query(){}

