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
 	
		    grid1Data[i].data.eka007=response.data[i].eka007;
  			grid1Data[i].data.aka110=response.data[i].aka110;
  			grid1Data[i].data.ake003=response.data[i].ake003;
  			grid1Data[i].data.aka069=response.data[i].aka069;
  			grid1Data[i].data.aka065=response.data[i].aka065;
  			grid1Data[i].data.aka063=response.data[i].aka063;
  			grid1Data[i].data.aka066=response.data[i].aka066;
  			grid1Data[i].data.eka006=response.data[i].eka006;
  			grid1Data[i].data.aae100=response.data[i].aae100; 			
  			grid1Data[i].data.eka034=response.data[i].eka034;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function expPersonInfo(){ 
		querySQLSim = "select eka007 中心收费编码,aka110 收费名称,sbp_public.f_Get_Codeview('AKE003', ake003) 收费项目种类,aka069 自负比例,sbp_public.f_Get_Codeview('AKA065', aka065) 收费项目等级,sbp_public.f_Get_Codeview('AKA063', aka063) 收费类别,aka066 拼音简码,eka006 五笔码,sbp_public.f_Get_Codeview('AAE100', aae100) 状态 from ka05";
	
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];

			document.all.eka007.value=record.data.eka007;
		document.all.aka110.value=record.data.aka110;
		
		odin.setSelectValue("ake003",record.data.ake003);
		document.all.aka069.value=record.data.aka069;	
		odin.setSelectValue("aka065",record.data.aka065);
		odin.setSelectValue("aka063",record.data.aka063);
		document.all.aka066.value=record.data.aka066;	
		document.all.eka006.value=record.data.eka006;
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.eka034.value=record.data.eka034;
	}
	
	function save1(cxobj){
		  	   if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		
	  	if(document.all.eka034.value == "" || document.all.eka034.value == null){
			if(document.all.biaoji.value != 1 ){
				alert("要新增项目请先点击新增按钮");
				odin.reset(); 
				return;
			}
		}	
	 
		 odin.submit(document.PaymentItemMgmtForm,doSuccess,null); 
		
		 
	}
		function getIme1()
    {	

    	var aka110;
    	aka110=document.all.aka110.value.replace(/(^\s*)|(\s*$)/g, "");
    	 
     
    if(aka110.substr(aka110.length-1,aka110.length)=='%') {
    	   
	   aka110=aka110.substr(0,aka110.length-1);
	   } 
    	if(aka110!=""){ 
			getIme(aka110,getImeSuccess,null);
		}
    }
        function getImeSuccess(response){
        document.all.aka066.value=response.data.aka020;
        document.all.eka006.value=response.data.aka021;		
	}
	function doSuccess(response){
		 
		if(response.data=='-1'){
			alert("该收费名称的该收费类别已存在请修改");
			return;
		}
  		alert("操作完成");
  		odin.reset();
  		query2();
  	}
  	function save2(cxobj){	
  		
  		 	   if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		document.all.eka007.value="";
		document.all.aka110.value="";
		odin.setSelectValue("ake003","1");
		document.all.aka069.value="";	
		odin.setSelectValue("aka065","1");
		odin.setSelectValue("aka063","100");
		document.all.aka066.value="";	
		document.all.eka006.value="";
		odin.setSelectValue("aae100","1");
		document.all.eka034.value="";	
        document.all.biaoji.value="1";
	}
	function getAka065(){
		  
	       	var params = {};
	  	params.querySQL = " select * from v_aa10 where aaa100='AKA065' and aaa102 = '"+document.all.aka065.value.replace(/(^\s*)|(\s*$)/g, "")+"'";
	 
	    params.sqlType = "SQL";
	  
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	     
	    var data = odin.ext.decode(req.responseText).data.data;   
	    
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    		 
    		document.all.aka069.value=data[0].aaa105;
    		 
       }
	}
	
	function valid(obj){
 
	  if (odin.round((obj.value-1),4)>0||odin.round((obj.value-(-1)),4)<1){
      alert("自负比例最大一最小零");
       
      }
	}


