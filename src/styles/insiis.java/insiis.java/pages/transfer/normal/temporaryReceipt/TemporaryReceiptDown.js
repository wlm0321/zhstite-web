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
var str="";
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
seleIC94(str,selectic94Succ,null);
}
function selectic94Succ(response){
	var AlertQueryLst=response.data;
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array(AlertQueryLst.length);	
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aae270f = AlertQueryLst[i].aae270;
	itemData[i].data.aac001f = AlertQueryLst[i].aac001;
	itemData[i].data.aac003f = AlertQueryLst[i].aac003;
	itemData[i].data.aac004f = AlertQueryLst[i].aac004;
	itemData[i].data.aac002f = AlertQueryLst[i].aac002;
	itemData[i].data.aae009f = AlertQueryLst[i].aae009;
	itemData[i].data.aac080f = AlertQueryLst[i].aac080;
	itemData[i].data.aac155f = AlertQueryLst[i].aac155;
	itemData[i].data.aac078f = AlertQueryLst[i].aac078;
	itemData[i].data.aae005f = AlertQueryLst[i].aae005;
	itemData[i].data.aae011f = AlertQueryLst[i].aae011;
	itemData[i].data.aae036f = AlertQueryLst[i].aae036;
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;
	itemData[i].data.flagf = i+"|"+AlertQueryLst[i].flag;
	itemData[i].data.ic94baowen = AlertQueryLst[i].ic94baowen;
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
		return "我方业务被已拒绝";		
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
		return "<input type='button' value='业务拒绝' onclick='refuse1("+aa+")'/>";}
	if(strs[1]=="2"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01031";
		return "<input type='button' value='确认撤销' onclick='revoke3("+aa+")'/><input type='button' value='拒绝业务' onclick='refuse1("+aa+")'/>";}
	if(strs[1]=="3"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "他方业务已撤销";		
		}
	if(strs[1]=="4"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C02011";
		return "他方业务被拒绝";		
		}	
	}
}

function revoke1(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
//	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+"T0402"+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
		strs=strs+"C01011|"+bb;
		alert(strs);
	revoke(strs,revokeSucc,null);
}
function revoke2(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
//	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+"T0402"+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
	if(bb==1){
		strs=strs+"C01021|"+bb;
	}
	revoke(strs,revokeSucc,null);
}
function revoke3(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
//	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab299f')+"|"+"T0402"+"|";
	var bb=aa.get("flagf").split("|")[1];
	var cc=aa.get("flagf").split("|")[0];
	if(bb==2){
		strs=strs+"C01031|"+bb;
	}
	revoke(strs,revokeSucc,null);
}
function refuse1(i){
	var aa=Ext.getCmp("list1").store.data.itemAt(i);
//	var lxhlx=document.all.lxhlx.value;
	var strs=aa.get("aaz341f")+"|"+aa.get('aab301f')+"|"+"T0402"+"|";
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
var check="";
var saveData=new Array();
var j=0;
var rizhi="";
for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('isselect')==true){
//		var aa=gridItemStore.data.itemAt(i);
//		check=check+aa.get("ic94baowen")+"\n";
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
	//downIC94(check,downSucc,null);
//	document.all.str.value=check;
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
    document.all.str2.value=store;
    document.all.str.value=rizhi;
	save();
	}
function save(){
   odin.submit(TemporaryReceiptDownForm,saveSucc,null);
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

