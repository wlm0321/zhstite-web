	var fileNameSim = "收费项目列表";
	var sheetNameSim ="收费项目列表";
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
 	
		    grid1Data[i].data.aaz321=response.data[i].aaz321;
  			grid1Data[i].data.aka120=response.data[i].aka120;
  			grid1Data[i].data.aka121=response.data[i].aka121;
  			grid1Data[i].data.ake001=response.data[i].ake001;
  			grid1Data[i].data.ake002=response.data[i].ake002;
  			grid1Data[i].data.ake101=response.data[i].ake101;
  			grid1Data[i].data.ake102=response.data[i].ake102;
  			grid1Data[i].data.aae030=response.data[i].aae030;
  			grid1Data[i].data.aae031=response.data[i].aae031;
  			grid1Data[i].data.eke008=response.data[i].eke008;
  			grid1Data[i].data.aae100=response.data[i].aae100; 
  			grid1Data[i].data.aae013=response.data[i].aae013;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function expPersonInfo(){ 
		querySQLSim = "select aaz321 病种付费ID, sbp_public.f_Get_Codeview('AKA120_BZ', aka120) 疾病编码, aka121 疾病名称," +
				"sbp_public.f_Get_Codeview('AKE001_BZ', ake001) 手术编码, ake002 手术名称,ake101 CQ、CG材料编码,ake102 CQ、CG材料名称, aae030 开始时间, aae031 结算时间," +
				"eke008 支付标准, sbp_public.f_Get_Codeview('AAE100', aae100) 有效标志,aae013 备注 from ka27";
	
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];

			document.all.aaz321.value=record.data.aaz321;
		document.all.aka121.value=record.data.aka121;
		
		odin.setSelectValue("aka120",record.data.aka120);
		document.all.ake002.value=record.data.ake002;	
		document.all.ake102.value=record.data.ake102;
		document.all.ake101.value=record.data.ake101;
		odin.setSelectValue("ake001",record.data.ake001);
		var a = record.data.aae030;
		document.all.aae030.value=a;//.substr(0,4)+"-"+a.substr(4,2)+"-"+a.substr(6,2);
		if(record.data.aae031!=null&&record.data.aae031!=""&&record.data.aae031!="0"){	
			var b = record.data.aae031;
		    document.all.aae031.value= b;//b.substr(0,4)+"-"+b.substr(4,2)+"-"+b.substr(6,2);
		}
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.eke008.value=record.data.eke008;
		if(record.data.aae013!=null&&record.data.aae013!=""){
			document.all.aae013.value=record.data.aae013;
		}
	}
	
	function save1(cxobj){
		 
	     var aae030 = document.all.aae030.value;
	     document.all.aae014.value = aae030.substr(0,4)+aae030.substr(5,2)+aae030.substr(8,2);
	     if(document.all.aae031.value!=null&&document.all.aae031.value!=""){
	     	var aae031 = document.all.aae030.value;
	     	document.all.aae015.value = aae031.substr(0,4)+aae031.substr(5,2)+aae031.substr(8,2);
	     }
		 odin.submit(document.MacroreformsForm,doSuccess,null); 
		
		 
	}
 function getIme1(){	
   	    var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='AKA120_BZ' and aaa102 = '"+document.all.aka120.value.replace(/(^\s*)|(\s*$)/g, "")+"'";
	 
	    params.sqlType = "SQL";
	  
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	     
	    var data = odin.ext.decode(req.responseText).data.data;   
	    
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		 
    		document.all.aka121.value=data[0].aaa103;
    		 
       }else{
       	document.all.ake002.value="";
       }
    }
        
	function doSuccess(response){
		 
		if(response.data=='-1'){
			alert("该病种名称的该手术类别已存在请修改");
			return;
		}
  		alert("保存成功！");
  		odin.reset();
  		query2();
  	}
  	function save2(cxobj){	
  	
		odin.reset();
  		query2();
	}
	function getAke002(){
		  
	       	var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='AKE001_BZ' and aaa102 = '"+document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "")+"'";
	 
	    params.sqlType = "SQL";
	  
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	     
	    var data = odin.ext.decode(req.responseText).data.data;   
	    
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		 
    		document.all.ake002.value=data[0].aaa103;
    		 
       }else{
       	document.all.ake002.value="";
       }
       
	}
	
	function valid(obj){
 
	  if (odin.round((obj.value-1),4)>0||odin.round((obj.value-(-1)),4)<1){
      alert("自负比例最大一最小零");
       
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

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


