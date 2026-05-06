

function findPersonInfo(response){
	document.all.aac001.value = response.aac001;
		aac001=response.aac001;
				PcheckAc43Aae140(aac001,"12",PcheckAc43Aae140Success,null);
}
function PcheckAc43Aae140Success(response){
		if(response.data!=1){
			alert("该人员不是居保人员！");
			odin.reset();
		}
		else{	
  					query();
  			}
		
	}
	
	
function getUnits(){
	 
	query();
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
	document.all.aaz001.value = rs.data.aaz001;
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
   	query();
    }
}
    var querySQLSim = "";  
     var list =new Array();

function  query(){

	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
//	var aae140 = document.all.aae140.value;
		if(document.all.aaz001.value == null || document.all.aaz001.value == ""){
		 aaz001 = "0";
	}
	if(document.all.aac001.value == null || document.all.aac001.value == ""){
 			aac001 = "0";
	}
		querySQLSim = "select ac01.eac001 社保编码,ac01.aae135 身份证,ac01.aac003 姓名,ac02.aaz159,ac20.aaz001 from Ac01 ac01,Ac02 ac02,Ac20 ac20 where ac02.aaz159=ac20.aaz159 and ac20.aae140 in('12','17')  and ac02.aac008='1' and ac02.aac001=ac01.aac001  and ac20.aaz001="+aaz001+" ";
		
	
	getPersonInfo(aac001,aaz001,querySuccess,null);	
	
}
function  querySuccess(response){
	var data=SysParam.sysdate;
		var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data = new Array();
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = true;
		grid1Data[i].data.aac001 = (response.data[i]).aac001;
		grid1Data[i].data.eac001 = (response.data[i]).eac001;
		grid1Data[i].data.aac003 = (response.data[i]).aac003;
		grid1Data[i].data.aaz001 = (response.data[i]).aac001;
		grid1Data[i].data.aae140 = (response.data[i]).aae140;
		grid1Data[i].data.eac040 = document.all.eac040.value;
		grid1Data[i].data.eac038 = document.all.eac038.value;
		grid1Data[i].data.aaz001 = (response.data[i]).aaz001;
		grid1Data[i].data.aae135 = (response.data[i]).aae135;
		grid1Data[i].data.aaz159 = (response.data[i]).aaz159;
		
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function clear(){
	  odin.reset();
	}

	
	function onSave(){
				var addStore = odin.ext.getCmp('grid1').store;
			var listData = new Array(); 
				var j=0; 
			for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				listData[j]={};	
				listData[j].check=addStore.data.itemAt(i).get('check');	
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae140=addStore.data.itemAt(i).get('aae140');
				listData[j].eac040=addStore.data.itemAt(i).get('eac040');
				listData[j].eac038=addStore.data.itemAt(i).get('eac038');
				listData[j].aaz001=addStore.data.itemAt(i).get('aaz001');
				listData[j].aaz001=addStore.data.itemAt(i).get('aaz001');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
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
  		
	
	odin.getGridJsonData("grid1");		
	odin.submit(document.JBgzjiexiForm,doSuccess,null);
	
	
	
	
	
}
    function doSuccess(response){
    	alert("保存成功");
//    	print(response.data);
//    	odin.reset();
    }
      function Print( ){
 		
	if(document.all.aac001.value==""||document.all.aac001.value==null){
    	document.all.aac001.value='0';
    }
    	
	if(document.all.aaz001.value==""||document.all.aaz001.value==null){
    	document.all.aaz001.value='0';
    }
 	var aac001=document.all.aac001.value;
	var aaz001=document.all.aaz001.value;
	var aae001=document.all.aae001.value;
    odin.billPrint("JX01010118"," "," AAC001 "+aac001+" AAZ001 "+aaz001+" EAC038 "+aae001,true);

      }


