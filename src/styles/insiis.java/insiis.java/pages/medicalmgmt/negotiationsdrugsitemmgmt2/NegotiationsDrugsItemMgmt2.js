	var fileNameSim = "谈判药品纳入门慢、门特支付情况表目录列表";
	var sheetNameSim ="谈判药品纳入门慢、门特支付情况表目录列表";
    var querySQLSim = "";
	
	function query2(){
		var oiDTO = {};
  		query(oiDTO,query2Success,null); 
	}
	
	function query2Success(response){
	 
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
		    grid1Data[i].data.aaz254=response.data[i].aaz254;
  			grid1Data[i].data.aaz239=response.data[i].aaz239;
  			grid1Data[i].data.ake001=response.data[i].ake001;
  			grid1Data[i].data.ake002=response.data[i].ake002;
  			grid1Data[i].data.aka070=response.data[i].aka070;
  			grid1Data[i].data.aae030=response.data[i].aae030;
  			if(response.data[i].aae031==null||response.data[i].aae031==""){
				var aae031="";
			} else {
				var aae031=response.data[i].aae031;
			}
  			grid1Data[i].data.aae031=aae031;
  			grid1Data[i].data.aae100=response.data[i].aae100;
  			grid1Data[i].data.aae013=response.data[i].aae013;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function expPersonInfo(){ 
		querySQLSim = "select aaz239 序号,ake001 药品编码,ake002 药品名称,aka070 剂型,aae030 开始时间,aae031 结束时间," +
				" Sbp_public.f_Get_Codeview('AAE100', aae100) 有效标志,aae013 备注 from ka32 ";
	
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aaz254.value=record.data.aaz254;
		document.all.aaz239.value=record.data.aaz239;
		document.all.ake001.value=record.data.ake001;
		document.all.ake002.value=record.data.ake002;	
		document.all.aka070.value=record.data.aka070;	
		document.all.aae030.value=record.data.aae030;
		document.all.aae031.value=record.data.aae031;
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.aae013.value=record.data.aae013;
	}
	
	function save(){
		odin.submit(document.NegotiationsDrugsItemMgmt2Form,doSuccess,null); 
	}
	
	function doSuccess(response){
		if(response.data=='-1'){
			alert("该目录已存在");
			return;
		}
  		alert("操作完成");
  		odin.reset();
  		query2();
  	}
  	
 


