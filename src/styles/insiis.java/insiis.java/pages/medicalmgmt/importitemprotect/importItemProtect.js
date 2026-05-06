function queryLoad(){
	var oiDTO = {};
  	startQuery(oiDTO,queryLoadSuccess,null); 
}
	
function queryLoadSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz231=(response.data[i])[0];
		grid1Data[i].data.ake001=(response.data[i])[1];
		grid1Data[i].data.ake002=(response.data[i])[2];
		grid1Data[i].data.aae030=(response.data[i])[3];
		grid1Data[i].data.aae031=(response.data[i])[4];
		grid1Data[i].data.aka057=(response.data[i])[5];
		grid1Data[i].data.eke006=(response.data[i])[6];
		grid1Data[i].data.aae100=(response.data[i])[7];
		grid1Data[i].data.aka031=(response.data[i])[9]; 			
		grid1Data[i].data.aae013=(response.data[i])[8];
		grid1Data[i].data.ake003=(response.data[i])[10];	
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
	
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.ake003.value = ds.itemAt(rowIndex).get("ake003");
	document.all.aaz231.value = ds.itemAt(rowIndex).get("aaz231");
	document.all.ake001.value = ds.itemAt(rowIndex).get("ake001");
	odin.setSelectValue("ake002",ds.itemAt(rowIndex).get("ake002"));
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	if(ds.itemAt(rowIndex).get("aae031") == null){
		document.all.aae031.value = "";
	}else{
		document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	}
	document.all.aka057.value = ds.itemAt(rowIndex).get("aka057");
	document.all.eke006.value = ds.itemAt(rowIndex).get("eke006");
	odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100"));
	odin.setSelectValue("aka031",ds.itemAt(rowIndex).get("aka031"));
	if(ds.itemAt(rowIndex).get("aae013") == null){
		document.all.aae013.value = "";
	}else{
		document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
	}	
}

  function doNew(){
  	document.all.ake003.value="";
  	document.all.aaz231.value="";
  	document.all.ake001.value="";
	document.all.ake002.value="";
	document.all.aae030.value="";
	document.all.aae031.value="";
	document.all.aka057.value="";
	document.all.eke006.value="";
	odin.setSelectValue("ake002","");
	odin.setSelectValue("aae100","");
	odin.setSelectValue("aka031","");
	document.all.aae013.value="";
  }



function doSave(){	
	odin.submit(document.ImportItemProtectForm,doSaveSuccess,null);
}
	
function doSaveSuccess(){
	alert("保存成功！");
	doNew();
	queryLoad();
}

function checkEka023(){	
 	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
    if (!re.test(document.all.aka057.value))
    {
        alert("请输入正数");
        document.all.aka057.value="";
        return false;
    }
    if (document.all.aka057.value>1||document.all.aka057.value<0)
    {
        alert("自负比例需在0-1之间");
        document.all.aka057.value="";
        return false;
    }
  }
	  
  function checkEka024(){	
 	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
    if (!re.test(document.all.eke006.value))
    {
        alert("请输入正数");
        document.all.eke006.value="";
        return false;
    }
    if (document.all.eke006.value>1||document.all.eke006.value<0)
    {
        alert("自负比例需在0-1之间");
        document.all.eke006.value="";
        return false;
    }
  }
  
	function getInfo(record,index){
		document.all.aaz231.value=record.get('key');
		document.all.ake002.value=record.get('value'); 
		var idDTO = {};
		idDTO.aaz231 = document.all.aaz231.value;
		idDTO.ake002 = document.all.ake002.value;
		queryCatalog(idDTO,queryCatalogSuccess,null);
	}
	
	function queryCatalogSuccess(response){
	  	document.all.aaz231.value=response.data.aaz231;
	  	document.all.ake001.value=response.data.ake001;
		document.all.aka057.value=response.data.aka057;
		document.all.eke006.value=response.data.eke006;
		document.all.aae030.value=response.data.aae030;
		odin.setSelectValue("aae100","1");
		odin.setSelectValue("aka031","1");
	}
	function openQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
		if(rs){
			odin.setSelectValue("ake002",rs.ake002);
			document.all.aaz231.value=rs.aaz231;
			document.all.ake002.value=rs.ake002;
			var idDTO = {};
			idDTO.aaz231 = document.all.aaz231.value;
			idDTO.ake002 = document.all.ake002.value;
			queryCatalog(idDTO,queryCatalogSuccess,null);
		}
	}
	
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
	if(obj.value<document.all.aae030.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

