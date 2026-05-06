function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
    odin.setSelectValue("aae044",record.get('value'));
}

function onQuery(){
	
	var queryDTO = {};
	queryDTO.aae030 = document.all.aae030.value;
	queryDTO.aae031 = document.all.aae031.value;
	queryDTO.aaz107 = document.all.aaz107.value;
//	queryDTO.aka028 = document.all.aka028.value;
	if(document.all.aae030.value=="" || document.all.aae031.value==""){
		alert("请先输入结算日期段！");
		
	}
	query(queryDTO,querySuccess,null);
}

function querySuccess(response){
 
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	 
     
	 //select b.aaz107,b.akb020,b.aae044 ,a.akb094,a.akc264,a.ekb011,a.aae041,a.aae042, a.aka028,a.aka018,ekz002  from 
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

function doSave(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{
		odin.getGridJsonData("grid1");	
        odin.submit(document.all.InjuryYearlyForm,doSuccess,null);  
	}
}

function doSuccess(){
	alert("年结算成功！");
	var aae030 = document.all.aae030.value.replace(/-/g,"");
	var aae031 = document.all.aae031.value.replace(/-/g,"");
		var queryDTO = {};
	queryDTO.aae030 = document.all.aae030.value;
	queryDTO.aae031 = document.all.aae031.value;
	queryDTO.aaz107 = document.all.aaz107.value;
	//queryDTO.aka028 = document.all.aka028.value;
	if(document.all.aae030.value=="" || document.all.aae031.value==""){
		alert("请先输入结算日期段！");
		
	}
	query(queryDTO,querySuccess,null);
	//if(document.all.eka024.value == '1'){
	//	odin.billPrint("YW03010023","","AAZ107 " + document.all.aaz107.value + " AAE030 " + aae030 + " AAE031 " + aae031 + " EKA024 " + document.all.eka024.value,true);
	//}else{
	//	odin.billPrint("YW03010024","","AAZ107 " + document.all.aaz107.value + " AAE030 " + aae030 + " AAE031 " + aae031 + " EKA024 " + document.all.eka024.value,true);
	//}	
}


function doDbClick(grid,rowIndex,event){
	
		var rowData=grid.store.data.itemAt(rowIndex);
	   var obj={};
	  obj.aaz107 = rowData.get('aaz107');   
	   obj.aae044 = rowData.get('aae044');   
	  
	 obj.aae030 = rowData.get('aae030');   
	  obj.aae031 = rowData.get('aae031');   
	  
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/allocateyearly/AllocateYearlyListInfo.jsp?",obj,"help:no;status:no;dialogWidth:56;dialogHeight:30");
 	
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
	if(obj.value<document.all.aae030.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function do1(e){
	alert("do1");
	}

