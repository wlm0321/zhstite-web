var akb094;
 
function getInfo(record,index){
	document.all.aaz1071.value=record.get('key'); 
	document.all.aae0441.value=record.get('value'); 
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		odin.setSelectValue("aae0441",rs.aae044);
	}	
}
function allprint(){
	var store = odin.ext.getCmp('grid1').store;
	var  ekz0021 ="";
	var aae030=document.all.aae0301.value.toString().replace(/(-)/g,"").substr(0,4);
 
	for(i=0;i<store.getCount();i++){
		var rs = store.getAt(i);
   	 	if(i==store.getCount()-1){
 			ekz0021=ekz0021+store.getAt(i).get('ekz002');
 		}else{
 			ekz0021=ekz0021+store.getAt(i).get('ekz002')+",";
 		}
	}
	odin.reportPrint("JX03030032","Q001","ekz002 "+ekz0021 +"  ND  " +aae030);  
 }

function onQuery(){
	var queryDTO = {};
		queryDTO.aae030 = document.all.aae0301.value;
		queryDTO.aae031 = document.all.aae0311.value;
		queryDTO.aaz107 = document.all.aaz1071.value;
	 	queryDTO.aka018 = document.all.aka0181.value;
		queryDTO.ekf004 = document.all.ekf004.value;
 	if(document.all.aae0301.value.replace(/(^\s*)|(\s*$)/g, "").length<1 || document.all.aae0311.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
 		alert("请先输入结算日期段！");
 		return; 
 	}
 	if(document.all.aae0301.value > document.all.aae0311.value ){
		alert("结算开始日期不能大于结算结束日期！");
		return ;
	}
	odin.formClear(document.AllocateYearlyVerifyForm);
	query(queryDTO,querySuccess,null);
}

function openTo(stop,params,record,rowIndex){
	var row= rowIndex;
	return	"<a href='javascript:showDetail("+row+")'>各月结算明细</a>";		
}
function showDetail(row){
	var grid1Store=Ext.getCmp("grid1").store;
	var rowData= grid1Store.data.itemAt(row) ;
	var obj ={};
	  	obj.aaz107 = rowData.get('aaz107');   
	   	obj.aae044 = rowData.get('aae044');   	  
	 	obj.aae030 = rowData.get('aae030');   
	  	obj.aae031 = rowData.get('aae031');   
	  	obj.ekz002 = rowData.get('ekz002');   
	if (document.all.aka018.value=='3'){ 
  		obj.ekz002=	 rowData.get('ekz002');   
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/allocateyearly/AllocateYearlyListInfo.jsp?",obj,"help:no;status:no;dialogWidth:56;dialogHeight:30");  if(rs){
  }
}


function querySuccess(response){
 
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aaz107=(response.data[i][0]);
		grid1Data[i].data.akb020=(response.data[i][1]);
		grid1Data[i].data.aae044=(response.data[i][2]);
	    grid1Data[i].data.akb094=(response.data[i][3]);
	    grid1Data[i].data.akc264=(response.data[i][4]);
	    grid1Data[i].data.ekb011=(response.data[i][5]);
	    if(response.data[i][6]==null){
	   		grid1Data[i].data.aae030 = document.all.aae030.value;
	    }else{
		   	var aae030=response.data[i][6];
			var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2);
		    grid1Data[i].data.aae030=a
	    }
	    if(response.data[i][7]==null){
	   		grid1Data[i].data.aae031 = document.all.aae031.value;
		 
	    }else{
	   		var  aae031=response.data[i][7];
		 	var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2);  
		 	grid1Data[i].data.aae031=b;
	    }
		grid1Data[i].data.aka028=(response.data[i][8]);
	 	if((response.data[i][9]) == null){
			grid1Data[i].data.aka018 = "0";//结算状态
		}else{
			grid1Data[i].data.aka018=(response.data[i][9]);
		}	
		grid1Data[i].data.ekz002=(response.data[i][10]);
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.aaz107.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.akb020.value = ds.itemAt(rowIndex).get("akb020");
	document.all.aae044.value = ds.itemAt(rowIndex).get("aae044");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb0941.value=ds.itemAt(rowIndex).get("akb094");
	document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.aka018.value = ds.itemAt(rowIndex).get("aka018");
	document.all.ekz002.value = ds.itemAt(rowIndex).get("ekz002");
	document.all.akc264.value =odin.round(ds.itemAt(rowIndex).get("akb094")-ds.itemAt(rowIndex).get("ekb011"),2);
}

function doSave(){
	if(document.all.ekz002.value==null||document.all.ekz002.value==""){// 2 审核通过
		alert("请先选择年结算数据");
		return;
	}
	if(document.all.aka018.value=='3'){// 2 审核通过
		alert("该年结算已经审核通过");
		return;
	}
	document.all.flag.value = "1";
	odin.submit(document.AllocateYearlyVerifyForm,doSaveSuccess,null);
}

function doSaveSuccess(){
	alert("审核通过！");
	onQuery();
}

function unSave(){
	if(document.all.ekz002.value==null||document.all.ekz002.value==""){// 2 审核通过
		alert("请先选择年结算数据");
		return;
	}
	if(document.all.aka018.value=='2'){// 2 审核通过
		alert("该年结算已经审核通过");
		return;
	}
	document.all.flag.value = "2";
	odin.submit(document.AllocateYearlyVerifyForm,unSaveSuccess,null);	
}

function unSaveSuccess(){
	alert("审核不通过！");
	onQuery();
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae0301.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function calcMon(){
	document.all.akb094.value = akb094 - document.all.aae194.value;
}
function ekb011change(obj){
 	 var ekb011=document.all.ekb011.value;
	 var akb0941=document.all.akb0941.value;
	if(odin.round((akb0941-ekb011),4)<0){
		alert("请输入正确扣款金额");
		document.all.ekb011.value='0';
		document.all.akb094.value=document.all.akb0941.value;
		return;
	}
 	document.all.akc264.value =odin.round((document.all.akb0941.value-document.all.ekb011.value),4)  ;
}






