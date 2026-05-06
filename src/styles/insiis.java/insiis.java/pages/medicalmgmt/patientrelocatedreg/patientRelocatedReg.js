 function openOutMedOrgMgmtQuery1 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
	if(rs){
		var aae044 =rs.aae044.replace("~~","").split("~");
		if(aae044[0]==''){
	 		return;
	 	} 
	 	var aaz107 =rs.aaz107.replace("~~","").split("~");
	 	var akb022 =rs.akb022.replace("~~","").split("~");
		if(aae044.length!=aaz107.length){
			alert("数据异常");
		}
	 	for (var k=0;k<aae044.length;k++){
		 	if(document.all.akb021_1.value==''){
		 		 document.all.akb021_1.value=aae044[k] ;
			     document.all.akb0201.value =aaz107[k];	
			     odin.setSelectValue("akb022_1",akb022[k]);
			     continue;
		 	}
		 	if(document.all.akb021_2.value==''){
		 		 document.all.akb021_2.value=aae044[k] ;
			     document.all.akb0202.value =aaz107[k];	
			     odin.setSelectValue("akb022_2",akb022[k]);
			     continue;
		 	}
		 	if(document.all.akb021_3.value==''){
			 	document.all.akb021_3.value = aae044[k] ;
				document.all.akb0203.value  = aaz107[k];	
				odin.setSelectValue("akb022_3",akb022[k]);
			    continue;
		 	}
		 	if(document.all.akb021_4.value==''){
		 		document.all.akb021_4.value = aae044[k] ;
		    	document.all.akb0204.value  = aaz107[k];	
			    odin.setSelectValue("akb022_4",akb022[k]);
			    continue;
		 	}
	 	}
	}
 }
  
 
function getKc49Success(response){
	var size=response.data.length;
	if(size==1){
		document.all.ake004_1.value = response.data[0].aae004;
		document.all.ake005_1.value = response.data[0].aae005;
	}
	if(size==2){
	 	document.all.ake004_1.value = response.data[0].aae004 ;
		document.all.ake005_1.value = response.data[0].aae005;
	 	document.all.ake004_2.value = response.data[1].aae004;
		document.all.ake005_2.value = response.data[1].aae005;
	}
	if(size==3){
	 	document.all.ake004_1.value = response.data[0].aae004;
		document.all.ake005_1.value = response.data[0].aae005;
	 	document.all.ake004_2.value = response.data[1].aae004;
		document.all.ake005_2.value = response.data[1].aae005;
	 	document.all.ake004_3.value = response.data[2].aae004;
		document.all.ake005_3.value = response.data[2].aae005;
	}
}
 function getKc48Success(response){
	var size = response.data.length;
	if(size>4){
		alert("登记医院超过4家");
	}
	if(size==1 ){
		document.all.akb021_1.value = response.data[0][0].akb021;
		document.all.akb0201.value=response.data[0][0].aaz107;
		odin.setSelectValue("akb022_1",response.data[0][1].akb022);
	}
	if(size==2 ){
		document.all.akb021_1.value = response.data[0][0].akb021;
		document.all.akb0201.value=response.data[0][0].aaz107;
		 odin.setSelectValue("akb022_1",response.data[0][1].akb022); 
		document.all.akb021_2.value = response.data[1][0].akb021;
		document.all.akb0202.value=response.data[1][0].aaz107;
 		odin.setSelectValue("akb022_2",response.data[1][1].akb022);
 	}
	if(size==3 ){
		document.all.akb021_1.value = response.data[0][0].akb021;
		document.all.akb0201.value  = response.data[0][0].aaz107;
 		odin.setSelectValue("akb022_1",response.data[0][1].akb022);		 
		document.all.akb021_2.value = response.data[1][0].akb021;
		document.all.akb0202.value  = response.data[1][0].aaz107;
	    odin.setSelectValue("akb022_2",response.data[1][1].akb022);
 		document.all.akb021_3.value = response.data[2][0].akb021;
		document.all.akb0203.value  = response.data[2][0].aaz107;
	    odin.setSelectValue("akb022_3",response.data[2][1].akb022);
	}
	if(size==4||size>4){
		document.all.akb021_1.value = response.data[0][0].akb021;
		document.all.akb0201.value  = response.data[0][0].aaz107;
	    odin.setSelectValue("akb022_1",response.data[0][1].akb022);		 
		document.all.akb021_2.value = response.data[1][0].akb021;
		document.all.akb0202.value  = response.data[1][0].aaz107;
	    odin.setSelectValue("akb022_2",response.data[1][1].akb022);
		document.all.akb021_3.value = response.data[2][0].akb021;
		document.all.akb0203.value  = response.data[2][0].aaz107;
	    odin.setSelectValue("akb022_3",response.data[2][1].akb022);
		document.all.akb021_4.value = response.data[3][0].akb021;
		document.all.akb0204.value  = response.data[3][0].aaz107;
	    odin.setSelectValue("akb022_4",response.data[3][1].akb022);
	}
}
var click_name=1;
function checkRetrieAdminAudit(response){
	var projid =  document.all.projid.value;
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.thisForm.reset();  
	
	var aac001 = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = aac001;
	document.all.aka083.value = MDParam.param1;
	document.all.flaglbf.value = MDParam.param2; 
	document.all.aae006.readOnly=false;
	
	if(projid != null && projid != "null"){
    	document.all.projid.value=projid;
    }
	
	odin.ext.getCmp('aaa170_combo').enable();
	odin.ext.getCmp('eae055_combo').enable();
	var qemDTO = {};
		qemDTO.aac001 = aac001;
		qemDTO.aka083=MDParam.param1;
		qemDTO.flaglbf=MDParam.param2;
	getHisPatientInfo(qemDTO,succfun,null,null,null);
	
	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
	
	//获取联系地址
	getKc54Eac015(aac001,getKc54Eac015Success,null);
	
    if(projid != null && projid != "null"){
    	getprojid(projid,getProjidSuccess,null);
    }
} 
function getProjidSuccess(response){
     
     var aae030=response.data[0].aae030;
	 var aae031=response.data[0].aae031;
	 var aaa027=response.data[0].aaa027; 
	 var aae005=response.data[0].aae005;
	 var aae006=response.data[0].aae006;
	 if(aae030!=null && aae030 != ""){ 
	  document.all.aae030.value= aae030;
	 }
	 if(aae031!=null && aae031 != ""){ 
	 	document.all.aae031.value = aae031;
	 }
     if(aaa027!=null && aaa027 != ""){ 
	 	odin.setSelectValue("eae055",aaa027.toString().substr(0,2)); 
	 	odin.setSelectValue("aaa170",aaa027);
	 }
	 if(aae005!=null && aae005 != ""){ 
	 	document.all.eac101.value = aae005;
	 }
	 if(aae006!=null && aae006 != ""){ 
	 	document.all.aae006.value = aae006;
	 }
      
}





function checkRetrieAdminAudit1(response){
 
 
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.thisForm.reset();  
	
	var aac001 = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aac003.value = response.aac003;
	document.all.aac001.value = aac001;
 
	  var qemDTO = {};
	  qemDTO.aac001 = aac001;
 
      document.all.aae006.readOnly=false;
  	  odin.ext.getCmp('aaa170_combo').enable();
      odin.ext.getCmp('eae055_combo').enable();
      document.all.aka083.value =MDParam.param1;
      qemDTO.aka083=MDParam.param1;
       document.all.flaglbf.value =MDParam.param2; 
      qemDTO.flaglbf=MDParam.param2;
      
  	   getHisPatientVerifyInfo(qemDTO,succfun2,null,null,null);
 
	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
	
	//获取联系地址
	getKc54Eac015(aac001,getKc54Eac015Success,null);
}

function succfun2 (response){
	if((response.data.flag == "-1")){
      if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  } 
  
	} 

	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
        if(gridData[i].data.aae016=='4'){
        	gridData[i].data.ywlx = '修改';
        } else if(gridData[i].data.aae016=='5') {
        	gridData[i].data.ywlx = '删除';
        } else {
        	gridData[i].data.ywlx = '新增';
        }
        gridData[i].data.check=true;
        gridData[i].data.aac001=(response.data.hisPatientRelocatedList[i][0]).aac001;
        gridData[i].data.aac003=(response.data.hisPatientRelocatedList[i][3]).aac003;
        gridData[i].data.aae135=(response.data.hisPatientRelocatedList[i][3]).aae135;
		gridData[i].data.aae013=(response.data.hisPatientRelocatedList[i][0]).aae013;
		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
		gridData[i].data.aae007=(response.data.hisPatientRelocatedList[i][1]).aae007;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 
	  	var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	  	var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	 	var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 	var b="";
	 
		if(aae031=="0"){
			b="";
		}else{
		 	b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		}
		gridData[i].data.aae030=a;
		gridData[i].data.aae031=b;	
		gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
		gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
		gridData[i].data.aae189=(response.data.hisPatientRelocatedList[i][0]).aae189;
		gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
		gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
		if(response.data.hisPatientRelocatedList[i][2]!=null){
			gridData[i].data.aae011=(response.data.hisPatientRelocatedList[i][2]).operatorname;
		}
		gridData[i].data.aae036=odin.Ajax.formatDate((response.data.hisPatientRelocatedList[i][0]).aae036);
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}

function doQuery(){
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.thisForm.reset();  
	
	var aac001 = document.all.aac001.value;
//	document.all.eac001.value = response.eac001;
//	document.all.aac003.value = response.aac003;
//	document.all.aac001.value = aac001;
 
	var qemDTO = {};
	if(aac001!=null&&aac001!=""){
		qemDTO.aac001 = aac001;
	} else {
		qemDTO.aac001 = -1;
	}
 
    document.all.aae006.readOnly=false;
  	odin.ext.getCmp('aaa170_combo').enable();
  	odin.ext.getCmp('eae055_combo').enable();
	document.all.aka083.value =MDParam.param1;
	qemDTO.aka083=MDParam.param1;
	document.all.flaglbf.value =MDParam.param2; 
	qemDTO.flaglbf=MDParam.param2;
  
   	getHisPatientVerifyInfo(qemDTO,succfun3,null,null,null);
}

function succfun3 (response){

	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
        if(gridData[i].data.aae016=='4'){
        	gridData[i].data.ywlx = '修改';
        } else if(gridData[i].data.aae016=='5') {
        	gridData[i].data.ywlx = '删除';
        } else {
        	gridData[i].data.ywlx = '新增';
        }
        gridData[i].data.check=true;
        gridData[i].data.aac001=(response.data.hisPatientRelocatedList[i][0]).aac001;
        gridData[i].data.aac003=(response.data.hisPatientRelocatedList[i][3]).aac003;
        gridData[i].data.aae135=(response.data.hisPatientRelocatedList[i][3]).aae135;
		gridData[i].data.aae013=(response.data.hisPatientRelocatedList[i][0]).aae013;
		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
		gridData[i].data.aae007=(response.data.hisPatientRelocatedList[i][1]).aae007;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 
	  	var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	  	var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	 	var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 	var b="";
	 
		if(aae031=="0"){
			b="";
		}else{
		 	b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		}
		gridData[i].data.aae030=a;
		gridData[i].data.aae031=b;	
		gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
		gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
		gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
		gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
		if(response.data.hisPatientRelocatedList[i][2]!=null){
			gridData[i].data.aae011=(response.data.hisPatientRelocatedList[i][2]).operatorname;
		}
		gridData[i].data.aae036=odin.Ajax.formatDate((response.data.hisPatientRelocatedList[i][0]).aae036);
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}

function getKc54Eac015Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae006.value = response.data;
	}
}

function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae0142.value = response.data;
	}
}
function getTelToAcc001Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.tel.value = response.data;
	}
}
function getAae005dySuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae005dy.value = response.data;
	}
}

 
function succfun (response){
	if((response.data.flag == "-1")){
		if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
			odin.reset();
	  	} 
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.hisPatientRelocatedList.length);

	for(var i=0;i<response.data.hisPatientRelocatedList.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aae016=(response.data.hisPatientRelocatedList[i][0]).aae016;
		gridData[i].data.aae013=(response.data.hisPatientRelocatedList[i][0]).aae013;
		gridData[i].data.aae006=(response.data.hisPatientRelocatedList[i][1]).aae006;
		gridData[i].data.aae007=(response.data.hisPatientRelocatedList[i][1]).aae007;
	    gridData[i].data.aaa170=(response.data.hisPatientRelocatedList[i][1]).aaa130;
	 
	  	var aae030=(response.data.hisPatientRelocatedList[i][0]).aae030;
	  	var aae031=(response.data.hisPatientRelocatedList[i][0]).aae031;
	 	var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 	var b="";
	 
	 	if(aae031=="0"){
	 		b="";
	 	}else{
	 		b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
	 	}
		gridData[i].data.aae030=a;
		gridData[i].data.aae031=b;
		gridData[i].data.aaz267=(response.data.hisPatientRelocatedList[i][0]).aaz267;
		gridData[i].data.aaz308=(response.data.hisPatientRelocatedList[i][0]).aaz308;
		gridData[i].data.aae004=(response.data.hisPatientRelocatedList[i][1]).aae004;
		gridData[i].data.aae005=(response.data.hisPatientRelocatedList[i][1]).aae005;
		if(response.data.hisPatientRelocatedList[i][2]!=null){
			gridData[i].data.aae011=(response.data.hisPatientRelocatedList[i][2]).operatorname;
		}
		gridData[i].data.aae036=odin.Ajax.formatDate((response.data.hisPatientRelocatedList[i][0]).aae036);
	}
	gridStore.removeAll();
	gridStore.add(gridData);
	
}
 
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
 	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
 	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	document.all.aae006.value=ds.itemAt(rowIndex).get("aae006");
  	document.all.aae007.value=ds.itemAt(rowIndex).get("aae007");
  	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
  	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	var qemDTO={};
    	qemDTO.aaz267 = document.all.aaz267.value;
	getKc48(qemDTO,getKc48Success,null);
	getKc49(qemDTO,getKc49Success,null);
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

function doDbClick1(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
	document.all.aae006.value=ds.itemAt(rowIndex).get("aae006");
	document.all.aae007.value=ds.itemAt(rowIndex).get("aae007");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
  	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
  	var aac001 = document.all.aac001.value;
  	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
	//获取联系地址
	getKc54Eac015(aac001,getKc54Eac015Success,null);
	var qemDTO={};
		qemDTO.aaz267 = document.all.aaz267.value;
	getKc48(qemDTO,getKc48Success,null);
	getKc49(qemDTO,getKc49Success,null);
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

function doAudit(){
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
  	   return false;
  	}else{
  		document.all.auditFlag.value='1';
		odin.getGridJsonData("grid1");
        odin.submit(document.all.thisForm,doAuditSuccess,dofail);  
	   } 
	}
	
function noAudit(){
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
  	   return false;
  	}else{
  		document.all.auditFlag.value='-1';
		odin.getGridJsonData("grid1");
        odin.submit(document.all.thisForm,doAuditSuccess,dofail);  
	   } 
	}
	
function doAuditSuccess(){
	alert("审核成功！");
	odin.reset();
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
//信息更新
function doUpdate(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==null || aaz267<=0){
		odin.alert("请选择记录修改之后再进行更新操作");
		return;
	}
	save();
}
//信息保存
function doSave(){
	document.all.aaz267.value="";
	save();
}
function save(){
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
//    if(document.all.akb021_1.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//    	alert("定点机构实际名称1不能为空！");
//       return false; 
//    }
    
    var eac101 = document.all.eac101.value;
    if(eac101 != null && eac101!=''){
    	if(eac101.length != 11){
    		alert("医保联系手机长度必须为11位");
    		return false;
    	}
    }
   
    var thisTime =document.all.aae031.value.replace(/-/g,"");
  	var chrDTO={}
		chrDTO.aac001=document.all.aac001.value;
		chrDTO.aaz267=document.all.aaz267.value;
		chrDTO.aae031=thisTime;
		chrDTO.flaglbf=MDParam.param2;
		chrDTO.aka083=MDParam.param1;
	    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
	    chrDTO.eae020='27';//判断是否老办法人员
 	checkPatRelReg(chrDTO,succfun1,null,null,null);
}	

function doSaveSuccess(){
	alert("操作成功！");
	var qemDTO = {};
		qemDTO.aac001 = document.all.aac001.value;
	    qemDTO.eae020 = document.all.eae020.value ;
		odin.ext.getCmp('aaa170_combo').enable();
	  	odin.ext.getCmp('eae055_combo').enable();
	  	qemDTO.aka083=document.all.aka083.value;
	   	qemDTO.flaglbf=MDParam.param2;
	getHisPatientInfo(qemDTO,succfun,null,null,null);
 	document.all.thisForm.reset();  
	document.all.aac001.value=qemDTO.aac001;
	document.all.eae020.value  = qemDTO.eae020;
}
//删除信息
function deleteInfo(){
	if(document.all.aaz267.value != null){
		document.all.flag.value = "1";
		odin.submit(document.all.thisForm,delSuccess,dofail,null);
	}else{
		alert("请先选择异地安置登记信息！");
	}
}
 
function delSuccess(){
	alert("操作成功！");
	odin.ext.getCmp('grid1').store.removeAll();
	var	qemDTO={}
		qemDTO.aac001= document.all.aac001.value;
		qemDTO.eae020= document.all.eae020.value; 
		qemDTO.aka083=document.all.aka083.value;
		qemDTO.flaglbf=MDParam.param2;
	getHisPatientInfo(qemDTO,succfun,null,null,null);
	document.all.thisForm.reset();  
	document.all.aac001.value=qemDTO.aac001;
	document.all.eae020.value  = qemDTO.eae020;
	document.all.aae006.readOnly=false;
	odin.ext.getCmp('aaa170_combo').enable();
	odin.ext.getCmp('eae055_combo').enable();
}
//判断是不是电话号码
function isPhone(obj){
	var str=obj.value;
	var reg=/(^[0-9]{3,4}-[0-9]{3,8}$)|(^[0-9]{3,8}$)|(^([0-9]{3,4})[0-9]{3,8}$)|(^0{0,1}13[0-9]{9}$)/
	var flag = reg.test(str);
	if(flag == false){
		alert("电话号码有问题！");
		obj.value="";
	}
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
  	else if(response.data.lbfflag>0){
  		odin.confirm("该人员为老办法人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
  	}
  	else{
		lastsave();
  	}
}
function docheck(btn){
	if(btn=="ok"){
		lastsave();
    }
    else{
    	odin.reset();
    }
}
function lastsave(){
		document.all.flag.value = "2";//登记
    	document.all.aka083.value =MDParam.param1;
		odin.submit(document.all.thisForm,doSaveSuccess,dofail);	
}

function dofail (response){
   	odin.showErrorMessage(response);
   	odin.reset();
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
	
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function open1 (){
	document.all.akb021_1.value ='';
	document.all.akb0201.value  = '';
	document.all.akb022_1.value  = '';
}
function open2 (){
	document.all.akb021_2.value ='';
	document.all.akb0202.value  = '';
	document.all.akb022_2.value  = '';
}
function open3 (){
	document.all.akb021_3.value ='';
	document.all.akb0203.value  = '';
	document.all.akb022_3.value  = '';
}
function open4 (){
	document.all.akb021_4.value ='';
	document.all.akb0204.value  = '';
	document.all.akb022_4.value  = '';
}
	
function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010100","","aaz267 "+aaz267,true);
}

function printInfoNew(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010200","","aaz267 "+aaz267,true);
}
	

