var canSave = false;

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
	getIf02s_2(aac001,getIf02sSuccess,getIf02sFail);
}

function getIf02sSuccess(response){
	
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data = new Array();
	var grid2Store=Ext.getCmp("grid2").store;
	var grid2Data = new Array();
	var j = 0;
	var k = 0;
	
	if(response.data != null && response.data != ""){
	  for(var i=0;i<response.data.length;i++){
		//如果关系是夫妻关系
		if((response.data[i]).aaa156 == '11' || (response.data[i]).aaa156 == '12'){
			grid1Data[j]=new Ext.data.Record({});
			grid1Data[j].data.check = false;
			
			grid1Data[j].data.sign = "0";
			grid1Data[j].data.aac001_2 = (response.data[i]).aac001_2;
			grid1Data[j].data.aac003 = (response.data[i]).aac003;
			grid1Data[j].data.aaa156 = (response.data[i]).aaa156;
			grid1Data[j].data.ifa011 = (response.data[i]).ifa011;
			grid1Data[j].data.ifa012 = (response.data[i]).ifa012;
			grid1Data[j].data.ifa003 = (response.data[i]).ifa003;
			grid1Data[j].data.ifa013 = (response.data[i]).ifa013;
			grid1Data[j].data.aac007 = (response.data[i]).aac007;
			grid1Data[j].data.aae005 = (response.data[i]).aae005;
			j = j + 1;
		}else{
			grid2Data[k]=new Ext.data.Record({});
			grid2Data[k].data.check = false;
			
			grid2Data[k].data.sign = "0";
			grid2Data[k].data.aac001_2 = (response.data[i]).aac001_2;
			grid2Data[k].data.aac003 = (response.data[i]).aac003;
			grid2Data[k].data.aaa156 = (response.data[i]).aaa156;
			grid2Data[k].data.ifa011 = (response.data[i]).ifa011;
			grid2Data[k].data.ifa012 = (response.data[i]).ifa012;
			grid2Data[k].data.ifa003 = (response.data[i]).ifa003;
			grid2Data[k].data.ifa013 = (response.data[i]).ifa013;
			grid2Data[k].data.aac007 = (response.data[i]).aac007;
			grid2Data[k].data.aae005 = (response.data[i]).aae005;
			k = k + 1;
		}
	  }
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
	
}
function getIf02sFail(response){
	odin.showErrorMessage(response);
}


function save(){
	
	if(canSave){
		odin.getGridJsonData("grid1");
		odin.getGridJsonData("grid2");
		odin.submit(document.familyinfoForm,saveSuccess,saveFail);
	}else{
		alert("你没有对家庭情况信息进行过相关的操作，不能保存");
	}
}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

function add1(){
  var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择退休人员！");
  		return;
  	}
  	var obj={};
  	obj.flag="0";    //0 新增 1 修改
  	obj.aac001=aac001;
  	
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/familyinfo/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var grid=Ext.getCmp('grid1').store;
	    var data=grid.data;
	    var count = data.length;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001_2")==rs.aac001_2){
	    		alert("该人员已经在存在！");
	    		return;
	    	}
		}    
	canSave =true;
		odin.addGridRowData('grid1',{check:true,sign:'1',aac001_2:rs.aac001_2,aac003:rs.aac003,aaa156:rs.aaa156,aac006:rs.aac006,aae005:rs.aae005,
		         ifa011:rs.ifa011,ifa012:rs.ifa012,ifa003:rs.ifa003,aae007:rs.aae007,ifa013:rs.ifa013});
	}
}
function add2(){
	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择退休人员！");
  		return;
  	}
  	var obj={};
  	obj.flag="0";    //0 新增 1 修改
  	obj.aac001=aac001;
  	
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/familyinfo/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var grid=Ext.getCmp('grid2').store;
	    var data=grid.data;
	    var count = data.length;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001_2")==rs.aac001_2){
	    		alert("该人员已经在存在！");
	    		return;
	    	}
		}   
	canSave =true; 
		odin.addGridRowData('grid2',{check:true,sign:'1',aac001_2:rs.aac001_2,aac003:rs.aac003,aaa156:rs.aaa156,ifa011:rs.ifa011,
		         ifa013:rs.ifa013,aae005:rs.aae005,aae007:rs.aae007,ifa012:rs.ifa012,ifa003:rs.ifa003});
	}
}

function reduce1(){
	if(confirm("确定删除选中的人员信息？")){
		var grid=Ext.getCmp('grid1').store;
  	 	var data=grid.data;
 	    var count = data.length;
  	    for(var i=0;i<count;i++){
    	 	if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     			count=count-1;
    			grid.remove(data.itemAt(i));
     		}	
   	    }
   	    canSave =true;
	}
	return;
	
}

function reduce2(){
	if(confirm("确定删除选中的人员信息？")){
		var grid=Ext.getCmp('grid2').store;
  	 	var data=grid.data;
 	    var count = data.length;
  	    for(var i=0;i<count;i++){
    	 	if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     			count=count-1;
    			grid.remove(data.itemAt(i));
     		}	
   	    }
   	    canSave =true;
	}
	return;
}

function edit1(){
	
	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择退休人员！");
  		return;
  	}
  	
	var grid=Ext.getCmp('grid1').store;
  	var data=grid.data;
 	var count = data.length;
 	var count2 = 0;
  	for(var i=0;i<count;i++){
    	 if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     		count2 = count2 + 1;
     	 }	
    }
    if(count2 == 0){
    	alert("请勾中要编辑的人员");
    	return false;
    }
    if(count2 > 1){
    	alert("请不要勾中多个人员");
    	return false;
    }
	
  	var obj={};
  	obj.flag="1";  //0 新增 1 修改

	for(var i=0;i<count;i++){
    	 if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     		obj.aac001=aac001;
     		obj.aac001_2=data.itemAt(i).get("aac001_2");
		    obj.aac003=data.itemAt(i).get("aac003");
		    obj.aaa156=data.itemAt(i).get("aaa156");
		    obj.ifa011=data.itemAt(i).get("ifa011");
		    obj.ifa012=data.itemAt(i).get("ifa012");
		    obj.ifa003=data.itemAt(i).get("ifa003");
		    obj.ifa013=data.itemAt(i).get("ifa013");
		    obj.aae005=data.itemAt(i).get("aae005");
		    obj.aae007=data.itemAt(i).get("aae007");	
     	 }	
    }
  	
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/familyinfo/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var grid=Ext.getCmp('grid1').store;
	    var data=grid.data;
	    var count = data.length;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001_2")==rs.aac001_2){
	    		grid.remove(data.itemAt(i));
	    	}
		}
	canSave =true;    
		odin.addGridRowData('grid1',{check:true,sign:'2',aac001_2:rs.aac001_2,aac003:rs.aac003,aaa156:rs.aaa156,ifa011:rs.ifa011,
		         ifa013:rs.ifa013,aae005:rs.aae005,aae007:rs.aae007,ifa012:rs.ifa012,ifa003:rs.ifa003});
	}
}

function edit2(){
	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择退休人员！");
  		return;
  	}
  	
	var grid=Ext.getCmp('grid2').store;
  	var data=grid.data;
 	var count = data.length;
 	var count2 = 0;
  	for(var i=0;i<count;i++){
    	 if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     		count2 = count2 + 1;
     	 }	
    }
    if(count2 == 0){
    	alert("请勾中要编辑的人员");
    	return false;
    }
    if(count2 > 1){
    	alert("请不要勾中多个人员");
    	return false;
    }
	
  	var obj={};
  	obj.flag="1";  //0 新增 1 修改

	for(var i=0;i<count;i++){
    	 if(data.itemAt(i).get("check") != null && data.itemAt(i).get("check") == true){
     		obj.aac001=aac001;
     		obj.aac001_2=data.itemAt(i).get("aac001_2");
		    obj.aac003=data.itemAt(i).get("aac003");
		    obj.aaa156=data.itemAt(i).get("aaa156");
		    obj.ifa011=data.itemAt(i).get("ifa011");
		    obj.ifa012=data.itemAt(i).get("ifa012");
		    obj.ifa003=data.itemAt(i).get("ifa003");
		    obj.ifa013=data.itemAt(i).get("ifa013");
		    obj.aae005=data.itemAt(i).get("aae005");
		    obj.aae007=data.itemAt(i).get("aae007");   		
     	 }	
    }
  	
	var rs=window.showModalDialog(contextPath+"/pages/retireesocializemanage/familyinfo/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var grid=Ext.getCmp('grid2').store;
	    var data=grid.data;
	    var count = data.length;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001_2")==rs.aac001_2){
	    		grid.remove(data.itemAt(i));
	    	}
		}    
	canSave =true;
		odin.addGridRowData('grid2',{check:true,sign:'2',aac001_2:rs.aac001_2,aac003:rs.aac003,aaa156:rs.aaa156,ifa011:rs.ifa011,
		         ifa013:rs.ifa013,aae005:rs.aae005,aae007:rs.aae007,ifa012:rs.ifa012,ifa003:rs.ifa003});
	}
}



	

