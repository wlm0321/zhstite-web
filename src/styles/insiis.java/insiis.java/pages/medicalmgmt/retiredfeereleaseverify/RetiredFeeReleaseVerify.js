
	function query(){
//		alert(document.all.eac001.value);
		if(document.all.eke054.value==""){
		   alert("年份不能为空！");
	  	   return false;   
		}
		if(document.all.eaz002.value==""){
  	       alert("审核状态不能为空！");
  	       return false;   
	  	}
	  	if(document.all.eaz002.value=="1"||document.all.eaz002.value=="2"){
  	       document.all.shtg.disabled=true;
  	       document.all.shbtg.disabled=true;
	  	}else{
  	       document.all.shtg.disabled=false;
  	       document.all.shbtg.disabled=false;
	  	}
	  	var eke054 = document.all.eke054.value;
	 	var eke084=document.all.eke084.value;
	  	var eaz002 = document.all.eaz002.value;
	  	var eac001 = document.all.eac001.value;	
		retiredQuery(eke054,eke084,eaz002,eac001,queryExpMasterSuccess,failfun,null,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.aab004=(response.data[i])[2];
  			grid1Data[i].data.akc021=(response.data[i])[3];
  			grid1Data[i].data.eke083=(response.data[i])[4];
  			grid1Data[i].data.eke084=(response.data[i])[5];	
  			grid1Data[i].data.aaz308=(response.data[i])[6];
  			grid1Data[i].data.aac001=(response.data[i])[7];
  			grid1Data[i].data.aaz159=(response.data[i])[8];
  			grid1Data[i].data.aaz002=(response.data[i])[9];
  			grid1Data[i].data.aae044=(response.data[i])[10];
  			grid1Data[i].data.aab0041=(response.data[i])[11];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	function failfun(){
  		alert("查询失败！");
  	}
  	function save(){
		document.all.falg.value=1;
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
	  	   document.all.shtg.disabled=false;
	  	   return null;
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.RetiredfeereleaseverifyForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
	function doSuccess(){
        alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();

  	}
  	
  	function update(){
  		document.all.falg.value=2;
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
            odin.submit(document.RetiredfeereleaseverifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		document.all.shbtg.disabled=false;
  		query();
  	}
   
   function	print1(){
  	var dd=5;
  	var cc=" (汇总) ";
  if (document.all.eke084.value.replace(/(^\s*)|(\s*$)/g, "").length<1)	{
  	
  }else{
  if (document.all.eke084.value=='4'){
  	cc="(局计财处下发)";
  }else{
  	cc="(从工资中下发)";
  }
  	 dd=document.all.eke084.value;
  }
  	if(document.all.eke084.value=='0'){
  		
  	}else{
  		 odin.reportPrint("JX03030018","Q001","LX "+dd+" WB "+cc+" KSSJ  "+document.all.eke054.value+" EAC001  "+document.all.eac001.value );  
  	}
  	} 

