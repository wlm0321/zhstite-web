var eka020_lx,eka020_ey;
var txje,aac001,eke054;
function checkRetrieAdminAudit(response){
	 
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.aac001.value = response.aac001; 
	document.all.aae133.value = response.aac003; 
	
}

function onQuery(){
	var qemDTO = {};
 
	 	if((document.all.aac001.value == null||document.all.aac001.value =="" )&&(document.all.aaz001.value == null||document.all.aaz001.value =="" )){
			alert("请先选择人员或者单位！");
			return false;
		}	 
	 if(document.all.aac001.value.replace(/(^\s*)|(\s*$)/g, "").length>0&&document.all.aaz001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	alert("单位，与人员只能选一项");
 	odin.reset();
 	 return;
 }
	var t=/(^[1-2]{1}[0-9]{2,4}$)/
	var a=document.all.aae001.value;
	 
	if(t.test(a)==false){
		alert("请先选择正确年度");
		return;
	}
	if(document.all.aae001.value>=2200||document.all.aae001.value<=1950){
		alert("请先选择正确年度");
		return;
	};
 
	qemDTO.aac001 = document.all.aac001.value;
  
	qemDTO.aae001 = document.all.aae001.value;
	qemDTO.aaz001 = document.all.aaz001.value;
 
	if(qemDTO.aae001 == "" || qemDTO.aae001 == null){
		return alert("请输入医保年度！");
	}		
	 
	query(qemDTO,querySuccess,null);
}

function querySuccess(response){
	 
	 var jine=0;
	 document.all.hjrs.value=response.data.length;
 
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=true;
		grid1Data[i].data.aaz001=(response.data[i])[0] ;
		grid1Data[i].data.eac001=(response.data[i])[1] ;
		grid1Data[i].data.aac003=(response.data[i])[2] ;
		grid1Data[i].data.elc007=(response.data[i])[3] ;
		grid1Data[i].data.aab004=(response.data[i])[4] ;
		grid1Data[i].data.aac001=(response.data[i])[5] ;
	 jine+=(response.data[i])[3];
   
   
	} 		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
 document.all.hjje.value=jine;
}







function isEmpty(){
 	
 }
 
function isHave(){
	var qemDTO = {};
	qemDTO.aac001 = document.all.aac0011.value;
	qemDTO.aae001 = document.all.aae001.value;
	if(qemDTO.aac001 == "" || qemDTO.aac001 == null){
		return alert("请先读卡！");
	}
	isAppGra(qemDTO,isAppGraSuccess,null);
}

function isAppGraSuccess(response){
	if(response.data == true){
		alert("该人员今年已提现！");
   		odin.reset();
   		return 0;
	}
	return 1;
}

function doQuerySuccess(response){
//	var sum1=0;
//	var sum2=0;
//	var sum3=0;
//	var sum4=0;
//	var sum5=0;
//	var sum6=0;
//	var sum7=0;
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aac001 = (response.data[i]).aac001;
		grid1Data[i].data.eac001 = (response.data[i]).eac001;
		grid1Data[i].data.aac003 = (response.data[i]).aac003;
		grid1Data[i].data.akc021 = (response.data[i]).akc021;
		grid1Data[i].data.eke054 = document.all.aae001.value;
		grid1Data[i].data.akb081 = (response.data[i]).akb081;
		grid1Data[i].data.elc007 = (response.data[i]).elc007;
		grid1Data[i].data.ake034 = (response.data[i]).ake034;
		grid1Data[i].data.ake043 = (response.data[i]).ake043;
		grid1Data[i].data.ake039 = (response.data[i]).ake039;
		grid1Data[i].data.ake029 = (response.data[i]).ake029;
		if((response.data[i]).akc021 == '31' || (response.data[i]).akc021 =='35'){
			grid1Data[i].data.eka020 = eka020_lx;
		}else{
			grid1Data[i].data.eka020 = eka020_ey;
		}
		if(Math.round(parseFloat(grid1Data[i].data.eka020 - grid1Data[i].data.elc007) * 100) / 100 >0){
			grid1Data[i].data.txje = Math.round(parseFloat(grid1Data[i].data.eka020 - grid1Data[i].data.elc007) * 100) / 100;
		}else{
			grid1Data[i].data.txje = 0;
		}	
//		sum1 = sum1 + grid1Data[i].data.akb081;
//		sum2 = sum2 + grid1Data[i].data.elc007;
//		sum3 = sum3 + grid1Data[i].data.txje;
//		sum4 = sum4 + grid1Data[i].data.ake034;
//		sum5 = sum5 + grid1Data[i].data.ake043;
//		sum6 = sum6 + grid1Data[i].data.ake039;
//		sum7 = sum7 + grid1Data[i].data.ake029;
		grid1Data[i].data.费用分组="点击合并";
  	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
//	document.all.zfy.value = Math.round(parseFloat(sum1)*100)/100;
//	document.all.sjbxfy.value = Math.round(parseFloat(sum2)*100)/100;
//	document.all.jlje.value = Math.round(parseFloat(sum3)*100)/100;
//	document.all.kfje.value = Math.round(parseFloat(sum4)*100)/100;
//	document.all.jzje.value = Math.round(parseFloat(sum5)*100)/100;
//	document.all.tcje.value = Math.round(parseFloat(sum6)*100)/100;
//	document.all.dbje.value = Math.round(parseFloat(sum7)*100)/100;
}
 

 

function doSave(){
var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	if((document.all.aae133.value == null||document.all.aae133.value =="" )||(document.all.aae136.value == null||document.all.aae136.value =="" )){
			alert("请输入领取人姓名，以及身份证号！");
			return false;
		}	
		
	if(document.all.aae136.value .length != 15 &&document.all.aae136.value.length != 18){
			alert("身份证输入位数有误!");
			document.all.aae135.focus();
		}		
		
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
	   
		odin.submit(document.PayForHrAndRslbForm,doSaveSuccess,null);
}
}


function doSaveSuccess(){
	alert("离休年终提现保存成功！");
		odin.ext.getCmp('grid1').store.removeAll();
//	odin.billPrint("YW03010005","","AAC001 "+document.all.aac001.value+" EKE054 "+document.all.eke054.value,true);
}

function choosebox1(){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(grid1Store.getCount());
	for(i=0;i<grid1Store.getCount();i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=true;
		grid1Data[i].data.aac001 = grid1Store.getAt(i).get('aac001');
		grid1Data[i].data.aac003 = grid1Store.getAt(i).get('aac003');
		grid1Data[i].data.akc021 = grid1Store.getAt(i).get('akc021');
		grid1Data[i].data.eke054 = grid1Store.getAt(i).get('eke054');
		grid1Data[i].data.akb081 = grid1Store.getAt(i).get('akb081');
		grid1Data[i].data.elc007 = grid1Store.getAt(i).get('elc007');
		grid1Data[i].data.ake034 = grid1Store.getAt(i).get('ake034');
		grid1Data[i].data.ake043 = grid1Store.getAt(i).get('ake043');
		grid1Data[i].data.eka020 = grid1Store.getAt(i).get('eka020');
		grid1Data[i].data.txje = grid1Store.getAt(i).get('txje');
 	}
 	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function choosebox2(){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(grid1Store.getCount());
	for(i=0;i<grid1Store.getCount();i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aac001 = grid1Store.getAt(i).get('aac001');
		grid1Data[i].data.aac003 = grid1Store.getAt(i).get('aac003');
		grid1Data[i].data.akc021 = grid1Store.getAt(i).get('akc021');
		grid1Data[i].data.eke054 = grid1Store.getAt(i).get('eke054');
		grid1Data[i].data.akb081 = grid1Store.getAt(i).get('akb081');
		grid1Data[i].data.elc007 = grid1Store.getAt(i).get('elc007');
		grid1Data[i].data.ake034 = grid1Store.getAt(i).get('ake034');
		grid1Data[i].data.ake043 = grid1Store.getAt(i).get('ake043');
		grid1Data[i].data.eka020 = grid1Store.getAt(i).get('eka020');
		grid1Data[i].data.txje = grid1Store.getAt(i).get('txje');		
 	}
 	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}


function itemQuerySuccess(response){
    itemData = new Array(response.data.length);
    for(var i=0;i<response.data.length;i++){
		itemData[i] = new Ext.data.Record({});
		itemData[i].data.aac001 = response.data[i].aac001;
		itemData[i].data.aac003 = response.data[i].aac003;
		itemData[i].data.akc021 = response.data[i].akc021;
		itemData[i].data.ake010 = response.data[i].ake010;
		itemData[i].data.aka130 = response.data[i].aka130;
		itemData[i].data.akb081 = response.data[i].akb081;
		itemData[i].data.akc264 = response.data[i].akc264;
		itemData[i].data.elc007 = response.data[i].elc007;
		itemData[i].data.ake034 = response.data[i].ake034;
		itemData[i].data.ake043 = response.data[i].ake043;
		itemData[i].data.ake039 = response.data[i].ake039;
		itemData[i].data.ake029 = response.data[i].ake029;
		itemData[i].data.aka069 = response.data[i].aka069;
		itemData[i].data.akc228 = response.data[i].akc228;
		itemData[i].data.ekc058 = response.data[i].ekc058;
	}
	var obj={};
	obj.itemData=itemData;
	window.showModalDialog(contextPath+"/pages/medicalmgmt/payforhrandrslb/PayForHrAndRslb_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");
}

