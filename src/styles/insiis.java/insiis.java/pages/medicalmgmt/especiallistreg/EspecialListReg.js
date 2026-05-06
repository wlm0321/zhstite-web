 function save(){
 	 
  document.all.flag.value = "1";
  
 	if(document.all.ake001.value==null){
     	alert("申请目录不能为空！");
	    return false;   
    }
if(document.all.akc226.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("申请数量不能为空！");
	    return false;   
    }
   
    
    
    document.all.aae140.value =MDParam.param1;
 
 odin.submit(document.all.EspecialListRegForm,doSaveSuccess,null);
 }
 
 function doSaveSuccess(){
	alert("特药特检申请成功！");
	var MedDTO={};
	
	  
     MedDTO.aac001=document.all.aac001.value;
            odin.setSelectValue("ake0011","");
			document.all.ake001.value="";
			document.all.ake002.value="";
			document.all.akc226.value="";
			document.all.eke072.value="";
			document.all.akc030.value="";
     
     checkMsg(MedDTO,isTheBodySuccess,null,null,null);
	
	
	
}
 
 
 function deleteInfo(){
 	 
 	if(document.all.aaz267.value != ""){
 	 
		document.all.flag.value = "2";
	odin.submit(document.all.EspecialListRegForm,doSaveSuccess,null);
	}else{
		alert("此人无特药特检登记信息！");
		
	}
 
 }
 
 
 function checkRetrieAdminAudit(response){
	 odin.formClear(document.all.EspecialListRegForm);
	 	var gridStore=Ext.getCmp("grid1").store;
	  gridStore.removeAll();
	var MedDTO={};
	MedDTO.aac001=response.aac001;
		 
	 
    	document.all.aac001.value=MedDTO.aac001;
     var MedDTO={};
     MedDTO.aac001=document.all.aac001.value;
     checkMsg(MedDTO,isTheBodySuccess,null,null,null);
    /**		odin.ext.getCmp('grid1').store.removeAll();
    	var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
    	odin.setSelectValue("aka121","");
		odin.setSelectValue("eka003","0");
  		document.all.aaz267.value="";
		document.all.aae031.value="";
		document.all.ekz001.value="";
		document.all.eka002.value="";
		document.all.aae005.value="";
		document.all.aae013.value="";
		document.all.flag1.value="";
		checkMsgInfo(aac001,isTheBodySuccess,doFail);
		* **/
	}
	function isTheBodySuccess(response){
		
		if(response.data.flagKci2=="0"){
			alert("该人员该时间无住院信息");
			return;
		}
		    odin.setSelectValue("aae044",(response.data.kci2List)[0][0]);
			//document.all.aae044.value=(response.data.kci2List)[0][0];
			 
		    document.all.aaz107.value=(response.data.kci2List)[0][1];
		   
		    document.all.aae030.value=(response.data.kci2List)[0][2]; 
		       
		//        odin.setSelectValue("aka121",(response.data.kci2List)[0][3]);
		   document.all.aka121.value=(response.data.kci2List)[0][3]; 
		  
		    document.all.aka120.value=(response.data.kci2List)[0][4]; 
		
		    document.all.aaz217.value=(response.data.kci2List)[0][5]; 
		      if((response.data.kci2List)[0][6]!=null){
		      	 document.all.ake024.value=(response.data.kci2List)[0][6];
		      }
		 
		  document.all.akc190.value=(response.data.kci2List)[0][7]; 
		var gridStore=Ext.getCmp("grid1").store;
		if(response.data.flag=="0"){
		//	alert("无特药就诊信息");
		}else{
		 
		var gridData=new Array(response.data.kc20List.length); 
		for(var i=0;i<response.data.kc20List.length;i++){
			gridData[i]=new Ext.data.Record({});
			gridData[i].data.aaz267=(response.data.kc20List[i])[0].aaz267;
			gridData[i].data.ake001=(response.data.kc20List[i])[2].ake001;
			
			gridData[i].data.aaz217=(response.data.kc20List[i])[2].aaz217;
            gridData[i].data.aae044=(response.data.kc20List[i])[4].aae044;
            gridData[i].data.aaz107=(response.data.kc20List[i])[2].aaz107;
	        gridData[i].data.akc030=(response.data.kc20List[i])[2].akc030;//申请原因
	        gridData[i].data.eke072=(response.data.kc20List[i])[2].eke072;//申请医生
	    	gridData[i].data.aka121=(response.data.kc20List[i])[2].aka121;
	        gridData[i].data.aka120=(response.data.kc20List[i])[2].aka120;
	    	 
			gridData[i].data.akc226=(response.data.kc20List[i])[2].akc226;//申请数量
	    	gridData[i].data.eke066=(response.data.kc20List[i])[2].eke066;//核准数量
	 		gridData[i].data.aae127=(response.data.kc20List[i])[2].aae127;
							
	  
		    }
		    gridStore.removeAll();
	gridStore.add(gridData);
		}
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
	document.all.aaz267.value = ds.itemAt(rowIndex).get("aaz267");
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));

	document.all.aaz107.value = ds.itemAt(rowIndex).get("aaz107");
	document.all.akc030.value = ds.itemAt(rowIndex).get("akc030");
	document.all.eke072.value = ds.itemAt(rowIndex).get("eke072");
	document.all.aka121.value = ds.itemAt(rowIndex).get("aka121");

		odin.setSelectValue("aka120",ds.itemAt(rowIndex).get("aka120"));
	document.all.ake001.value = ds.itemAt(rowIndex).get("ake001");
	document.all.akc226.value = ds.itemAt(rowIndex).get("akc226");
	document.all.eke066.value = ds.itemAt(rowIndex).get("eke066");
	document.all.aae127.value = ds.itemAt(rowIndex).get("aae127");
	
}
	
	
	function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
	function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}
	function getInfoYP(record,index){
	    document.all.ake001.value=record.get('key');
	 	document.all.ake002.value=record.get('value');  
	}
	
	function openQueryYP(){
		var teyaoflag="1";
		var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do?teyaoflag="+teyaoflag,null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:32");
		if(rs){
			odin.setSelectValue("ake0011",rs.ake002);
			document.all.ake001.value=rs.ake001;
			document.all.ake002.value=rs.ake002;
		}
	}




