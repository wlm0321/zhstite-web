	function querySuccess(response){
     	var queryListStore=Ext.getCmp("queryList").store;
  		var queryListData=new Array(response.data.length);
  		//var aaz001=document.all.aaz001.value; 
  		for(var i=0;i<response.data.length;i++){
  			queryListData[i]=new Ext.data.Record({});
  			queryListData[i].data.ake003=response.data[i].ake003;
  			queryListData[i].data.ake001=response.data[i].ake001;
  			queryListData[i].data.ake002=response.data[i].ake002;
  			queryListData[i].data.aka061=response.data[i].aka061;
  			queryListData[i].data.aka074=response.data[i].aka074;
  			queryListData[i].data.eka018=response.data[i].eka018;
  			queryListData[i].data.aka057=response.data[i].aka057;
  			queryListData[i].data.eke001=response.data[i].eke001;
  			
  			
  		}       			
  		queryListStore.removeAll();
  		queryListStore.add(queryListData);  		
    }   
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
  
function doDbClick(){
		var grid=Ext.getCmp('queryList');
		//alert(grid == null);
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aaz107);
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	function query1(){
	document.all.flag.value='1' ;
	query();
	}
	function query(){
		//odin.ext.getCmp('queryList').store.removeAll();
		var ake003=document.all.ake003.value;
		var ake001=document.all.ake001.value;
		var ake002=document.all.ake002.value;
		var aka061=document.all.aka061.value;
		var eke039=document.all.eke039.value;
		var aae030=document.all.aae030.value;
		var akc021=document.all.akc021.value;
		var flag=document.all.flag.value;
		 
		var dto={};
			dto.ake003=document.all.ake003.value;
			dto.ake001=document.all.ake001.value;
			dto.ake002=document.all.ake002.value;
			dto.aka061=document.all.aka061.value;
			dto.eke039=document.all.eke039.value;
			dto.akc021=document.all.akc021.value;
			
			var aae030p=aae030.replace("-","");
		  	dto.aae030=aae030p.replace("-","");
			dto.flag=document.all.flag.value;
  		getProjectName(dto,querySuccess,null);
	}
	 function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa027','EAE056',null,filter);
		odin.setSelectValue("aaa027","");
	}
	
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function time(){	 
	var date=new Date();
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var yyyye=date.getFullYear();
	var ake010E=yyyye+"-"+mm+"-"+dd;
	document.all.aae030.value=ake010E;	
}


