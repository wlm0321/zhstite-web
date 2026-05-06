canSave= false;

var aaz002=null;

function doQuery(){
		 var aaz001=document.all.aaz001.value;
		var flag=document.all.flag.value;
		if(document.all.aaz001.value == null || document.all.aaz001.value == ''){
    		odin.alert("请先选择单位！");
    		return;
    	}		
		findOldageInfo(aaz001,flag,getInfoSuccess,failfun);		
	}
	
	function getInfoSuccess(response){
		canSave= true;												
		var addStore = Ext.getCmp('list').store;		
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac001 = response.data[i].aac001;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.eac001 = response.data[i].eac001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aae135 = response.data[i].aae135;				
				addData[i].data.aac004 = response.data[i].aac004;				
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.aae006 = response.data[i].aae006;
				addData[i].data.aae007 = response.data[i].aae007;
				addData[i].data.txgz = response.data[i].txgz;	
				addData[i].data.row1 = response.data[i].row1;				
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}		
	}	
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();	
	}	
	function save(){
		
		var aa=document.all.aa.value;
		var bb=document.all.bb.value;
		var cc =document.all.cc.value;
		if(confirm("是否打印异地生存调查信？")){
			
		}
		var addStore = Ext.getCmp('list').store;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			var aac001 = addStore.data.itemAt(i).get('aac001');
			var row1 =addStore.data.itemAt(i).get('row1');
			if(check == true){
						odin.billPrint("JX02010003","", " aac001 "+aac001+" row1 "+row1+ " aa "+aa +" bb "+bb+"  cc "+cc,false);				
			}		
		}		
    	odin.reset();
		
		
//		
//		
//		
//		var aae001=document.all.aae001.value;
//		
//		if(document.all.aae001.value == null || document.all.aae001.value == ''){
//    			odin.alert("请先输入信息") 
//    			canSave= false;
//    			return;     	  			  	
//    	}
//    	if(!canSave){
//			odin.alert("请先查询");
//		return;
//		}		
//		var addStore = Ext.getCmp('list').store;	
//		var aaa=0;	 
//		for(var i=0; i<addStore.data.length;i++){
//			var check = addStore.data.itemAt(i).get('check');
//			if(check == true){
//			aaa = aaa+1;
//			};		
//		}
//		if(aaa==0){
//			odin.alert("请先选中人员");
//					canSave= false;
//    				return;
//		}		
//		odin.getGridJsonData("list");
//	
//     	odin.submit(document.RemoteSurvivalDependantmgmtForm,saveSuccess,fail);		
//			
	}
//	
//	function saveSuccess(response){	
//		aaz002=response.data;	
//		odin.alert("保存成功",other);
//				
//	}	
//	 
//  	function other(){
//  		var aa=document.all.aa.value;
//		var bb=document.all.bb.value;
//		var cc =document.all.cc.value;
//		if(confirm("是否打印异地生存调查信？")){
//			
//		}
//		var addStore = Ext.getCmp('list').store;
//		for(var i=0; i<addStore.data.length;i++){
//			var check = addStore.data.itemAt(i).get('check');
//			var aac001 = addStore.data.itemAt(i).get('aac001');
//			var row1 =addStore.data.itemAt(i).get('row1');
//			if(check == true){
//						odin.billPrint("JX02010003","", " aac001 "+aac001+" row1 "+row1+ " aa "+aa +" bb "+bb+"  cc "+cc,false);				
//			}		
//		}		
//    	odin.reset();
//    }
	function fail(){
		odin.alert("保存失败");
		odin.reset();
	}
	 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }	
	function clear(){
	
	odin.reset();
	}

