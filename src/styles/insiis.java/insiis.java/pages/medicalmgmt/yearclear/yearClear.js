var temp=0;//用于当险种是全部是对grid的行控制
var clflag="0";//处理标志
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}

function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
var aka018;

function aae001Change(){
	var aae001 = document.all.aae001.value;
	if(aae001.length != 4){
		odin.alert("请输入正确格式的年度！例如：2020"); 
		document.all.aae001.value = "";
		return;
	}
}

//查询
function onQuery(){
	aka018=document.all.aka018.value;
	var queryDTO = {};
	queryDTO.ake056_bg = document.all.ake056_bg.value;
	queryDTO.ake056_ed = document.all.ake056_ed.value;
	queryDTO.aae001 = document.all.aae001.value;
	queryDTO.ekf004 = document.all.ekf004.value;
	queryDTO.aaz107 = document.all.aaz107.value;
	queryDTO.aka018 = document.all.aka018.value; 
	queryDTO.aka028 = document.all.aka028.value;
	queryDTO.eke108 = document.all.eke108.value;
    query(queryDTO,querySuccess,null);
	
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		if((response.data[i]).aka018 == ""){
			grid1Data[i].data.aka018 = "0";
		}else{
			grid1Data[i].data.aka018=(response.data[i]).aka018;
		}
		grid1Data[i].data.aka028=(response.data[i]).aka028;
		grid1Data[i].data.aaz272=(response.data[i]).aaz272;
		grid1Data[i].data.eae020=(response.data[i]).eae020;
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.aaz107=(response.data[i]).aaz107;
		grid1Data[i].data.aae008=(response.data[i]).aae008;
		grid1Data[i].data.aae009=(response.data[i]).aae009;
		grid1Data[i].data.aae010=(response.data[i]).aae010;
		grid1Data[i].data.aae030=(response.data[i]).aae030;
		grid1Data[i].data.aae031=(response.data[i]).aae031;
		grid1Data[i].data.akb079=(response.data[i]).akb079;
		grid1Data[i].data.akb065=(response.data[i]).akb065;
		grid1Data[i].data.akb068=(response.data[i]).akb068;
    	grid1Data[i].data.ekb102=(response.data[i]).ekb102;
    	grid1Data[i].data.ekb103=(response.data[i]).ekb103;
    	grid1Data[i].data.ekb104=(response.data[i]).ekb104;
    	grid1Data[i].data.ekb105=(response.data[i]).ekb105;
    	grid1Data[i].data.ekb108=(response.data[i]).ekb108;
		grid1Data[i].data.ekb109=(response.data[i]).ekb109;
		grid1Data[i].data.ekb110=(response.data[i]).ekb110;
		grid1Data[i].data.ekb111=(response.data[i]).ekb111;
		grid1Data[i].data.akc264=(response.data[i]).akc264;
		grid1Data[i].data.aae013=(response.data[i]).aae013;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

//生成月结算计划
var icount=0;//记录操作的医疗机构数量

//保存前检查
function savecheck(){
	if(aka018!=document.all.aka018.value){
		alert("请根据条件进行查询后再操作");
		return false;
	}
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	icount = 0;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aka018')=="0"||rs.get('aka018')=="1")){
  	    	icount += 1;
			isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  		return false;
  	}
  	if(isCheck==false){
  		alert("请选择要操作的定点机构");
  		return false;
  	}
  	return true;
}

function onSave(){
	if(savecheck()){
		document.all.operatename.value=icount+"家医疗机构生成年度清算数据";
		clflag='1';
	  	odin.getGridJsonData("grid1");
	  	odin.submit(document.YearClearForm,saveSuccess,failsave);
  	}
}

function saveSuccess(){
	alert("计算成功");
	clflag='0';
	onQuery();
}
function failsave(response){
	clflag='0';
	alert(response.mainMessage+response.detailMessage);
	return false;
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.eke108_1.value = ds.itemAt(rowIndex).get("eae020");
	document.all.aka018_1.value = ds.itemAt(rowIndex).get("aka018");
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
	document.all.aaz107_1.value = ds.itemAt(rowIndex).get("aaz107");
 	document.all.aae044_1.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030_1.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031_1.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb102.value = ds.itemAt(rowIndex).get("ekb102");
	document.all.ekb103.value = ds.itemAt(rowIndex).get("ekb103");
	document.all.ekb104.value = ds.itemAt(rowIndex).get("ekb104");
	document.all.ekb105.value = ds.itemAt(rowIndex).get("ekb105");
	document.all.ekb108.value = ds.itemAt(rowIndex).get("ekb108");
	document.all.ekb109.value = ds.itemAt(rowIndex).get("ekb109");
	document.all.ekb110.value = ds.itemAt(rowIndex).get("ekb110");
	document.all.ekb111.value = ds.itemAt(rowIndex).get("ekb111");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
}

function doChange(){
	document.all.operatename.value="保存月结算数据";
	var akc2641=document.all.akc2641.value;
	if(document.all.aka018_1.value=="2"||document.all.aka018_1.value=="3"){
 		alert("该记录不可调整");
 		return;
 	}
 	if(document.all.aka018_1.value==""){
 		alert("请先选择记录");
 		return;
 	}
 	if( document.all.aaz272.value==""||document.all.aaz272.value==0){
 		alert("请先选择已月结算纪录进行修改！");
 		return;
 	}
 	var str=document.all.aae013.value;
	var realLength = 0, len = str.length, charCode = -1;
    for (var i = 0; i < len; i++) {
        charCode = str.charCodeAt(i);
        if (charCode >= 0 && charCode <= 128) realLength += 1;
        else realLength += 2;
    }
    if(len>500){
		alert("备注长度不能超过500，输入长度为"+realLength+"！");
		return;
	}
 	var dto={};
	 	dto.aae030=document.all.aae030_1.value;
	 	dto.aae031=document.all.aae031_1.value;
	 	dto.aaz107=document.all.aaz107_1.value;
		dto.eke108=document.all.eke108_1.value;
		dto.aae002=document.all.aae002.value;
	 	dto.aaz272=document.all.aaz272.value;
	 	dto.akc264=document.all.akc264.value;
	 	dto.aae013=document.all.aae013.value;
 	saveTiaoZhen(dto,succ1,null);
 }
 
function succ1(){
	alert("保存年度清算数据成功");
 	onQuery( );
}

function savetoall(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aka018')=="1")){
  	       isCheck = true;
  	    }
  	}
  	isCheck=true;
  	if(isCheck==false){
  	   alert("请选择已结算记录");
  	}else{  
		var gridItemStore=Ext.getCmp("grid1").store;
		var saveData=new Array();
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}
		}
		var grid1Data = Ext.util.JSON.encode(saveData);//把数组打包成json
		saveToAll(grid1Data,succ1,null);
	}
}

function selectakb022(){
	document.all.akb022.value=document.all.akb0221.value;
}
function selecteae020(){
	document.all.eae020.value=document.all.eae0201.value;
	document.all.eke108.value=document.all.eae0201.value;
}
 

