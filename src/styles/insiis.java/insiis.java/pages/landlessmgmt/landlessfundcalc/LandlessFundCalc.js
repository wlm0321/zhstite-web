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
     
     
      	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae003.value=data;
	document.all.aae035.value=SysParam.sysdate.format('Ymd');
}


    function getPersonInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }

function getPerInfo(response){
	document.all.aac001.value = response.aac001;
		aac001=response.aac001;
		checkAc43Aae140(aac001,"13",checkAc43Aae140Success,null);
}

  function checkAc43Aae140Success(response){
  			if(!response.data){
  					alert("该人员已经缴过一次被征地养老！");
  					odin.reset();
  			}else{
  					query();
  			}
  			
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
	var aae140 = '13';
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
	var aae035=(data.format('Ymd')).toString();
	var gridStore = Ext.getCmp("grid").store;
	var gridData = new Array(response.data.length);
	for(var i = 0; i < response.data.length; i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.check = true;
		gridData[i].data.aac001 = response.data[i].aac001;
		gridData[i].data.eac001 = response.data[i].eac001;
		gridData[i].data.aae135 = response.data[i].aae135;
		gridData[i].data.aac003 = response.data[i].aac003;
		gridData[i].data.aac004 = response.data[i].aac004;
		gridData[i].data.aac006 = response.data[i].aac006;
		gridData[i].data.eaa082 = response.data[i].eaa082;
		gridData[i].data.eaa083 = response.data[i].eaa083;
		gridData[i].data.aaz001 = response.data[i].aaz001;
		gridData[i].data.aaz157 = response.data[i].aaz157;
		gridData[i].data.aaz159 = response.data[i].aaz159;
		gridData[i].data.aae035 = aae035;
		gridData[i].data.aaz289 = response.data[i].aaz289;
		if(response.data[i].aic020=="0"){
			gridData[i].data.aic020 ="-----";
		}else{
			gridData[i].data.aic020 = response.data[i].aic020;
		}
	}
	gridStore.removeAll();
  	gridStore.add(gridData);
}

function save(){
		 var ybbj=document.all.ybbj.value;
		 var aae002=document.all.aae002.value;
		 if(aae002.length!=6){
		 	alert("公告时间应该填6位");
		 	return;
		 }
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
				listData[j].aaz157=addStore.data.itemAt(i).get('aaz157');
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].aaz289=addStore.data.itemAt(i).get('aaz289');
				listData[j].aae035=addStore.data.itemAt(i).get('aae035');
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
  		
  		
  		for(var k=0;k<addStore.data.length;k++){
  			var aae035=Ext.getCmp("grid").store.data.itemAt(k).get("aae035");
  			var eaa082=Ext.getCmp("grid").store.data.itemAt(k).get("eaa082");
  			var eaa083=Ext.getCmp("grid").store.data.itemAt(k).get("eaa083");
  			if(aae035==""||aae035==null){
  				alert("到帐时间不能为空");
  				return false;
  			}
  			if(eaa082==""||eaa082==null){
  				alert("被征地开始年月");
  				return false;
  			}
  			if(eaa083==""||eaa083==null){
  				alert("被征地结束年月");
  				return false;
  			}
  		}
	
	odin.getGridJsonData("grid");
	odin.submit(document.landlessfundcalcForm, saveSucc, null);
}

function saveSucc(response){
	alert("保存成功!");
	sele(response.data.opseno,seleSucc,null); 
	document.all.aaz002.value=response.data.aaz002;
	var aaz002=response.data.aaz002;
	 odin.loadPageInTab("A9D38858CF6CFBC5B294D5E68FDD72E1","/pages/landlessmgmt/landlessfundcalc/OpenlandlessFundSeeAction.do?aaz002="+aaz002+"",false,"");	
	odin.reset();
}
function seleSucc(response){
	if(response.data!='交易成功'&&!response.data.match('全民参保【交易成功】持卡库*')&&response.data!=''&&response.data!='此字段变更不发起交易'&&response.data!=null)
	alert(response.data);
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
	
	function aae035change(){
		var aae035=document.all.aae035.value;
		if(aae035.length!=8){
			alert("到账日期的格式不正确，形式如20100101");
			if(aae035.length==6){
				aae035=aae035+"01";
			}else{
				aae035="";
			}
			
			document.all.aae035.value=aae035;
		}
		var addStore = Ext.getCmp('grid').store;
		for(var i=0;i<addStore.data.length;i++){
			addStore.data.itemAt(i).set("aae035",aae035);
		}	
	}
	
	
	

