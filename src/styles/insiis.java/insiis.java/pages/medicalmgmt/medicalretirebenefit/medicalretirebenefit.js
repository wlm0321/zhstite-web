var aaz159 ="";

function save(){
	 	var store = odin.ext.getCmp('grid2').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择退休后规则");
  	}else{  	
	  	odin.getGridJsonData("grid2");
	 
		odin.submit(document.MedicalRetireForm,saveSuccess,null);
  	}
	function saveSuccess(response){
		alert("操作成功！");
	 	odin.reset();
	}	
	 
		
	}
	function canBenefitPause(record){
	//	document.all.thisForm.reset();
		//人员ID
		document.all.aac001.value = record.aac001;
	 
	 	document.all.aac004.value = record.aac004;
		var aac001 = document.all.aac001.value;
		var sdto ={};
		 
		sdto.aac001=document.all.aac001.value;
		 
		basicVerify(sdto,doVerifySucc,null);
		
	}
	
	
	function doVerifySucc(response){
		 var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.medinsur.length);
          for(var i=0;i<response.data.medinsur.length;i++){
          grid1Data[i]= new Ext.data.Record(response.data.medinsur[i]);
          }
        gridStore.removeAll();
        gridStore.add(grid1Data);
        
        odin.setSelectValue("ekc009",response.data.ekc009);//原医疗人员类别
        document.all.eae007.value = response.data.eae007;//享受开始年月
		//document.all.ekc008.value = response.data.ekc008;//医保基数
		document.all.aic162s.value = odin.Ajax.formatDate(response.data.aic162);		
		
		document.all.aaz001.value = response.data.aaz001;
		 document.all.aab001.value = response.data.aab001;
		 document.all.aab004.value = response.data.aab004;
		
		document.all.ekc002.value = response.data.ekc002;//累计医保缴费月数
		var ekc002 = document.all.ekc002.value;
		if(ekc002==null||ekc002==""){
			document.all.ekc002y.value = 0;
			document.all.ekc002m.value = 0;		
		}else{
			document.all.ekc002y.value = parseInt(parseInt(ekc002)/12);
			document.all.ekc002m.value = parseInt(ekc002)%12;
		}
		
		var aic162s = document.all.aic162s.value; 
		var aic162ss = aic162s.replace("-","");
		var aic162sss = aic162ss.substring(0,6);
		document.all.flag.value=response.data.flag; //0  ac20  1 ac25
	 
		var dto1={};
		dto1.aaz289=response.data.aaz289;
		dto1.flag=response.data.bzflag;
	//	alert(dto1.aaz289);
		doaaz289(dto1,doaaz289suc,null);
	 
		 
	//	 gettuixiu(aaz289);
	} 
	
	function doaaz289suc(response){
		 
				 var gridStore=odin.ext.getCmp("grid2").store;
        var grid2Data=new Array(response.data.length);
          for(var i=0;i<response.data.length;i++){
          grid2Data[i]= new Ext.data.Record(response.data[i]);
          }
        gridStore.removeAll();
        gridStore.add(grid2Data);
        
	}
	
	
	
	
	function doaaz289suc11111111111(){
		var sql=" select aaz289,aaa044 from aa05  where  aae140 like  '2%' ";
		
		
		 var params = {};
	        params.querySQL = sql ;
	        params.sqlType = "SQL";
	          odin.loadPageGridWithQueryParams('grid2', params);
	          
	        
	}    
	function  gettuixiu(aaz289){
	gridStore=	odin.ext.getCmp("grid2").store;
	 alert(gridStore.getCount());
		var zbgz;
		 	var params = {};
	  	params.querySQL = " select eke031 from ka_tx where eke029="+aaz289;
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
	  
    	if(data!=null&&data.length>0){
    	 
    		if(data.length>1){
    			alert("配置有异常，最好联系开发人员！");
    		}
    		zbgz =data[0].eke031.split(",");
    		  for(var i=0;i<zbgz.length;i++){
    		 for(var j=0;j<gridStore.getCount();j++){
    		 	alert(gridStore.getCount());
    	  	 alert(zbgz[i]+" 2");
    	  	if(zbgz[i]==gridStore.getAt(j).get('aaz289')){
    	  		 alert(zbgz[i]+" 1");
    	  		gridStore.getAt(j).set('check',true);
    	  		 
    	  	}
    	   
    	  	  }
    	  	 
    	  	  
    	  }
    		
  
    	  
    	  	
    	 
    	}
    	
	}
	
		     
	   function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	   	var aaz289="";
	   		var ldgz;
	   		gridStore=	odin.ext.getCmp("grid2").store;
	 		
	   		
	  if(Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140")=='20'){
	  	
	  }else  {
	   	gridStore.getAt(rowIndex).set('check',false);
	  	 
	  	return;
	  }
	   		
	   		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
	   	aaz289=	Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aaz289");
	   	 for(var j=0;j<gridStore.getCount();j++){
	   	 	
	   	 	if(j==rowIndex){
	   	 		gridStore.getAt(j).set('check',true);
	   	 		gridStore.getAt(j).set('aac001',document.all.aac001.value);
	   	 	}else{
	   	 		gridStore.getAt(j).set('check',false);
	   	 			gridStore.getAt(j).set('aac001',document.all.aac001.value);
	   	 	}
	   	 }
	   	
	   	
	   	 	var params = {};
	  	params.querySQL = "  select  eaz138 from ea33 t where rownum='1' and aae140='20' and  aaz289="+aaz289;
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
	  
    	if(data!=null&&data.length>0){
    		 
                ldgz=data[0].eaz138.split(",");
	   	 for(var i=0;i<ldgz.length;i++){
	   	 	 for(var j=0;j<gridStore.getCount();j++){
	   	 	 if(ldgz[i]==gridStore.getAt(j).get('aaz289')){ 
    	  	 gridStore.getAt(j).set('check',true);
    	  		 
    	  	}else if (gridStore.getAt(j).get('aae140')=='22'){
    	  		gridStore.getAt(j).set('check',true);
    	  	}else if (gridStore.getAt(j).get('aae140')=='23'){
    	  		gridStore.getAt(j).set('check',true);
    	  	}
    	  	
	   	 	 	
	   	 	 }
	   	 	 
	   	 	
	   	 	
	   	 }
	   		}
	   	 
	   		
	   }
	   
//	   function dd(e){
//	   		var grid = e.grid;
//    var value = e.value;
//    var row = e.row;
//    var column = e.column;
//    var rowData = grid.store.getAt(row);
//     if(rowData.get('aae140')!='20'){
//     	alert(111);
//     	  e.cancel = true;
//     }else{
//     	alert(222);
//     	 e.cancel = false;
//     }
//	   	
//	   }
//	   

