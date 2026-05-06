	///////////////////定点医疗机构查询///////////
	function openQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
		if(rs){
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("aae044",rs.aae044);
		}	
	}
	function getInfo(record,index){
		document.all.aaz107.value=record.get('key');
		document.all.akb020.value=record.get('value'); 
	}
	////////////////时间格式调整///////////////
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
		if(obj.value==""){
			return false;
		}
		if(obj.value<document.all.ake010bg.value){
			alert("开始时间不能大于结束时间！");
			obj.value="";
		}
	}
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	//查询结算信息
	function onQuery(){
		var queryDTO = {};
		queryDTO.aae001 = document.all.aae001.value; 
		queryDTO.ake010bg = document.all.ake010bg.value; 
		queryDTO.ake010ed = document.all.ake010ed.value; 
		queryDTO.aaz107 = document.all.aaz107.value; 
		query(queryDTO,querySuccess,null);
	}
	//查询信息返回
	function querySuccess(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.aae016=(response.data[i])[0];
			grid1Data[i].data.akb020=(response.data[i])[1];
			grid1Data[i].data.aae044=(response.data[i])[2];
			grid1Data[i].data.eke087=(response.data[i])[3];
			grid1Data[i].data.eke090=(response.data[i])[4];
			grid1Data[i].data.eke088=(response.data[i])[5];
			grid1Data[i].data.eke089=(response.data[i])[6];
			grid1Data[i].data.aaz107=(response.data[i])[7];
			grid1Data[i].data.aae001=(response.data[i])[8];
			grid1Data[i].data.ekz036=(response.data[i])[9];
		} 		
		grid1Store.removeAll();
		grid1Store.add(grid1Data);
	}
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.akb020.value=record.data.akb020;
		document.all.aae0441.value=record.data.aae044;
		document.all.eke087.value=record.data.eke087;
		document.all.eke090.value=record.data.eke090;
		document.all.eke088.value=record.data.eke088;
		document.all.ekz036.value=record.data.ekz036;		
	}
	
	function doSave(){
		document.all.flag.value = "1";
		odin.submit(document.AllocateExamVerifyForm,doSaveSuccess,null);
	}
	
	function doSaveSuccess(){
		alert("审核通过！");
		//odin.billPrint("YW03010001","","JZID "+response.data.aaz217,true);
		onQuery();
	}
	
	function unSave(){
		document.all.flag.value = "2";
		odin.submit(document.AllocateExamVerifyForm,unSaveSuccess,null);	
	}
	
	function unSaveSuccess(){
		alert("审核不通过！");
		onQuery();
	}
	

