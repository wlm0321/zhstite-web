var canSave1 = false;
var canSave2 = false;
var canSave3 = false;

function query(){
	
}
function clear(){
	odin.reset();
}

function compute(){
	
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	var aac001 = record.aac001;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员");
		return false;
	}
	canSave2 = true;
	
}

function save(){

	if(!(canSave1 || canSave2 || canSave3)){
		alert("请输入单个人员的信息 或者 批量导入人员的信息 或者 家庭人员批量导入 中的一者");
		return false;
	}
	if(canSave1 && canSave2){
		alert("请不要单个人员和批量导入人员同时操作");
		return false;
	}
	
	if(canSave1 || canSave3){
		document.all.aae006.required = false;
		document.all.aae005.required = false;
		document.all.ifa010.required = false;
	}
	if(canSave2){
		var eab009 = document.all.eab009.value;
		var eab030 = document.all.eab030.value;
		if(eab009 == null || eab009 == ""){
			alert("请选择镇街道后在保存");
			return false;
		}
		if(eab030 == null || eab030 == ""){
			alert("请选择村社区后在保存");
			return false;
		}
	}
	if(canSave1){
		document.all.type2.value = "1";
	}else{
		document.all.type2.value = "0";
	}
	if(canSave2){
		document.all.type1.value = "1";
	}else{
		document.all.type1.value = "0";
	}
	if(canSave3){
		document.all.type3.value = "1";
	}else{
		document.all.type3.value = "0";
	}
	
	
	odin.getGridJsonData("grid1");
	odin.getGridJsonData("grid2");
	odin.submit(document.newaddForm_zhang, saveSucc, null);
}

function saveSucc(response){
	alert("保存成功");
	clear();
}



  //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){	
     	var eab009_2 = document.all.eab0092.value;
  		if(eab009_2 == null || eab009_2 == ""){
  			alert("请先选择镇街道");
  			return false;
  		}
     	
		var gridData=readExcel("15");
 		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array();
  		var date=new Date();
//  		alert(gridData);
        if(gridData!=null){
	  		for(var i=0;i<gridData.length-1;i++){
	  			grid1Data[i]=new Ext.data.Record({}); 
	            grid1Data[i].data.check=true;
                grid1Data[i].data.aac003=gridData[i+1][0].replace(/\s|\-/g, "");//姓名
	           	grid1Data[i].data.aae135=gridData[i+1][1].replace(/\s|\-/g, "");//身份证
	           	grid1Data[i].data.ifa001=gridData[i+1][2];
		        grid1Data[i].data.ifa002=gridData[i+1][3];
		        grid1Data[i].data.ifa003=gridData[i+1][4];
		        grid1Data[i].data.aae006=gridData[i+1][5];
		        grid1Data[i].data.aae007=gridData[i+1][6];
		        grid1Data[i].data.aae005=gridData[i+1][7];
		        grid1Data[i].data.eab030=gridData[i+1][8];
		        grid1Data[i].data.ifa004=gridData[i+1][9];
		        grid1Data[i].data.ifa005=gridData[i+1][10];
		        grid1Data[i].data.ifa006=gridData[i+1][11];
		        grid1Data[i].data.ifa007=gridData[i+1][12];
		        grid1Data[i].data.ifa008=gridData[i+1][13];
		        grid1Data[i].data.ifa010=gridData[i+1][14];
	  		}  		
	  		grid1Store.removeAll();
	  		grid1Store.add(grid1Data); 
        }
        var grid1Json = odin.getGridJsonData("grid1"); 
        checkPersonBatchInsureInfo(grid1Json,eab009_2,checkPersonBatchInsureSuccess,null);  
	 }
	 
function checkPersonBatchInsureSuccess(response){
		var if01Store=Ext.getCmp("grid1").store;
	    var if01Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			if01Data[i]=new Ext.data.Record({});
  			
  			if01Data[i].data.check=response.data[i].check;
		    if01Data[i].data.temp=response.data[i].temp;
		    if01Data[i].data.aac001=response.data[i].aac001;
		    if01Data[i].data.aac003=response.data[i].aac003;
		    if01Data[i].data.aae135=response.data[i].aae135;
		    if01Data[i].data.ifa001=response.data[i].ifa001;
		    if01Data[i].data.ifa002=response.data[i].ifa002;
		    if01Data[i].data.ifa003=response.data[i].ifa003;
		    if01Data[i].data.aae006=response.data[i].aae006;
		    if01Data[i].data.aae007=response.data[i].aae007;
		    if01Data[i].data.aae005=response.data[i].aae005;
		    if01Data[i].data.eab030=response.data[i].eab030;
		    if01Data[i].data.ifa004=response.data[i].ifa004;
		    if01Data[i].data.ifa005=response.data[i].ifa005;
		    if01Data[i].data.ifa006=response.data[i].ifa006;
		    if01Data[i].data.ifa007=response.data[i].ifa007;
		    if01Data[i].data.ifa008=response.data[i].ifa008;
		    if01Data[i].data.ifa010=response.data[i].ifa010;
		    if01Data[i].data.cwxx=response.data[i].cwxx;
  			
  		}  		
  		if01Store.removeAll();
  		if01Store.add(if01Data);
  		canSave1 = true;
}

function queryinfo(){
        var eab009_2 = document.all.eab0092.value;
        if(eab009_2 == null || eab009_2 == ""){
  			alert("请先选择镇街道");
  			return false;
  		}
  		
  		var grid=Ext.getCmp('grid1').store;
  	 	var data=grid.data;
 	    var count = data.length;
 	    if(count == null || count == 0){
 	    	alert("导入数据中没有数据不能审查");
 	    	return false;
 	    }
  		
		var grid1Json = odin.getGridJsonData("grid1"); 
        checkPersonBatchInsureInfo(grid1Json,eab009_2,queryinfoSuccess,null);  
}

function queryinfoSuccess(response){
	var if01Store=Ext.getCmp("grid1").store;
	    var if01Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			if01Data[i]=new Ext.data.Record({});
  			
  			if01Data[i].data.check=response.data[i].check;
		    if01Data[i].data.temp=response.data[i].temp;
		    if01Data[i].data.aac001=response.data[i].aac001;
		    if01Data[i].data.aac003=response.data[i].aac003;
		    if01Data[i].data.aae135=response.data[i].aae135;
		    if01Data[i].data.ifa001=response.data[i].ifa001;
		    if01Data[i].data.ifa002=response.data[i].ifa002;
		    if01Data[i].data.ifa003=response.data[i].ifa003;
		    if01Data[i].data.aae006=response.data[i].aae006;
		    if01Data[i].data.aae007=response.data[i].aae007;
		    if01Data[i].data.aae005=response.data[i].aae005;
		    if01Data[i].data.eab030=response.data[i].eab030;
		    if01Data[i].data.ifa004=response.data[i].ifa004;
		    if01Data[i].data.ifa005=response.data[i].ifa005;
		    if01Data[i].data.ifa006=response.data[i].ifa006;
		    if01Data[i].data.ifa007=response.data[i].ifa007;
		    if01Data[i].data.ifa008=response.data[i].ifa008;
		    if01Data[i].data.ifa010=response.data[i].ifa010;
		    if01Data[i].data.cwxx=response.data[i].cwxx;
  			
  		}  		
  		if01Store.removeAll();
  		if01Store.add(if01Data);
}

function getEab030(){
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

function aaa(){
	var obj={};
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/newadd/Declare.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
}

function otpExcel(){
		downloadURL.location.href="newadd.xls";
} 

function queryinfo2(){
      var grid2Json = odin.getGridJsonData("grid2"); 
      checkPersonBatchInsureInfo2(grid2Json,queryinfo2Success,null);  
}

function queryinfo2Success(response){
	var if02Store=Ext.getCmp("grid2").store;
	    var if02Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			if02Data[i]=new Ext.data.Record({});
  			
  			if02Data[i].data.check=response.data[i].check;
		    if02Data[i].data.temp=response.data[i].temp;
		    if02Data[i].data.aac001=response.data[i].aac001;
		    if02Data[i].data.aac003=response.data[i].aac003;
		    if02Data[i].data.aae135=response.data[i].aae135;
		    if02Data[i].data.aac0012=response.data[i].aac0012;
		    if02Data[i].data.aac0032=response.data[i].aac0032;
		    if02Data[i].data.aae1352=response.data[i].aae1352;
		    
		    if02Data[i].data.aaa156=response.data[i].aaa156;
		  	if02Data[i].data.ifa011=response.data[i].ifa011;
		  	if02Data[i].data.ifa012=response.data[i].ifa012;
		  	if02Data[i].data.ifa003=response.data[i].ifa003;
		  	if02Data[i].data.aae005=response.data[i].aae005;
		  	if02Data[i].data.aae007=response.data[i].aae007;
		  	if02Data[i].data.ifa013=response.data[i].ifa013;
		   
		    if02Data[i].data.cwxx=response.data[i].cwxx;
  			
  		}  		
  		if02Store.removeAll();
  		if02Store.add(if02Data);
}

 //////////////////////家庭人员盘片导入//////////////////////////////
     function  excuteExcel2(){	
     	var upfile2 = document.all.upfile2.value;
		var gridData=readExcel2(upfile2,"11");
 		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array();
  		var date=new Date();
//     	 alert(gridData.length);
        if(gridData!=null){
	  		for(var i=0;i<gridData.length-1;i++){
	  			grid2Data[i]=new Ext.data.Record({}); 
	            grid2Data[i].data.check=true;
                grid2Data[i].data.aac003=gridData[i+1][0].replace(/\s|\-/g, "");//姓名
	           	grid2Data[i].data.aae135=gridData[i+1][1].replace(/\s|\-/g, "");//身份证
	           	grid2Data[i].data.aac0032=gridData[i+1][2].replace(/\s|\-/g, "");
		        grid2Data[i].data.aae1352=gridData[i+1][3].replace(/\s|\-/g, "");
		        grid2Data[i].data.aaa156=gridData[i+1][4];
		        grid2Data[i].data.ifa011=gridData[i+1][5];
		        grid2Data[i].data.ifa012=gridData[i+1][6];
		        grid2Data[i].data.ifa003=gridData[i+1][7];
		        grid2Data[i].data.aae005=gridData[i+1][8];
		        grid2Data[i].data.aae007=gridData[i+1][9];
		        grid2Data[i].data.ifa013=gridData[i+1][10];
		        
	  		}  		
	  		grid2Store.removeAll();
	  		grid2Store.add(grid2Data); 
        }
        var grid2Json = odin.getGridJsonData("grid2"); 
        checkPersonBatchInsureInfo2(grid2Json,checkPersonBatchInsure2Success,null);  
	 }
function checkPersonBatchInsure2Success(response){
	var if02Store=Ext.getCmp("grid2").store;
	    var if02Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			if02Data[i]=new Ext.data.Record({});
  			
  			if02Data[i].data.check=response.data[i].check;
		    if02Data[i].data.temp=response.data[i].temp;
		    if02Data[i].data.aac001=response.data[i].aac001;
		    if02Data[i].data.aac003=response.data[i].aac003;
		    if02Data[i].data.aae135=response.data[i].aae135;
		    if02Data[i].data.aac0012=response.data[i].aac0012;
		    if02Data[i].data.aac0032=response.data[i].aac0032;
		    if02Data[i].data.aae1352=response.data[i].aae1352;
		    
		    if02Data[i].data.aaa156=response.data[i].aaa156;
		  	if02Data[i].data.ifa011=response.data[i].ifa011;
		  	if02Data[i].data.ifa012=response.data[i].ifa012;
		  	if02Data[i].data.ifa003=response.data[i].ifa003;
		  	if02Data[i].data.aae005=response.data[i].aae005;
		  	if02Data[i].data.aae007=response.data[i].aae007;
		  	if02Data[i].data.ifa013=response.data[i].ifa013;
		   
		    if02Data[i].data.cwxx=response.data[i].cwxx;
  			
  		}  		
  		if02Store.removeAll();
  		if02Store.add(if02Data);
  		canSave3 = true;
}
	 
function bbb(){
	var obj={};
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/newadd/Declare2.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
}

function otpExcel2(){
		downloadURL.location.href="newadd2.xls";
} 

