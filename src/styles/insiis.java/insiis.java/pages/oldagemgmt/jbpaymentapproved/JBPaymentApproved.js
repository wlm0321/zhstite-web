	////////////////////修改本次参保时间//////////////////////////
     function setTime(){
     	var time = document.all.aae003.value;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae003.value=SysParam.opym;
				return;
     	}
     } 
      var fileNameSim = "居保缴费人员导出";
	var sheetNameSim ="居保缴费人员导出";
	
    var querySQLSim = "";  
     var list =new Array();
      	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym.toString();

	document.all.aae001.value=data.substring(0,4);
	
}


    function getPersonInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }

function getPerInfo(response){
	document.all.aac001.value = response.aac001;
		aac001=response.aac001;
		PcheckAc43Aae140(aac001,"12",PcheckAc43Aae140Success,null);
		checkAc43Aae140(aac001,"12",checkAc43Aae140Success,null);
}
function PcheckAc43Aae140Success(response){
		if(response.data!=1){
			alert("该人员不是居保人员！");
			odin.reset();
		}
		
	}
  function checkAc43Aae140Success(response){
  			if(!response.data){
  					alert("该人员已经缴过一次城乡居民养老！");
  					odin.reset();
  			}else{
  					query();
  			}
  			
  }
function expMyExcelML(){                                                                                                                                                                       
                                                                                                                                                                                                      
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	    
		      //expExcel("grid");                                                                                         
		}

function orgSucc(){
	query();	
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
    	query();
    }
}

function query(){
		document.all.aab001_1.value=document.all.aab001.value;
	    document.all.aab004_1.value=document.all.aab004.value;
	    
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var aae003 = document.all.aae003.value;
	var aae140 = '12';
	querySQLSim = "select ac01.eac001 社保编码,ac01.aae135 身份证,ac01.aac003 姓名,sbp_public.f_Get_Codeview('AAC009',ac01.aac009) 户口性质,sbp_public.f_Get_Codeview('EAB030',ac01.eab030) 社区村,sbp_public.f_Get_Codeview('AAZ289', ac20.aaz289)  缴费档次,ac20.aic020 缴费基数 from Ac01 ac01,Ac02 ac02,Ac20 ac20 where ac02.aaz159=ac20.aaz159 and (ac20.aae140='12' ) and ac20.aac031='1' and ac02.aac008='1' and ac02.aac001=ac01.aac001 and ac20.aaz289>0 and ac20.aaz001="+aaz001+" and ac01.aac001 not in (select ac43.aac001 from Ac43 ac43 where ac43.aaz001="+aaz001+" and ac43.aae017 = '0' and ac43.eac002 = '0' and (ac43.aae140='12' ) and ac43.aae003 like '"+SysParam.opym.toString().substring(0,4)+"%') ";
	//alert(aae140 + "--" + MDParam.param1);
	if(aaz001 == null || aaz001 == ""){
		aaz001 = "0";
		aae003="0";
	}
	if(aac001 == null || aac001 == ""){
		aac001 = "0";
		if(aae003==null || aae003 == ""){
			aae003="0";
		}
	}
	if((aaz001 !=null || aaz001 != "")&&(aac001 == null || aac001 == "")){
		if(aae003==null || aae003 == ""){
			aae003="0";
		}
	}
	getPersonInfo(aac001,aaz001,aae140,aae003,getPersonInfoSucc,getPersonInfoFail);
}




function getPersonInfoSucc(response){
	var data=SysParam.sysdate;
	var aae035=(data.format('Y')).toString();
	var gridStore = Ext.getCmp("grid").store;
	var gridData = new Array();
	var l=0;
	for(var i = 0; i < response.data.length; i++){	
		gridData[l] = new Ext.data.Record({});
		gridData[l].data.check = true;
		gridData[l].data.aac001 = response.data[i].aac001;
		gridData[l].data.eac001 = response.data[i].eac001;
		gridData[l].data.aae135 = response.data[i].aae135;
		gridData[l].data.aac003 = response.data[i].aac003;
		gridData[l].data.aac004 = response.data[i].aac004;
		gridData[l].data.aac006 = response.data[i].aac006;
		gridData[l].data.eaa082 = response.data[i].eaa082;
		gridData[l].data.eaa083 = response.data[i].eaa083;
		gridData[l].data.aaz001 = response.data[i].aaz001;
		gridData[l].data.aaz157 = response.data[i].aaz157;
		gridData[l].data.aaz159 = response.data[i].aaz159;
		gridData[l].data.aae001 = document.all.aae003.value;
		gridData[l].data.aae035 = aae035;
		gridData[l].data.aac009 = response.data[i].aac009;
		gridData[l].data.aaz289 = response.data[i].aaz289;
		gridData[l].data.aae140 = response.data[i].aae140;
		gridData[l].data.aab033 = response.data[i].aab033;
		gridData[l].data.eac066 = response.data[i].eac066;
		gridData[l].data.aac013 = response.data[i].aac013;
		gridData[l].data.ezd001 = response.data[i].ezd001;
		gridData[l].data.aac008 = response.data[i].aac008;
		if(response.data[i].aic020=="0"){
			gridData[l].data.aic020 ="-----";
		}else{
			gridData[l].data.aic020 = response.data[i].aic020;
		}
		l++;
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}

function save(){
	
	    var addStore = Ext.getCmp('grid').store;	
		var listData = new Array(); 
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			
			if(check == true){
				listData[j]={};		
				listData[j].check=addStore.data.itemAt(i).get('check');		
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aac004=addStore.data.itemAt(i).get('aac004');
				listData[j].aac006=addStore.data.itemAt(i).get('aac006');
				listData[j].eaa082=addStore.data.itemAt(i).get('eaa082');
				listData[j].eaa083=addStore.data.itemAt(i).get('eaa083');
				listData[j].aaz001=addStore.data.itemAt(i).get('aaz001');
				if(addStore.data.itemAt(i).get('aic020')=="-----"){
					listData[j].aic020=0;
				}else{
					listData[j].aic020=addStore.data.itemAt(i).get('aic020');
				}
				listData[j].aac009=addStore.data.itemAt(i).get('aac009');
				listData[j].aaz157=addStore.data.itemAt(i).get('aaz157');
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].aaz289=addStore.data.itemAt(i).get('aaz289');
				listData[j].aae035=addStore.data.itemAt(i).get('aae035');
				listData[j].aab033=addStore.data.itemAt(i).get('aab033');
				listData[j].aae140=addStore.data.itemAt(i).get('aae140');
				listData[j].eac066=addStore.data.itemAt(i).get('eac066');
				listData[j].aac013=addStore.data.itemAt(i).get('aac013');
				listData[j].ezd001=addStore.data.itemAt(i).get('ezd001');
				j++;
			}
			
		}
		
 		if(j==0){
			odin.alert("请先选中人员");
    		return;
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		
  		
	
	odin.getGridJsonData("grid");
	odin.submit(document.jbpaymentapprovedform, saveSucc, null);
	
}

function saveSucc(response){
	//var aac001=	document.all.aac001.value;

	
	if(confirm("是否打印缴费联系单？")){
		
		for(var i=0;i<response.data.length;i++){
//		 alert(response.data[i].flag);
		 if(response.data[i].flag=='0'){
		 	  		odin.billPrint("JX01010111","","aac001 "+response.data[i].aac001,true);
		 	  		}else { 
		 	  			alert("您不能同时参加职保和居保！");
		 	  		}  		
				 }	
  			}
  	odin.alert("保存成功！");
		odin.reset(); 
	
}
function other(aac001){ 
	if(confirm("是否打印缴费联系单？")){
		
		for(var i=0;i<aac001.length;i++){
  		odin.billPrint("JX01010111","","aac001 "+aac001.data[i].aac001,true);}
		//odin.billPrint("JX01010113","","aac001 "+aac001,true);
		
  	}
	odin.reset(); 
}
//
////设置征收方式
//	function setAab033(){
//		var aab033 = document.all.aab033.value;
//		if(aab033 == null){
//			aab033 = "";
//		}
//		if(aab033=='7'){
//			odin.setSelectValue('eaa035','1');
//		}else{
//			odin.setSelectValue('eaa035','2');
//		}
//	}


///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
	}
	
	
	function aftereditor(e){
		var grid = e.grid;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var rowData=grid.store.getAt(row);
	    if(column == 13){
		   	odin.afterEditForEditGrid(e);
		   	var aaz289=rowData.get("aaz289");
		    getAaz289(aaz289,getAaz289Succ,null);
		     function getAaz289Succ(response){
		     	if(response.data!=null){
		     		rowData.set("aae180_upper",response.data.aae180_upper);
		     		rowData.set("aae180_lower",response.data.aae180_lower);
		     		rowData.set("aic020",response.data.aae180_upper);	
		     	}else{
		     		rowData.set("aae180_upper",0);
		     		rowData.set("aae180_lower",0);
		     		rowData.set("aic020","-----");	
		     	}
		    }
	    }
	    
	    if(column==15){
	    	var aae035=rowData.get("aae035");
	    	var data=SysParam.sysdate;
			var aae035_1=data.format('Ymd');
			if(aae035>aae035_1){
				alert("到账时间不能大于当前业务时间");
				rowData.set("aae035",aae035_1);
			}
	    }
	}
	
	
	
	function filter(e){
		var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        if(column==13){
        	findAaz289(findSucc,null);
        	function findSucc(response){
	        	var str = "aaa102 in("+response.data+")";
	        	odin.loadDataForSelectStore('aaz289_filter','AAZ289',null,str);
        	}
        }	
	}
	
	
	function aic020change(){
		var aic020=document.all.aic020.value;
		var addStore = Ext.getCmp('grid').store;
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("aic020",aic020);
		}	
	}
	
	function eaa083change(){
		var eaa083=document.all.eaa083.value;
		if(eaa083.length!=8){
			alert("日期的格式不正确，形式如20100101");
			if(eaa083.length==6){
				eaa083=eaa083+"01";
			}else{
				eaa083="";
			}
			
		
			
			document.all.eaa083.value=eaa083;
		}
			if(document.all.eaa083.value<document.all.eaa082.value){
				alert("开始日期不能大于结束日期");
			}else{
				document.all.eaa083.value="";
			}
	var addStore = Ext.getCmp('grid').store;
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("eaa083",eaa083);
		}
	}
	function eaa082change(){
		var eaa082=document.all.eaa082.value;
		if(eaa082.length!=8){
			alert("日期的格式不正确，形式如20100101");
			if(eaa082.length==6){
				eaa082=eaa082+"01";
			}else{
				eaa082="";
			}
			
			document.all.eaa082.value=eaa082;
		}
	var addStore = Ext.getCmp('grid').store;
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("eaa082",eaa082);
		}
	}
	

