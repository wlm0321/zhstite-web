   var documpute = false;
     	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.end.value=data;
			document.all.eac156.value="1";
		document.all.checkednew.checked=true;
	
}
   
   var aac001,aaz001;
   function doSelect(record){	
		 aac001 = record.aac001;
		document.all.aac001.value = aac001;
		getOrg(aac001,getOrgSuccess,failfun);		
	}
	
	 /////////////////////回调失败//////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function getOrgSuccess(response){
		odin.reSetSelectData('aaz001',response.data);
		odin.setSelectValue('aaz001', response.data[0].key);
		document.all.aab004.value=response.data[0].value;
		aaz001=document.all.aaz001.value;
		if(aaz001!=null){
			searchInsure(aac001,aaz001,searchInsureSuccess,failfun);
			aab001Info(aaz001,aab001InfoSucc,null);
		}	
	}
	function aab001InfoSucc(response){
		if(response.data){
			document.all.aab001.value=response.data;
		}
	}

	function searchInsureSuccess(response){
		var ab02Store=Ext.getCmp("ac20").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;	
  			ab02Data[i].data.eac066=response.data[i].eac066;	
  			ab02Data[i].data.aaz289=response.data[i].aaz289;	
  			ab02Data[i].data.aaa027=response.data[i].aaa027;
  			ab02Data[i].data.aaz157=response.data[i].aaz157;
  			ab02Data[i].data.aaz159=response.data[i].aaz159;
  			ab02Data[i].data.aic020_1=response.data[i].aic020;	
  			ab02Data[i].data.aae180_upper=response.data[i].aae180_upper;
			var aae180_upper=response.data[i].aae180_upper;
			ab02Data[i].data.aae180_lower=response.data[i].aae180_lower;
			var aae180_lower=response.data[i].aae180_lower;
			ab02Data[i].data.aic020=0;
//			if(response.data[i].aae140=='20'||response.data[i].aae140=='21'||response.data[i].aae140=='22'||response.data[i].aae140=='23'){
//					getEaa023(getEaa023Succfun,null);
//			}else{
//				if(aae180_upper > aic020 && aic020 > aae180_lower){
//					ab02Data[i].data.aic020_1=aic020;
//				}else if(aic020 < aae180_lower){
//					ab02Data[i].data.aic020=aae180_lower;
//				}else if(aae180_upper < aic020){
//						ab02Data[i].data.aic020=aae180_upper;
//				}
	//		}
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
	}
	
	function getEaa023Succfun(response){
				var eaa023=response.data;
				 var addDate=Ext.getCmp('ac20').store;
				if(eaa023==''||eaa023==null||eaa023==0){
					var aic020=document.all.aic020.value;
					for(var i=0;i<addDate.data.length; i++){
						if(addDate.data.itemAt(i).get("aae140")=='20'||addDate.data.itemAt(i).get("aae140")=='21'||addDate.data.itemAt(i).get("aae140")=='22'||addDate.data.itemAt(i).get("aae140")=='23'){
						 	var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
							var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
							if(aae180_upper>aic020 && aic020>aae180_lower){
								addDate.data.itemAt(i).set("aic020",aic020);
							}else if(aic020<aae180_lower){
								addDate.data.itemAt(i).set("aic020",aae180_lower);
							}else if(aae180_upper<aic020){
								addDate.data.itemAt(i).set("aic020",aae180_upper);
							}
						}
					}
				}else{
					for(var i=0;i<addDate.data.length; i++){
						if(addDate.data.itemAt(i).get("aae140")=='20'||addDate.data.itemAt(i).get("aae140")=='21'||addDate.data.itemAt(i).get("aae140")=='22'||addDate.data.itemAt(i).get("aae140")=='23'){
							 addDate.data.itemAt(i).set("aic020",eaa023);
						}
					}
				}
		}
	
	
function changes(e){
 	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae140")=='20'||rowData.get("aae140")=='21'||rowData.get("aae140")=='22'||rowData.get("aae140")=='23'){
    	if(column==11){
    		var aic020=document.all.eac084.value;
	   		if(rowData.get("aic020")==aic020){
	   			 e.cancel = false;
	   		}else{
	   			e.cancel=true;
	   		}	
	   }
    }
 }
	
	
function aic020changes(e){
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
    var aic020=rowData.get("aic020");
    var aae180_lower=rowData.get("aae180_lower");
    var aae180_upper=rowData.get("aae180_upper");
    if(aae180_upper>aic020 && aic020>aae180_lower){
		rowData.set("aic020",aic020);
	}else if(aic020<aae180_lower||aic020==aae180_lower){
		rowData.set("aic020",aae180_lower);
	}else if(aae180_upper<aic020||aae180_upper==aic020){
		rowData.set("aic020",aae180_upper);
	}
}
	
function setEac084(){
	var aic020=document.all.eac084.value;
	var i;
		var addDate=Ext.getCmp('ac20').store;
		for(i=0;i<addDate.data.length; i++){
//			if(addDate.data.itemAt(i).get("aae140")=='20'||addDate.data.itemAt(i).get("aae140")=='21'||addDate.data.itemAt(i).get("aae140")=='22'||addDate.data.itemAt(i).get("aae140")=='23'){
//				getEaa023(getEaa023Succfun,null);
//			}else{
				
				var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
				var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
				if(aae180_upper>aic020 && aic020>aae180_lower){
					addDate.data.itemAt(i).set("aic020",aic020);
				}else if(aic020<aae180_lower||aic020==aae180_lower){
					addDate.data.itemAt(i).set("aic020",aae180_lower);
				}else if(aae180_upper<aic020||aae180_upper==aic020){
					addDate.data.itemAt(i).set("aic020",aae180_upper);
				}
		//	}
		}
}
	
	function doReset(){
		odin.reset();
		return true;
	}
	function query(){
		var aaz001_new=document.all.aaz001.value;
		searchInsure(aac001,aaz001_new,searchInsureSuccess,null);
	}
	function compute(){
		calculate();
	}
	
		
	function save(){
		var addDate=Ext.getCmp('ac20').store;
		if(addDate.data.length==0){
			alert("没有可以调整的险种");
			return false;
		}
		for(var i=0;i<addDate.data.length; i++){
			var aic020=addDate.data.itemAt(i).get("aic020");
			var check=addDate.data.itemAt(i).get("check");
			if(check==true&&aic020=="0"){
				alert("调整后的基数不能为0");
				return false;
			}
		}
		var j=0;
		for(var i=0;i<addDate.data.length; i++){
			var check=addDate.data.itemAt(i).get("check");
			if(check==true){
				j=1;
				break;
			}
		}
		if(j==0){
			alert("请先勾选要调整基数的险种");
			return false;
		}
		
		var eae013=document.all.eae013.value;
		if(eae013!="1"){
			document.all.eae013.value="0";
		}
		var eac156=document.all.eac156.value;
		if(eac156!="1"){
			document.all.eac156.value="0";
		}
		
		if(eae013!="1"&&eac156!="1"){
			alert("请选择是否调整历史或当前缴费基数");
			return;
		}
		odin.getGridJsonData("ac20");
		odin.getGridJsonData("time");
		odin.submit(document.ContrBaseAdjApplyybForm,doSuccess,null);
	} 

	function doSuccess(rm){
  		odin.alert("保存成功",doOther);
  
  	}
    function doOther(){
       odin.reset();	
    }
	function clear(){
  		odin.reset();
		return true;
  	}
	

	function doAddAll(){
	var grid = Ext.getCmp('ab02');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
}

    function doRemoveAll(){
	var grid = Ext.getCmp('ab02');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
}
	
function setAae003(){
	var begin=document.all.begin.value;
	var end=document.all.end.value;
	var data=SysParam.opym;
	var date=data;
	if(begin!='' && end==''){
		return false;
	}else if(begin=='' && end!=''){
		return false;
	}else if(begin!='' && end!=''){
		if(parseFloat(begin)>parseFloat(end)){
			alert("起始时间大于结束时间");
			document.all.begin.value="";
			return false;
		}else if(parseFloat(begin)<parseFloat(end)){//改历史缴费基数
			document.all.checked.checked=true;
			document.all.eae013.value="1";
			if(parseFloat(end)==parseFloat(date)){
				document.all.eac156.value="1";
				document.all.checkednew.checked=true;
			}
			var ab02Store=Ext.getCmp("time").store;
  			ab02Store.removeAll();
			var j=0;
			while(begin<=end){
				odin.addGridRowData('time',{check:true,aae003:begin});
				begin=Date.addMonthYM(begin,1);
				begin=""+begin;
				if(begin.length==4){
					begin='19'+begin;
				}
				j++;
			}
		}else if(parseFloat(begin)==parseFloat(date)&&parseFloat(end)==parseFloat(date)){//只改当前缴费基数
			document.all.eac156.value="1";
			document.all.checkednew.checked=true;
			document.all.checked.checked=false;
			document.all.eae013.value="0";
		}
	} 
	
}


function setEnd(){
	var end=document.all.end.value;
	var begin=document.all.begin.value;
	if(begin!=null&&begin!=""){
		if(begin>end){
			alert("起始时间大于结束时间");
			document.all.end.value="";
			return false;
		}
	}
	var data=SysParam.opym;
	var date=data;
	if(end>date){
		alert("结束时间不能大于当前时间");
		document.all.end.value=date;
			document.all.eac156.value="1";
		document.all.checkednew.checked=true;
		return false;
	}else if(end==date){
		document.all.eac156.value="1";
		document.all.checkednew.checked=true;
	}else if(end!=date){
		document.all.checkednew.checked=false;
		document.all.eac156.value="0";
	}
	
		var ab02Store=Ext.getCmp("time").store;
  			ab02Store.removeAll();
			var j=0;
			while(begin<=end){
				odin.addGridRowData('time',{check:true,aae003:begin});
				begin=Date.addMonthYM(begin,1);
				begin=""+begin;
				if(begin.length==4){
					begin='19'+begin;
				}
				j++;
			}
}






    var sum=1;
    function changeFlag1(){
    	sum++;
    	if(sum%2==0){
    		document.all.eac156.value="1";
    	}else{
    		document.all.eac156.value="0";
    	}
    }
	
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

