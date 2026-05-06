function checkAka1201(){
	 
	 if(document.all.aac001.value==""){
	 	alert("请先选择人员");
	 }else{
		checkAka120(document.all.aka120.value,document.all.aac001.value,checkAka120Success,null,null,null)
	 }
}
function checkAka120Success(response){
	if(response.data.flag2==-1){
		//document.all.aaz267.value="";
 		document.all.aaz107.value="";	  
 		document.all.aae031.value="";
		odin.setSelectValue("aae044","");
		odin.setSelectValue("akb022","");
 	 	document.all.aae005.value="";
 	 	document.all.ekc030.value="";
 	 	document.all.ake024.value="";
	}
	else{
  		document.all.aaz267.value=(response.data.kc20List[0])[0].aaz267;
		document.all.ekz001.value=(response.data.kc20List[0])[1].ekz001;
		var aae030=(response.data.kc20List[0])[0].aae030;
		var aae031=(response.data.kc20List[0])[0].aae031;
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
		var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 
		document.all.aae030.value=a;
		document.all.aae031.value=b;
		gridData[k].data.aaz107=1;
		gridData[k].data.aaz107_1=0;
 	  	document.all.ake024.value=(response.data.kc20List[0])[1].ake024;
	  	document.all.ekc030.value=(response.data.kc20List[0])[1].ekc030;
	  	document.all.aae005.value=(response.data.kc20List[0])[1].aae005;
 		for(var i;i<response.data.kc20List.size();i++){
 			var aae044=(response.data.kc20List[i])[2].aae044;
 			var akb022=(response.data.kc20List[i])[2].akb022;
 			if((response.data.kc20List[0])[2].akc030=='中草药就诊'){
 				if(document.all.aaz107_1.value==0){
	 	 			document.all.aaz107_1.value=(response.data.kc20List[i])[1].aaz107;
	 				odin.setSelectValue("aae044_1",aae044);
	 				odin.setSelectValue("akb022_1",akb022);
 				}else{
 					document.all.aaz107_3.value=(response.data.kc20List[i])[1].aaz107;
	 				odin.setSelectValue("aae044_3",aae044);
	 				odin.setSelectValue("akb022_3",akb022);
 				}
 			}
 			else{
 				if(document.all.aaz107.value==1){
	 	 			document.all.aaz107.value=(response.data.kc20List[i])[1].aaz107;
	 				odin.setSelectValue("aae044",aae044);
	 				odin.setSelectValue("akb022",akb022);
 				}else{
 					document.all.aaz107_2.value=(response.data.kc20List[i])[1].aaz107;
	 				odin.setSelectValue("aae044_2",aae044);
	 				odin.setSelectValue("akb022_2",akb022);
 				}
 			}
 		}
		alert("已存在登记"); 
	}
}

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
    var projid = document.all.projid.value;	
  	odin.ext.getCmp('grid1').store.removeAll();
    document.all.thisForm.reset();
    document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
	if(projid != null && projid != "null"){
    	document.all.projid.value=projid;
    }
	checkMsgInfo(aac001,isTheBodySuccess,doFail);
	
	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
    var projid = document.all.projid.value;
    if(projid != null && projid != "null"){
    	getprojid(projid,getProjidSuccess,null);
    }
	
} 
function getProjidSuccess(response){
     
     var aae030=response.data[0].aae030;
	 var aae031=response.data[0].aae031;
	 var aka035=response.data[0].aka035;
	 if(aae030!=null && aae030 != ""){ 
	  document.all.aae030.value= aae030;
	 }
	 if(aae031!=null && aae031 != ""){ 
	 	document.all.aae031.value = aae031;
	 }
     if(aka035!=null && aka035 != ""){ 
	 	odin.setSelectValue("aka120",aka035);
	 }

}
function checkRetrieAdminAudits(response){
	if(response.aac001!=null){
		var aac001=response.aac001;
		var aac003=response.aac003;
	    document.all.aac001.value=aac001;
		document.all.aac003.value=aac003;
	}else{
		var aac001 = document.all.aac001.value;
		if(aac001==null || ""==aac001){
			aac001=-1;
		} 
	}
    
  	odin.ext.getCmp('grid1').store.removeAll();
    document.all.thisForm.reset();
    document.all.aac001.value=aac001;	
	checkMsgInfos(aac001,isTheBodysSuccess,doFail);
	
	//获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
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


    function isTheBodySuccess(response){
		if((response.data.flag == "-1")){
      		if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    	odin.reset();
	  		} 
		} 
		odin.ext.getCmp('grid1').store.removeAll();
		var nowDate=SysParam.sysdate;
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		var gridStore=Ext.getCmp("grid1").store;
 		var gridData=new Array();
 		var aaz267=null;
 		var k=0;
		for(var i=0;i<response.data.kc20List.length;i++){
			if(aaz267!=null&&aaz267!=(response.data.kc20List[i])[0].aaz267){
				k += 1;
			}
			if(aaz267==null || aaz267!=(response.data.kc20List[i])[0].aaz267){
				gridData[k]=new Ext.data.Record({});
	  			gridData[k].data.aaz267=(response.data.kc20List[i])[0].aaz267;
		  		var aae030=(response.data.kc20List[i])[0].aae030;
		  		var aae031=(response.data.kc20List[i])[0].aae031;
		  		 
				var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
				var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);
				gridData[k].data.aae030=a;
				gridData[k].data.aae031=b;
				gridData[k].data.aaz107=1;
				gridData[k].data.aaz107_1=0;
				gridData[k].data.ekz001=(response.data.kc20List[i])[1].ekz001;
				gridData[k].data.eka003=(response.data.kc20List[i])[1].eka003;
				gridData[k].data.aka121=(response.data.kc20List[i])[1].aka121;
				gridData[k].data.aka120=(response.data.kc20List[i])[1].aka120;
				gridData[k].data.aae005=(response.data.kc20List[i])[1].aae005;
				gridData[k].data.aae013=(response.data.kc20List[i])[1].aae013;
				gridData[k].data.aae016=(response.data.kc20List[i])[0].aae016;
				gridData[k].data.aaz308=(response.data.kc20List[i])[0].aaz308;
				gridData[k].data.gah001=(response.data.kc20List[i])[1].gah001;
				if((response.data.kc20List[i])[1].aaz107 != "0"){
				if((response.data.kc20List[i])[1].akc030=='中草药就诊'){
					if(gridData[k].data.aaz107_1==0){
						gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022;
					}else{
						gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
					}
				}
				else{
					if(gridData[k].data.aaz107==1){
						gridData[k].data.aaz107=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022=(response.data.kc20List[i])[2].akb022;
					}else if (gridData[k].data.aaz107_2 ==null && gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107){
							gridData[k].data.aaz107_2=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_2=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_2=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_1 ==0 &&gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107 && gridData[k].data.aaz107_2 !=(response.data.kc20List[i])[1].aaz107 ){
						    gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022; 
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
				}
				}
				gridData[k].data.ake024=(response.data.kc20List[i])[1].ake024;
				gridData[k].data.ekc030=(response.data.kc20List[i])[1].ekc030;
			 
				if((response.data.kc20List[i])[0].eka010==null){
					gridData[k].data.eka010='0';
				}else{
					gridData[k].data.eka010=(response.data.kc20List[i])[0].eka010;
				}
				if(response.data.kc20List[i][3]!=null){
					gridData[k].data.aae011=(response.data.kc20List[i])[3].operatorname;
				}
	        	gridData[k].data.aae036=odin.Ajax.formatDate((response.data.kc20List[i])[0].aae036);
			}
			else if(aaz267==(response.data.kc20List[i])[0].aaz267){
				if((response.data.kc20List[i])[1].aaz107 != "0"){
					if((response.data.kc20List[i])[1].akc030=='中草药就诊'){
						if(gridData[k].data.aaz107_1==0){
							gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022;
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
					}
					else{
						if(gridData[k].data.aaz107==1){
							gridData[k].data.aaz107=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_2 ==null && gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107){
							gridData[k].data.aaz107_2=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_2=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_2=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_1 ==0 &&gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107 && gridData[k].data.aaz107_2 !=(response.data.kc20List[i])[1].aaz107 ){
						    gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022; 
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
					}
				}
			}
			aaz267=(response.data.kc20List[i])[0].aaz267;
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
	function isTheBodysSuccess(response){
		if((response.data.flag == "-1")){
      		if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    	odin.reset();
	  		} 
		} 
		odin.ext.getCmp('grid1').store.removeAll();
		var nowDate=SysParam.sysdate;
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		var gridStore=Ext.getCmp("grid1").store;
 		var gridData=new Array();
 		var aaz267=null;
 		var k=0;
		for(var i=0;i<response.data.kc20List.length;i++){
			if(aaz267!=null&&aaz267!=(response.data.kc20List[i])[0].aaz267){
				k += 1;
			}
			if(aaz267==null || aaz267!=(response.data.kc20List[i])[0].aaz267){
				gridData[k]=new Ext.data.Record({});
	  			gridData[k].data.aaz267=(response.data.kc20List[i])[0].aaz267;
		  		var aae030=(response.data.kc20List[i])[0].aae030;
		  		var aae031=(response.data.kc20List[i])[0].aae031;
		  		
				var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
				var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);
				gridData[k].data.aae030=a;
				gridData[k].data.aae031=b;
				gridData[k].data.aaz107=1;
				gridData[k].data.aaz107_1=0;
				gridData[k].data.ekz001=(response.data.kc20List[i])[1].ekz001;
				gridData[k].data.eka003=(response.data.kc20List[i])[1].eka003;
				gridData[k].data.aka121=(response.data.kc20List[i])[1].aka121;
				gridData[k].data.aka120=(response.data.kc20List[i])[1].aka120;
				gridData[k].data.aae005=(response.data.kc20List[i])[1].aae005;
				gridData[k].data.aae013=(response.data.kc20List[i])[1].aae013;
				gridData[k].data.aae016=(response.data.kc20List[i])[0].aae016;
				gridData[k].data.aaz308=(response.data.kc20List[i])[0].aaz308;
				
				gridData[k].data.aae189=(response.data.kc20List[i])[0].aae189;
				gridData[k].data.gah001=(response.data.kc20List[i])[1].gah001;
				
				if((response.data.kc20List[i])[1].aaz107 != "0"){
				if((response.data.kc20List[i])[1].akc030=='中草药就诊'){
					if(gridData[k].data.aaz107_1==0){
						gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022;
					}else{
						gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
					}
				}
				else{
					if(gridData[k].data.aaz107==1){
						gridData[k].data.aaz107=(response.data.kc20List[i])[1].aaz107;
						gridData[k].data.aae044=(response.data.kc20List[i])[2].aae044;
						gridData[k].data.akb022=(response.data.kc20List[i])[2].akb022;
					}else if (gridData[k].data.aaz107_2 ==null && gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107){
							gridData[k].data.aaz107_2=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_2=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_2=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_1 ==0 &&gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107 && gridData[k].data.aaz107_2 !=(response.data.kc20List[i])[1].aaz107 ){
						    gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022; 
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
				}
				}
				gridData[k].data.ake024=(response.data.kc20List[i])[1].ake024;
				gridData[k].data.ekc030=(response.data.kc20List[i])[1].ekc030;
			 
				if((response.data.kc20List[i])[0].eka010==null){
					gridData[k].data.eka010='0';
				}else{
					gridData[k].data.eka010=(response.data.kc20List[i])[0].eka010;
				}
				if(response.data.kc20List[i][3]!=null){
					gridData[k].data.aae011=(response.data.kc20List[i])[3].operatorname;
				}
	        	gridData[k].data.aae036=odin.Ajax.formatDate((response.data.kc20List[i])[0].aae036);
			}
			else if(aaz267==(response.data.kc20List[i])[0].aaz267){
				    if((response.data.kc20List[i])[1].aaz107 != "0"){
					if((response.data.kc20List[i])[1].akc030=='中草药就诊'){
						if(gridData[k].data.aaz107_1==''){
							gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022;
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
					}
					else{
						if(gridData[k].data.aaz107==''){
							gridData[k].data.aaz107=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_2 ==null && gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107){
							gridData[k].data.aaz107_2=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_2=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_2=(response.data.kc20List[i])[2].akb022;
						}else if (gridData[k].data.aaz107_1 ==0 &&gridData[k].data.aaz107 !=(response.data.kc20List[i])[1].aaz107 && gridData[k].data.aaz107_2 !=(response.data.kc20List[i])[1].aaz107 ){
						    gridData[k].data.aaz107_1=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_1=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_1=(response.data.kc20List[i])[2].akb022; 
						}else{
							gridData[k].data.aaz107_3=(response.data.kc20List[i])[1].aaz107;
							gridData[k].data.aae044_3=(response.data.kc20List[i])[2].aae044;
							gridData[k].data.akb022_3=(response.data.kc20List[i])[2].akb022;
						}
					}
				    }
			}
			aaz267=(response.data.kc20List[i])[0].aaz267;
			if((response.data.kc20List[i])[0].aae016=='1'){
	    		gridData[k].data.ywlx = "新增";
	    	}else if((response.data.kc20List[i])[0].aae016=='4'){
	    		gridData[k].data.ywlx = "修改";
	    	}else if((response.data.kc20List[i])[0].aae016=='5'){
	    		gridData[k].data.ywlx = "删除";
	    	}
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
	
    function openQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
		if(rs){
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue('akb022',rs.akb022);		 
			odin.setSelectValue('aae044',rs.aae044);
		}	
	}
    function openQuery_1(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
		if(rs){
			document.all.aaz107_1.value=rs.aaz107;
			odin.setSelectValue('akb022_1',rs.akb022);		 
			odin.setSelectValue('aae044_1',rs.aae044);
		}	
	}
	 function openQuery_2(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
		if(rs){
			document.all.aaz107_2.value=rs.aaz107;
			odin.setSelectValue('akb022_2',rs.akb022);		 
			odin.setSelectValue('aae044_2',rs.aae044);
		}	
	}
	 function openQuery_3(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
		if(rs){
			document.all.aaz107_3.value=rs.aaz107;
			odin.setSelectValue('akb022_3',rs.akb022);		 
			odin.setSelectValue('aae044_3',rs.aae044);
		}	
	}
 	function success(response){
		alert("操作成功!");
		var nowDate=SysParam.sysdate;
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		document.all.aaz267.value="";
		document.all.aae030.value="";
		document.all.aae031.value="";		
		document.all.ekz001.value="";		
		odin.setSelectValue("aka120","");
		document.all.aka121.value="";
		document.all.eka003.value="";
		document.all.aae005.value="";
		document.all.aae013.value="";		
		document.all.aaz107.value="";
        odin.setSelectValue("akb022","");
        odin.setSelectValue("aae044","");
		document.all.aaz107_1.value="";
        odin.setSelectValue("akb022_1","");
        odin.setSelectValue("aae044_1","");
        document.all.aaz107_2.value="";
        odin.setSelectValue("akb022_2","");
        odin.setSelectValue("aae044_2","");
        document.all.aaz107_3.value="";
        odin.setSelectValue("akb022_3","");
        odin.setSelectValue("aae044_3","");
	    document.all.ake024.value="";
		document.all.ekc030.value="";
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
		checkMsgInfo(aac001,isTheBodySuccess,doFail);
	}
	function doFail(response){
		odin.showErrorMessage(response);
	}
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
//信息更新
function doUpdate(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==null || aaz267=='' || aaz267<=0 ){
		odin.alert("请选择记录修改之后再进行更新操作");
		return;
	}
	checkold();
}
//信息保存
function doSave(){
	document.all.aaz267.value="";
	checkold();
}
//判断是否老办法人员
function checkold(){
	var aae030=document.all.aae030.value;
	var infdto={};
		infdto.aac001=document.all.aac001.value;
		infdto.aae030=aae030.replace(/\s|\-/g, "");//去掉所有空格及"-"
		infdto.eae020='27';
	checklbf(infdto,succecheck,null);
}
function succecheck(response){
	if(response.data.lbfflag>0){
  		odin.confirm("该人员为老办法人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
	}
	else{
		save();	
	}
}
function docheck(btn){
	if(btn=="ok"){
		save();	
    }
    else{
    	odin.reset();
    }
}
function save(){
	if(document.all.aac001.value==""){
     	alert("请选择人员！");
	    return false;   
    }
    if(document.all.aka120.value==""){
     	alert("特殊病种不能为空！");
	    return false;   
    }
    if(document.all.aae030.value==""){
     	alert("开始日期不能为空！");
	    return false;
    }
//	if(document.all.aae044.value=="" && document.all.aae044_1.value=="" ){
//		alert("就诊医院不能为空！");
//		return false;   
//    }
//    if(document.all.aaz107.value=="" && document.all.aaz107_1.value=="" ){
//		alert("就诊医院不能为空！");
//		return false;   
//    }
    
    var eac101 = document.all.eac101.value;
    if(eac101 != null && eac101!=''){
    	if(eac101.length != 11){
    		alert("医保联系手机长度必须为11位");
    		return false;
    	}
    }
    
	document.all.flag.value="1";
	odin.submit(document.all.edrForm,success,null);
}

function audit(){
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
			odin.getGridJsonData("grid1");
			document.all.sh.value="1";	
			odin.submit(document.all.EspecialDiseaseRegSHForm,auditsuccess,null);
	  	}
}

function auditsuccess(response){
	alert("审核成功!"); 
	odin.reset();
}

function audit1(){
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
			odin.getGridJsonData("grid1");
			document.all.sh.value="2";
			odin.submit(document.all.EspecialDiseaseRegSHForm,auditsuccess,null);
	  	}
}



function deleteInfo(){
	document.all.flag.value="2";
	odin.submit(document.all.edrForm,success,null);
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
	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");			 
	document.all.ekz001.value=ds.itemAt(rowIndex).get("ekz001");		
	odin.setSelectValue("aka120",ds.itemAt(rowIndex).get("aka120"));
	document.all.aka121.value=ds.itemAt(rowIndex).get("aka121");
	document.all.eka003.value=ds.itemAt(rowIndex).get("eka003");
	document.all.aae005.value=ds.itemAt(rowIndex).get("aae005");
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
    document.all.eka010.value=ds.itemAt(rowIndex).get("eka010");
	var aaz107=ds.itemAt(rowIndex).get("aaz107");
	if(aaz107!=null && aaz107!=''){
		document.all.aaz107.value = aaz107;
        odin.setSelectValue("akb022",ds.itemAt(rowIndex).get("akb022"));
        odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
	}
	else{
		document.all.aaz107.value = '';
        odin.setSelectValue("akb022",'');
        odin.setSelectValue("aae044",'');
	}
	var aaz107_1=ds.itemAt(rowIndex).get("aaz107_1");
	if(aaz107_1!=null && aaz107_1!=''){
		document.all.aaz107_1.value = aaz107_1;
        odin.setSelectValue("akb022_1",ds.itemAt(rowIndex).get("akb022_1"));
        odin.setSelectValue("aae044_1",ds.itemAt(rowIndex).get("aae044_1"));
	}
	else{
		document.all.aaz107_1.value = '';
        odin.setSelectValue("akb022_1",'');
        odin.setSelectValue("aae044_1",'');
	}
	var aaz107_2=ds.itemAt(rowIndex).get("aaz107_2");
	if(aaz107_2!=null && aaz107_2!=''){
		document.all.aaz107_2.value = aaz107_2;
        odin.setSelectValue("akb022_2",ds.itemAt(rowIndex).get("akb022_2"));
        odin.setSelectValue("aae044_2",ds.itemAt(rowIndex).get("aae044_2"));
	}
	else{
		document.all.aaz107_2.value = '';
        odin.setSelectValue("akb022_2",'');
        odin.setSelectValue("aae044_2",'');
	}
	var aaz107_3=ds.itemAt(rowIndex).get("aaz107_3");
	if(aaz107_3!=null && aaz107_3!=''){
		document.all.aaz107_3.value = aaz107_3;
        odin.setSelectValue("akb022_3",ds.itemAt(rowIndex).get("akb022_3"));
        odin.setSelectValue("aae044_3",ds.itemAt(rowIndex).get("aae044_3"));
	}
	else{
		document.all.aaz107_3.value = '';
        odin.setSelectValue("akb022_3",'');
        odin.setSelectValue("aae044_3",'');
	}
    document.all.ake024.value=ds.itemAt(rowIndex).get("ake024");
	document.all.ekc030.value=ds.itemAt(rowIndex).get("ekc030");
	}
	function query(){}
	function clear(){}
	function getAka035(){
	var oiDTO={};
		oiDTO.aka120 =document.all.aka120.value;
		oiDTO.aac001=document.all.aac001.value;
	getAka035KeyAndValue(oiDTO,getAka035KeyAndValueSuccess,null); 
}

function getAka035KeyAndValueSuccess(response){
    for(var i=0;i<response.data.length;i++){
        odin.reSetSelectData('aka121',response.data);
	    odin.setSelectValue('aka121',response.data[i].value);
   }  
}
function getInfo(record,index){
	odin.setSelectValue("aae044",record.get('value'))
	document.all.aaz107.value=record.get('key');
}
function getInfo_1(record,index){
	odin.setSelectValue("aae044_1",record.get('value'))
	document.all.aaz107_1.value=record.get('key');
}
function getInfo_2(record,index){
	odin.setSelectValue("aae044_2",record.get('value'))
	document.all.aaz107_2.value=record.get('key');
}
function getInfo_2(record,index){
	odin.setSelectValue("aae044_2",record.get('value'))
	document.all.aaz107_2.value=record.get('key');
}
function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function printbl(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==null || aaz267==''){
		alert('请选择一条记录');
		return false;
	}
	odin.billPrint("JX03010038","","aaz267 "+aaz267,true);
}

function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010103","","aaz267 "+aaz267,true);
}  
    
    
    function open4(){
	odin.setSelectValue("aae044",'');
	document.all.aaz107.value  = '';
	odin.setSelectValue("akb022",'');
}
function open2 (){
	odin.setSelectValue("aae044_2",'');
	document.all.aaz107_2.value  = '';
	odin.setSelectValue("akb022_2",'');
}
function open1 (){
	odin.setSelectValue("aae044_1",'');
	document.all.aaz107_1.value  = '';
	odin.setSelectValue("akb022_1",'');
}
function open3 (){
	odin.setSelectValue("aae044_3",'');
	document.all.aaz107_3.value  = '';
	odin.setSelectValue("akb022_3",'');
}
    


