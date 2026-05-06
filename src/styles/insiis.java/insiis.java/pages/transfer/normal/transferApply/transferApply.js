function tj(){
var aac003=document.all.aac003.value;
var aaz341=document.all.aaz341.value;
var aae408=document.all.aae408.value;
var aac001=document.all.aac001.value;
var aac002=document.all.aac002.value;
var aae030=document.all.aae030.value;
var aae031=document.all.aae031.value;
var aae158=document.all.aae158.value;
var aab301=document.all.aab301.value;
var aab299=document.all.aab299.value;
var lxhlx=document.all.lxhlx.value;
var str=lxhlx+";;";
if(aac003!=null&&aac003!="") str=str+"aac003,"+aac003+";";
if(aaz341!=null&&aaz341!="") str=str+"aaz341,"+aaz341+";";
if(aae408!=null&&aae408!="") str=str+"aae408,"+aae408+";";
if(aac001!=null&&aac001!="") str=str+"aac001,"+aac001+";";
if(aac002!=null&&aac002!="") str=str+"aac002,"+aac002+";";
if(aae030!=null&&aae030!="") str=str+"aae030,"+aae030+";";
if(aae031!=null&&aae031!="") str=str+"aae031,"+aae031+";";
if(aae158!=null&&aae158!="") str=str+"aae158,"+aae158+";";
if(aab301!=null&&aab301!="") str=str+"aab301,"+aab301+";";
if(aab299!=null&&aab299!="") str=str+"aab299,"+aab299+";";
selectIC87(str,selectic87Succ,null);
}
function selectic87Succ(response){
	var AlertQueryLst=response.data;
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array(AlertQueryLst.length);	
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aae408f = AlertQueryLst[i].aae408;
	if(AlertQueryLst[i].aae140!=null){
	if(AlertQueryLst[i].aae140=='110'){
	    itemData[i].data.aae140f ='10';
	}else if(AlertQueryLst[i].aae140=='120'){
		itemData[i].data.aae140f ='11';
	}else if(AlertQueryLst[i].aae140=='150'){
	    itemData[i].data.aae140f ='14';
	}else{
	itemData[i].data.aae140f=AlertQueryLst[i].aae140;
	}
	}
    
    if(AlertQueryLst[i].aae241!=null){
	if(AlertQueryLst[i].aae241=='110'){
	    itemData[i].data.aae241f ='10';
	}else if(AlertQueryLst[i].aae241=='120'){
		itemData[i].data.aae241f ='11';
	}else if(AlertQueryLst[i].aae241=='150'){
	    itemData[i].data.aae241f ='14';
	}else{
	itemData[i].data.aae241f=AlertQueryLst[i].aae241;
	}
	}
	itemData[i].data.aac001f = AlertQueryLst[i].aac001;
	itemData[i].data.aac003f = AlertQueryLst[i].aac003;
	itemData[i].data.aac004f = AlertQueryLst[i].aac004;
	itemData[i].data.aac002f = AlertQueryLst[i].aac002;
	itemData[i].data.aac010f = AlertQueryLst[i].aac010;
	itemData[i].data.aab300f = AlertQueryLst[i].aab300;
	itemData[i].data.aae006f = AlertQueryLst[i].aae006;
	itemData[i].data.aae007f = AlertQueryLst[i].aae007;
    itemData[i].data.aae005f = AlertQueryLst[i].aae005;
	itemData[i].data.aae036f = AlertQueryLst[i].aae036;
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;
	itemData[i].data.aae158f= AlertQueryLst[i].aae158;
    itemData[i].data.flagf = i+"|"+AlertQueryLst[i].aae158;// AlertQueryLst[i].ywcl;

	
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
}

function clear(){
	odin.reset();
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

function download(rowIndex,colIndex,dataIndex,grid){
var gridItemStore=Ext.getCmp("list1").store;
var lxhlx=document.all.lxhlx.value;
var check="";//lxhlx+";;";
var saveData=new Array();
var j=0;
var rizhi="";
for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('isselect')==true){
	/*	var aa=gridItemStore.data.itemAt(i);
		check=check+aa.get("aaz341f")+"|"+aa.get('aab301f')+"|"+aa.get('aab299f')+"|"+aa.get('aae270f')+
		"|"+aa.get('aae140f')+"|"+aa.get('aac001f')+"|"+aa.get('aac003f')+"|"+aa.get('aac004f')+"|"+
		aa.get('aac002f')+"|"+aa.get('aae009f')+"|"+aa.get('aac080f')+"|"+aa.get('aac155f')+"|"+aa.get('aac078f')
		+"|"+aa.get('aae006f')+"|"+aa.get('aae007f')+"|"+aa.get('aae005f')+"|"+aa.get('aae011f')+"|"+
		aa.get('aae036f')+"|"+aa.get('aae013f')+"\n";
		*/
//		saveData[j]=gridItemStore.data.itemAt(i);
//		saveData[j]=deepCopy(gridItemStore.data.itemAt(i));
		saveData[j]={};
		for(k in gridItemStore.data.itemAt(i).data){
			saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
			if(k=="aac002f"){
			
				rizhi=rizhi+"身份证:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aac003f"){
				rizhi=rizhi+"姓名:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aae007f"){
				rizhi=rizhi+"对方邮政编码:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aae005f"){
				rizhi=rizhi+"联系电话:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aab300f"){
				rizhi=rizhi+"社保机构名称:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aae006f"){
				rizhi=rizhi+"社保机构地址:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			if(k=="aab301f"){
				rizhi=rizhi+"行政区划代码:"+gridItemStore.data.itemAt(i).data[k]+";";
			}
			
		}
		j++;
	}}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
    document.all.str2.value=store;
    document.all.str.value=rizhi;
	 save();
	}
	
	function expPersonInfo(){
}
function save(){
   odin.submit(transferApplyForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("下载成功");
	odin.reset();
}

function saveFail(response){
   alert("下载失败");
   odin.reset();
}

function ywcl(flagf){

var strs=flagf.split("|");
var aa=strs[0];
var data=Ext.getCmp("list1").store.data.itemAt(aa);
if(data.get("aab301f")!='330499'){
	if(strs[1]=="0"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01011";
		//return "<input type='button' value='撤销' onclick='print("+aa+")'/>";
		return "未下载";
		}
	if(strs[1]=="1"){
		//baowen=strs[0]+"|"+strs[1]+"|"+lxhlx+"|C01021";
		return "已下载";}
	}
}

