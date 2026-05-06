 function openOutMedOrgMgmtQuery1 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
		if(rs){
		document.all.akb021_1.value=rs.aae044 ;
		document.all.akb0201.value=rs.aaz107;
		 
		}
		
 }
  function openOutMedOrgMgmtQuery2 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
		if(rs){
		document.all.akb021_2.value=rs.aae044 ;
		document.all.akb0202.value=rs.aaz107;
		 
		}
		
 }
  function openOutMedOrgMgmtQuery3 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
		if(rs){
		document.all.akb021_3.value=rs.aae044 ;
		document.all.akb0203.value=rs.aaz107;
		 
		}
		
 }
  function openOutMedOrgMgmtQuery4 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
		if(rs){
		document.all.akb021_4.value=rs.aae044 ;
		document.all.akb0204.value=rs.aaz107;
		 
		}
		
 }
 function getKc48Success(response){
	var size = response.data.length;
	if(size==1){
		document.all.akb021_1.value = response.data[0].akb021;
		odin.setSelectValue("akb0201",response.data[0].aaz107);
	}
	if(size==2){
		document.all.akb021_1.value = response.data[0].akb021;
		document.all.akb0201.value=response.data[0].aaz107;
		 
		document.all.akb021_2.value = response.data[1].akb021;
		document.all.akb0202.value=response.data[1].aaz107;
	}
	if(size==3){
		document.all.akb021_1.value = response.data[0].akb021;
		document.all.akb0201.value  = response.data[0].aaz107;
		 
		document.all.akb021_2.value = response.data[1].akb021;
		document.all.akb0202.value  = response.data[1].aaz107;
		document.all.akb021_3.value = response.data[2].akb021;
		document.all.akb0203.value  = response.data[2].aaz107;
		
	}
	if(size==4){
		document.all.akb021_1.value = response.data[0].akb021;
		document.all.akb0201.value  = response.data[0].aaz107;
		 
		document.all.akb021_2.value = response.data[1].akb021;
		document.all.akb0202.value  = response.data[1].aaz107;
		document.all.akb021_3.value = response.data[2].akb021;
		document.all.akb0203.value  = response.data[2].aaz107;
		document.all.akb021_4.value = response.data[3].akb021;
		document.all.akb0204.value  = response.data[3].aaz107;
	}
} 
var click_name=1;
function checkRetrieAdminAudit(response){
	
 
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.thisForm.reset();  
	
	var aac001 = response.aac001;
	
	document.all.aac001.value = aac001;
 
	  var qemDTO = {};
	  qemDTO.aac001 = aac001;
 
      document.all.aae006.readOnly=false;
  	  odin.ext.getCmp('aaa170_combo').enable();
  	   	  odin.ext.getCmp('eae055_combo').enable();
  	  getEgressregInfo(aac001,succfun,null,null,null);
 
	
}
 
function succfun (response){
	
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 
	  var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	  var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
	   gridData[i].data.aae030=a;
	   gridData[i].data.aae031=b;
	
	    gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
	    gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
	    gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
	    gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
	
	}gridStore.removeAll();
	gridStore.add(gridData);
	//----------------------------------------------
	var ds=gridStore.data;
		
	     document.all.aaz267.value=ds.itemAt(0).get("aaz267");
	   
	      document.all.aae006.value=ds.itemAt(0).get("aae006");
	   
	      document.all.aae030.value=ds.itemAt(0).get("aae030");
	      document.all.aae031.value=ds.itemAt(0).get("aae031");
	      document.all.aaz308.value=ds.itemAt(0).get("aaz308");
	      document.all.aae004.value=ds.itemAt(0).get("aae004");
	      document.all.aae005.value=ds.itemAt(0).get("aae005");
	     var qemDTO={};
	    qemDTO.aaz267 = document.all.aaz267.value;
	    getKc48(qemDTO,getKc48Success,null);
	    
  
  document.all.aae006.readOnly=true;
  	  odin.ext.getCmp('aaa170_combo').disable();
  	  odin.ext.getCmp('eae055_combo').disable();
  	  odin.loadDataForSelectStore('aaa170','EAE056',null,null);
      odin.setSelectValue("aaa170",ds.itemAt(0).get("aaa170")); 
	   var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='EAE056' and aaa102='"+ds.itemAt(0).get("aaa170")+"'";
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
		if(data!=null&&data.length>0){
			selectData = new Array(data.length);
			odin.setSelectValue("eae055",data[0].aaa105);   		 
		} 
}
 
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		
	     document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	   
	      document.all.aae006.value=ds.itemAt(rowIndex).get("aae006");
	   
	      document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	      document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	      document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	      document.all.aae004.value=ds.itemAt(rowIndex).get("aae004");
	      document.all.aae005.value=ds.itemAt(rowIndex).get("aae005");
	     var qemDTO={};
	    qemDTO.aaz267 = document.all.aaz267.value;
	    getKc48(qemDTO,getKc48Success,null);
	    
  
  document.all.aae006.readOnly=true;
  	  odin.ext.getCmp('aaa170_combo').disable();
  	  odin.ext.getCmp('eae055_combo').disable();
  	  odin.loadDataForSelectStore('aaa170','EAE056',null,null);
      odin.setSelectValue("aaa170",ds.itemAt(rowIndex).get("aaa170")); 
	   var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='EAE056' and aaa102='"+ds.itemAt(rowIndex).get("aaa170")+"'";
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
		if(data!=null&&data.length>0){
			selectData = new Array(data.length);
			odin.setSelectValue("eae055",data[0].aaa105);   		 
		} 
	
	}
	 

function clear(){
	var showResult = function(btn){    
		if(btn=="ok"){
			odin.reset();
			document.getElementById("aae013").value = "";
		}        
	}
	odin.confirm("确定清空！",showResult,"提示!");	
}

//信息保存
function doSave(){
	if(document.all.aac001.value==null){
     	alert("安置地点不能为空！");
	    return false;   
    }
if(document.all.aae006.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("安置地点不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
    if(document.all.akb021_1.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
    	alert("定点机构实际名称1不能为空！");
       return false; 
    }
   
  var chrDTO={}
 
	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;
	var thisTime = document.all.aae031.value.replace(/-/g,"");
	chrDTO.aae031=thisTime;
	 
    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");//传入开始有效时间
 checkEgressregReg(chrDTO,succfun1,null,null,null);
    
    
}	

function doSaveSuccess(){
	 
	alert("暂居外地申请成功！");
	 
 
	  var qemDTO = {};
	  qemDTO.aac001 = document.all.aac001.value;
	    qemDTO.eae020 = document.all.eae020.value ;
	    document.all.aae006.readOnly=false;
  	  	  odin.ext.getCmp('aaa170_combo').enable();
	  odin.ext.getCmp('eae055_combo').enable();
  	  getEgressregInfo(qemDTO.aac001 ,succfun,null,null,null);
	
 	document.all.thisForm.reset();  
  	   document.all.aac001.value=qemDTO.aac001;
	  document.all.eae020.value  = qemDTO.eae020;
	
}
//删除信息
function deleteInfo(){
	
	if(document.all.aaz267.value != null){
		document.all.flag.value = "1";
		odin.submit(document.all.thisForm,delSuccess,null);
	}else{
		alert("请先选择暂居外地登记信息！");
		
	}
 

	 
}
 
function delSuccess(){
	alert("暂居外地撤销！");
	 
	odin.ext.getCmp('grid1').store.removeAll();
var	qemDTO={}
qemDTO.aac001= document.all.aac001.value;
qemDTO.eae020= document.all.eae020.value;
	 getEgressregInfo(document.all.aac001.value,succfun,null,null,null);
	document.all.thisForm.reset();  
	   document.all.aac001.value=qemDTO.aac001;
	  document.all.eae020.value  = qemDTO.eae020;
	  document.all.aae006.readOnly=false;
  	  odin.ext.getCmp('aaa170_combo').enable();
	  odin.ext.getCmp('eae055_combo').enable();
	 
	
}
//判断是不是电话号码
function isPhone(){
	var str=document.all.aae005.value;
	var reg=/(^[0-9]{3,4}-[0-9]{3,8}$)|(^[0-9]{3,8}$)|(^([0-9]{3,4})[0-9]{3,8}$)|(^0{0,1}13[0-9]{9}$)/
	var flag = reg.test(str);
	if(str == ""){
		return true;
	}
	if(flag == false){
		alert("电话号码有问题！");
		document.all.aae005.value="";
		document.all.aae005.focus();
	}
}
function getEffectAae0301(obj){
	 
 
	getEffectAae030(obj.value,getAae030,null);
}
function getAae030(response){
	 
	 
	document.all.aae030.value=response.data;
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
 
		obj.value="";
	}
	
}
  function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在登记记录");
  		document.all.aae031.value="";
  		return;
  	}
  	 document.all.flag.value = "2";//登记
    document.all.aae140.value =MDParam.param1;

	odin.submit(document.all.thisForm,doSaveSuccess,null);	
  }
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
      function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa170','EAE056',null,filter);
		odin.setSelectValue("aaa170","");
	}

