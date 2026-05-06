function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);
	var today = new Date();
	var a = today.format('Y-m-d');
	if(obj.value>a){
		alert("不能大于今天!");
		obj.value=a;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function getInfo1(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
	}
function getInfo(){
	odin.ext.getCmp('grid').store.removeAll();
	if(document.all.eaz0081.value=="0"){
		document.all.cx.disabled=false;
		document.all.jr.disabled=false;
	}
	if(document.all.eaz0081.value=="1"){
		document.all.jr.disabled=true;
		document.all.cx.disabled=false;
		if(document.all.ake010_str.value==""){
			alert('请输入结算时间段!');
			return false;		
		}
	}
	if(document.all.eaz0081.value=="2"){
		document.all.jr.disabled=false;
		document.all.cx.disabled=true;
		if(document.all.ake010_str.value==""){
			alert('请输入结算时间段!');
			return false;		
		}
	}
	var medOrg=document.all.akb020.value;
	var startDate=document.all.ake010_str.value;
	var endDate=document.all.ake010_end.value;
	var eaz0081=document.all.eaz0081.value;
	var aeqDTO={};
	aeqDTO.medOrg=document.all.akb020.value;
	aeqDTO.startDate=document.all.ake010_str.value;
	aeqDTO.endDate=document.all.ake010_end.value;
	aeqDTO.eaz0081=document.all.eaz0081.value;
	expertVerify(aeqDTO,getInfoSuccess,doFail);
	}

  	function getInfoSuccess(response){
  		var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){		
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.ake010=response.data[i].ake010;
  			gridData[i].data.ekz003=response.data[i].ekz003;
  			gridData[i].data.aaz216=response.data[i].aaz216;
  			gridData[i].data.eaz008=response.data[i].eaz008;
  			gridData[i].data.eaz009=response.data[i].eaz009;
  			gridData[i].data.eaz011=response.data[i].eaz011; 
  			gridData[i].data.eaz012=response.data[i].eaz012;
  			gridData[i].data.akb020=response.data[i].aaz107;
  			gridData[i].data.eac001=response.data[i].eac001;
  			gridData[i].data.aac003=response.data[i].aac003;
  			gridData[i].data.aac004=response.data[i].aac004;
  			gridData[i].data.akc021=response.data[i].akc021;
  			gridData[i].data.aae030=response.data[i].aae030;
  			gridData[i].data.aae031=response.data[i].aae031;
  			gridData[i].data.eke052=response.data[i].eke052;
  			gridData[i].data.akb081=response.data[i].akb081;
  			gridData[i].data.eke060=response.data[i].eke060;
  			gridData[i].data.ake051=response.data[i].ake051;
  			gridData[i].data.ake039=response.data[i].ake039;
  			gridData[i].data.eke074=response.data[i].eke074;
  			if(response.data[i].ake039-response.data[i].eke074>=0){
  				gridData[i].data.cdefy=response.data[i].ake039-response.data[i].eke074;
  				}else{
  					gridData[i].data.cdefy=0;
  					}
  			gridData[i].data.ake024=response.data[i].ake024;   	
  			gridData[i].data.费用分组="点击合并";		
  			}  
		gridStore.removeAll();
  		gridStore.add(gridData);
  	}
function doFail(){
	
}
function doDbClick(grid,rowIndex,event){
	odin.ext.getCmp('grid2').store.removeAll();
	var ds=grid.store.data;
	document.all.ake010.value=ds.itemAt(rowIndex).get("ake010");
	document.all.eaz008.value=ds.itemAt(rowIndex).get("eaz008");
	document.all.eaz009.value=ds.itemAt(rowIndex).get("eaz009");
	document.all.eaz011.value=ds.itemAt(rowIndex).get("eaz011");
	document.all.ekz003.value=ds.itemAt(rowIndex).get("ekz003");
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	document.all.aaz216.value=aaz216;
	queryItemInfo(aaz216,itemQuerySuccess,null);
}

function itemQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.ake010=document.all.ake010.value;
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		grid1Data[i].data.akb020=(response.data.queryList_yp[i])[18];
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.kbje=(response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8];
		if((response.data.queryList_yp[i])[15] == null){
			grid1Data[i].data.akc265 = 0;
			grid1Data[i].data.akc269 = '0';
			grid1Data[i].data.aka075 = '3';
			grid1Data[i].data.aaz212 = 0;
		}else{
			grid1Data[i].data.akc265 = (response.data.queryList_yp[i])[15];
			grid1Data[i].data.akc269 = (response.data.queryList_yp[i])[16];
			grid1Data[i].data.aka075 = (response.data.queryList_yp[i])[17];
			grid1Data[i].data.aaz212 = (response.data.queryList_yp[i])[18];
		}	
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);

	var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.ake010=document.all.ake010.value;
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		grid2Data[i].data.akb020=(response.data.queryList_zl[i])[18];
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		grid2Data[i].data.kbje=(response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8];
		if((response.data.queryList_zl[i])[15] == null){
			grid2Data[i].data.akc265 = 0;
			grid2Data[i].data.akc269 = '0';
			grid2Data[i].data.aka075 = '3';
			grid2Data[i].data.aaz212 = 0;
		}else{
			grid2Data[i].data.akc265 = (response.data.queryList_zl[i])[15];
			grid2Data[i].data.akc269 = (response.data.queryList_zl[i])[16];
			grid2Data[i].data.aka075 = (response.data.queryList_zl[i])[17];
			grid2Data[i].data.aaz212 = (response.data.queryList_zl[i])[18];
		}	
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}
//审核通过
	function green(){
	var store = odin.ext.getCmp('grid').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  	    document.all.flag.value="1";
			odin.getGridJsonData("grid"); 		 
            odin.submit(document.all.expertForm,doSuccess,null);  
		   }
		}
	//审核不通过
	function red(){
		var store = odin.ext.getCmp('grid').store;
		  	var isCheck = false;
		  	for(i=0;i<store.getCount();i++){
		  	    var rs = store.getAt(i);
		  	    if(rs.get('check')==true){
		  	       isCheck = true;
		  	    }
		  	}
		  	if(isCheck==false){
		  	   alert("请选择数据");
		  	}else{
		  		document.all.flag.value="-1";
				odin.getGridJsonData("grid");	 
	            odin.submit(document.all.expertForm,doSuccess,null);  
			   }
		}
function openQuery(){
    var aac001='0';
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?value="+aac001+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("akb020",rs.aae044);
	}	
} 
function doSuccess(){
	alert("保存成功!");
	getInfo();
	odin.ext.getCmp('grid2').store.removeAll();
	odin.ext.getCmp('grid3').store.removeAll();
}
function doSave(){
	document.all.flag.value="3";
	odin.getGridJsonData("grid2"); 	
	odin.getGridJsonData("grid3");
	var store = odin.ext.getCmp('grid').store;
	if(store.getCount()==0){
		alert("没有可以操作的数据");
		return false;
	}
	if(!(document.all.eaz008.value=="1")){
		alert("该记录审核未通过");
		return false;
	}
	odin.submit(document.all.expertForm,doSuccess2,null); 
}
function doSuccess2(){
	alert("保存成功!");
	odin.ext.getCmp('grid2').store.removeAll();
	odin.ext.getCmp('grid3').store.removeAll();
	var aaz216=document.all.aaz216.value;
	queryItemInfo(aaz216,itemQuerySuccess,null);
}

