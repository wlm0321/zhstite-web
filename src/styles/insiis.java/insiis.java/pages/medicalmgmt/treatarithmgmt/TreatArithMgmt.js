	function query2(){
		var oiDTO = {};
  		query(oiDTO,query2Success,null); 
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.eke029=(response.data[i])[0];
  			grid1Data[i].data.eke030=(response.data[i])[1];
  			grid1Data[i].data.aae030=(response.data[i])[2];
  			grid1Data[i].data.aae031=(response.data[i])[3];
  			grid1Data[i].data.aae100=(response.data[i])[4];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.eke029.value=record.data.eke029;
		var eke029=record.data.eke029;
			if(eke029!=""){
			    queryInfo(eke029,queryInfoSuccess,null);
			}
	}
	
	function queryInfoSuccess(response){
		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.check=false;
  			grid2Data[i].data.eke029=response.data[i].eke029;
  			grid2Data[i].data.eke034=response.data[i].eke034;				
  			grid2Data[i].data.eka014=response.data[i].eka014;
  			grid2Data[i].data.aka101=response.data[i].aka101;	
  			grid2Data[i].data.eke061=response.data[i].eke061;
  			grid2Data[i].data.aka048=response.data[i].aka048;
  			grid2Data[i].data.aka049=response.data[i].aka049;
  			grid2Data[i].data.aka047=response.data[i].aka047;
  			grid2Data[i].data.eka009=response.data[i].eka009;
  			grid2Data[i].data.eke027=response.data[i].eke027;
  			grid2Data[i].data.aja003=response.data[i].aja003;
  			grid2Data[i].data.aja002=response.data[i].aja002;
  			grid2Data[i].data.eka013=response.data[i].eka013;
  			grid2Data[i].data.eke082=response.data[i].eke082;
  			grid2Data[i].data.aaz131=response.data[i].aaz131;
  		}  		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
	}
	
	function getInfo(grid,rowIndex,event){
		var ds=grid.store.data;
		odin.setSelectValue("eke034",ds.itemAt(rowIndex).get("eke034"));
		odin.setSelectValue("eka014",ds.itemAt(rowIndex).get("eka014"));
		//odin.setSelectValue("aka101",ds.itemAt(rowIndex).get("aka101"));
		document.all.eke061.value=ds.itemAt(rowIndex).get("eke061");
		document.all.aka048.value=ds.itemAt(rowIndex).get("aka048");
		document.all.aka049.value=ds.itemAt(rowIndex).get("aka049");
		document.all.aka047.value=ds.itemAt(rowIndex).get("aka047");
		document.all.eka009.value=ds.itemAt(rowIndex).get("eka009");
		document.all.eke027.value=ds.itemAt(rowIndex).get("eke027");
		document.all.aja003.value=ds.itemAt(rowIndex).get("aja003");
		
		document.all.aja002.value=ds.itemAt(rowIndex).get("aja002");
		document.all.eka013.value=ds.itemAt(rowIndex).get("eka013");
		odin.setSelectValue("eke082",ds.itemAt(rowIndex).get("eke082"));
		document.all.aaz131.value=ds.itemAt(rowIndex).get("aaz131");
	}
	
	function doDelete1(){
		var store = odin.ext.getCmp('grid2').store;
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
			var grid2Data=odin.getGridJsonData("grid2");					
			var taDTO={};		
			taDTO.grid2Data=grid2Data;
			doDelete(taDTO,doDeleteSuccess,null); 
		}			
	}
	
	function doDeleteSuccess(){
  		alert("删除成功");
  		odin.reset();
  	}
	
	function save1(){	
		if(document.all.eke029.value=="")
	  	    {
	  	       alert("请先选择要新增的待遇算法");
	  	       return false;   
	  	    }
		odin.getGridJsonData("grid2");
		odin.submit(document.TreatArithMgmtForm2,doSuccess,null); 		
	}
	
	function doSuccess(){
  		alert("操作完成");
  		odin.reset();
  	}
  	
  	function save2(){	
  		if(document.all.eke029.value=="")
	  	    {
	  	       alert("请先选择要新增的待遇算法");
	  	       return false;   
	  	    }
		//document.all.eke029.value=ds.itemAt(rowIndex).get("eke029");
		odin.setSelectValue("eke034","");
		odin.setSelectValue("eka014","");
		//odin.setSelectValue("aka101","");
		document.all.eke061.value="";
		document.all.aka048.value="";
		document.all.aka049.value="";
		document.all.aka047.value="";
		document.all.eka009.value="";
		document.all.eke027.value="";
		document.all.aja003.value="";		
		document.all.aja002.value="";
		document.all.eka013.value="";
		odin.setSelectValue("eke082","");
		document.all.aaz131.value="";
	}
	
	function checkEka023()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.aka047.value))
	    {
	        alert("请输入正数");
	        document.all.aka047.value="";
	        return false;
	    }
	    if (document.all.aka047.value>1||document.all.aka047.value<0)
	    {
	        alert("比例需在0-1之间");
	        document.all.aka047.value="";
	        return false;
	    }
	  }
	  
	  function checkEka024()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.eka009.value))
	    {
	        alert("请输入正数");
	        document.all.eka009.value="";
	        return false;
	    }
	    if (document.all.eka009.value>1||document.all.eka009.value<0)
	    {
	        alert("比例需在0-1之间");
	        document.all.eka009.value="";
	        return false;
	    }
	  }
	  
	  function checkEka013()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.eka013.value))
	    {
	        alert("请输入正数");
	        document.all.eka013.value="";
	        return false;
	    }
	    if (document.all.eka013.value>1||document.all.eka013.value<0)
	    {
	        alert("比例需在0-1之间");
	        document.all.eka013.value="";
	        return false;
	    }
	  }
	  
	  function checkAka048()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.aka048.value))
	    {
	        alert("请输入正数");
	        document.all.aka048.value="";
	        return false;
	    }
	  }
	  
	   function checkAka049()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.aka049.value))
	    {
	        alert("请输入正数");
	        document.all.aka049.value="";
	        return false;
	    }
	  }

