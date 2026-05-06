	
	function query(){
		
//			document.all.akc021.value = response.akc021;
//	  		document.all.eke054.value = response.eke054;
//	  		document.all.eke084.value = response.eke084;
		if(document.all.eke054.value=="")
	  	    {
	  	       alert("年份不能为空");
	  	       return false;   
	  	    }
		if(document.all.aae016.value=="")
	  	    {
	  	       alert("复核状态不能为空");
	  	       return false;   
	  	    }
	  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2")
	  	    {
	  	       document.all.shtg.disabled=true;
	  	       document.all.shbtg.disabled=true; 
	  	    }else{
	  	       document.all.shtg.disabled=false;
	  	       document.all.shbtg.disabled=false;
	  	    }
	  	    
	  	    var aac001 = document.all.aac001.value;
	  	    var akc021 = document.all.akc021.value;
			var eke054 = document.all.eke054.value;
			var eke084 = document.all.eke084.value;
	  		var aae016 = document.all.aae016.value;
	  		
	  	
	  	//queryByRetype(eke054,aae016,queryExpMasterSuccess,failfun,null,null);
	  	var sql="select a.eac001 eac001,a.aac003 aac003,b.aab004 aab004,k.akc021 akc021,k.eke083 eke083,k.eke084 eke084,k.aaz308 aaz308,k.aaz002 aaz002,k.aac001 aac001 "+
				"from Ac01 a,Ae10 b,Kcid k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%' and k.eke054 = '" + eke054 + "' and k.eaz002='1' and k.aae016 = '" + aae016 + "'";
	 
	 if (eke084.replace(/(^\s*)|(\s*$)/g, "").length>0 )
	{
	sql=sql+" and k.eke084="+  eke084   ;
	}
  
	if(document.all.aac001.value)
	{
		 
//		alert(document.all.aac001.value);
		sql = sql + " and k.aac001= "+document.all.aac001.value;
	}
	if(document.all.akc021.value)
	{
			 
//		alert(document.all.akc021.value);
		sql = sql + " and k.akc021= " + document.all.akc021.value;
		
	}
		var Medjiancalireverify={};	
		Medjiancalireverify.eke084=document.all.eke084.value;
		Medjiancalireverify.eke054=document.all.eke054.value;
		Medjiancalireverify.aac001=document.all.aac001.value;
		Medjiancalireverify.akc021=document.all.akc021.value;
	 
		var params = {};
		params.querySQL = sql;

  
		params.sqlType = "SQL";
	 	odin.loadPageGridWithQueryParams('grid1', params); 
	 	 
	  	 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.akc021=(response.data[i])[2];
  			grid1Data[i].data.eke083=(response.data[i])[3];
  			grid1Data[i].data.eke084=(response.data[i])[4];	
  			grid1Data[i].data.aaz308=(response.data[i])[5];
  			grid1Data[i].data.aaz002=(response.data[i])[6];
  			grid1Data[i].data.aac001=(response.data[i])[7];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	function failfun(){
  		
  	}
  	function save(){
		document.all.falg.value="1";
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.MedtijiancalreverifyForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
        alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();

  	}
  	
  	function update(){
  		document.all.falg.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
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
			odin.getGridJsonData("grid1");	 
            odin.submit(document.MedtijiancalreverifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		document.all.shbtg.disabled=false;
  		query();
  	}
	 function	print1(){
	  odin.reportPrint("JX03030023","Q001","KSSJ "+document.all.eke054.value+" XZ 1 ZT 1 "   ); 
 
	 
	 }
  	

