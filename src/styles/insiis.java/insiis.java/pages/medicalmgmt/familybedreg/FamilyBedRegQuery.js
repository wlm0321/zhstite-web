//  需要修改
function clear(){
		var showResult = function(btn){    
			if(btn=="ok"){	
				odin.formClear(document.all.egrForm);
				document.getElementById("aae013").value = "";
			}        
		}
		odin.confirm("确定清空！",showResult,"提示!");	
	}
function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	 
	
	  odin.formClear(document.all.FamilyBedRegForm);
	  document.all.aac001.value=aac001;
	checkMsgInfo(aac001,isTheBodySuccess,null);
}
function isTheBodySuccess(response){
	 
	if(response.data.flag2 ==-1){
		　　odin.ext.getCmp('grid1').store.removeAll();
		    return;
	}
	var gridStore=Ext.getCmp('grid1').store;
	var gridData=new Array(response.data.kc20List.length); //kc41 kc46 kb01
	for(var i=0;i<response.data.kc20List.length;i++){		
  		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.aaz267=(response.data.kc20List[i])[0].aaz267;  
		gridData[i].data.aaz308=(response.data.kc20List[i])[0].aaz308; 
		var aae030=(response.data.kc20List[i])[0].aae030; 
		var aae031=(response.data.kc20List[i])[0].aae031; 
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);   
		gridData[i].data.aae030=a;
		gridData[i].data.aae031=b;
		gridData[i].data.aae044=(response.data.kc20List[i])[2].aae044; 
		gridData[i].data.aaz107=(response.data.kc20List[i])[2].aaz107; 
		gridData[i].data.akb022=(response.data.kc20List[i])[2].akb022; 
		gridData[i].data.eke072=(response.data.kc20List[i])[1].eke072; 
		gridData[i].data.aka121=(response.data.kc20List[i])[1].aka121; 
		gridData[i].data.aka120=(response.data.kc20List[i])[1].aka120; 
		gridData[i].data.ake024=(response.data.kc20List[i])[1].ake024;  
		if((response.data.kc20List[i])[3] != null){
        	gridData[i].data.aae011=(response.data.kc20List[i])[3].operatorname;
		}
		else{
        	gridData[i].data.aae011=(response.data.kc20List[i])[0].aae011; 
		}
        gridData[i].data.aae036=odin.Ajax.formatDate((response.data.kc20List[i])[0].aae036);
	}
	if(response.data.hmdflag < 0){
		alert("黑名单人员！");
	}
	gridStore.removeAll();
	gridStore.add(gridData);
var ds=gridStore.data;
	if(ds.itemAt(0).get("aka084") == '1'){
		alert("单据号已使用，不能修改！");
		return null; 
	}

	 
	document.all.aaz267.value=ds.itemAt(0).get("aaz267");
	document.all.aae030.value=ds.itemAt(0).get("aae030");
	document.all.aaz308.value=ds.itemAt(0).get("aaz308");
	document.all.aae031.value=ds.itemAt(0).get("aae031");
	odin.setSelectValue("aae044",ds.itemAt(0).get("aae044")); 
	document.all.aaz107.value=ds.itemAt(0).get("aaz107");
	odin.setSelectValue("akb022",ds.itemAt(0).get("akb022")); 
	odin.setSelectValue("aka120",ds.itemAt(0).get("aka120")); 
	document.all.aka121.value=ds.itemAt(0).get("aka121");
	document.all.eke072.value=ds.itemAt(0).get("eke072");
	 
	 
	document.all.ake024.value =ds.itemAt(0).get("ake024");
	 
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	  odin.setSelectValue("akb022",record.get('akb022'))
		 
	}	
}

function success(response){
	alert("操作成功!"); 
	var aac001=	document.all.aac001.value ;
	  
	 	checkMsgInfo(aac001,isTheBodySuccess,null);
	 	 
	  clear();
	//if(response.data!=null){
	//	if(document.all.mbselect.value=="2"){
	//		odin.billPrint("YW03010022","","ID "+response.data,true);
	//	}else{
	//		odin.billPrint("YW03010006","","ID "+response.data,true);	
	//	}
//	}


	}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
var akc172;



function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function save(){
	if(document.all.aac001.value==""){
     	alert("请选择人员！");
	    return false;   
    }
	if(document.all.aae044.value==""){
     	alert("医院不能为空！");
	    return false;   
    }
    if(document.all.aka120.value==""){
     	alert("疾病编号不能为空！");
	    return false;   
    }
    
    if(document.all.aac001.value==null){
     	alert("请输入人员信息！");
	    return false;
    }
   
   
    document.all.flag.value="1";
	odin.submit(document.FamilyBedRegForm,success,null);
}

function deleteInfo(){
/*	if(document.all.aka084.value=="1"){
		alert("该记录已使用，不允许删除!");
		return false;
		}*/
	document.all.flag.value="2";
	odin.submit(document.all.FamilyBedRegForm,success1,null);
}
function success1(response){
		alert("删除成功!");
		var aac001=	document.all.aac001.value ;
	 
	 	checkMsgInfo(aac001,isTheBodySuccess,null);	
		clear();
}
function checkItem(e){ 
    var grid = e.grid;
    var field = e.field;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
    var value=odin.ext.getCmp('grid1').store.getAt(row).get('aka084');
    if(value=="1"){
    	 e.cancel=true;
    }
    var aae140 = rowData.get('aae140');
    if(field == 'aaa157'){
       odin.loadDataForSelectStore('aae140_filter','AAA157',aae140,null);
    }			
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	if(ds.itemAt(rowIndex).get("aka084") == '1'){
		alert("单据号已使用，不能修改！");
		return null; 
	}

	 
	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044")); 
	document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
	odin.setSelectValue("akb022",ds.itemAt(rowIndex).get("akb022")); 
	odin.setSelectValue("aka120",ds.itemAt(rowIndex).get("aka120")); 
	document.all.aka121.value=ds.itemAt(rowIndex).get("aka121");
	document.all.eke072.value=ds.itemAt(rowIndex).get("eke072");
	 
	 
	document.all.ake024.value =ds.itemAt(rowIndex).get("ake024");
	 
}
function clear(){
	document.all.aaz267.value="";
	document.all.aae030.value="";
	document.all.aaz308.value="";
	document.all.aae031.value="";
	odin.setSelectValue("aae044","");
	odin.setSelectValue("aka120","");
	document.all.eke072.value="";
	document.all.aka121.value="";
	odin.setSelectValue("akb022","");	 
	document.all.ake024.value ="";
}

 
function getInfo2(record,index){
	document.all.aka120.value=record.get('key');
	
	document.all.aka121.value=record.get('value'); 
	 
	 
	
}
function query(){}
function doAae031(obj){
 
	if(document.all.aac001.value=="null"){
		alert("请先选择人员");
		return;
	}
	doTime(obj);
	 
	if(obj.value==""){
		return false;
	}
	 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
	 	alert("请选择开始时间");
	 	return;       
	 }
	 
	var thisTime = obj.value.replace(/-/g,"");
 
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
	alert("开始时间不能大于结束时间！");
	return;
		obj.value="";
	}
	var chrDTO={}
  
	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;
	chrDTO.aae031=thisTime;
	 
    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
    
 checkFamBedRelReg(chrDTO,succfun1,null,null,null);
 }
   function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在登记记录");
  		document.all.aae031.value="";
  	}
  }

