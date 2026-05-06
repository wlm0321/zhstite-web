	function getApplyInfo1(){
		if(document.all.aae016.value=="")
	  	    {
	  	       alert("复核状态不能为空");
	  	       return false;   
	  	    }
	  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2"||document.all.aae016.value=="3")
	  	    {
	  	       document.all.shtg.disabled=true;
	  	       document.all.shbtg.disabled=true; 
	  	    }else{
	  	       document.all.shtg.disabled=false;
	  	       document.all.shbtg.disabled=false;
	  	    }
		//document.all.shtg.disabled=true;
		odin.ext.getCmp('kc24List').store.removeAll();
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var akc190=document.all.akc190.value;
		var aaz107=document.all.akb020.value;
		var eac001=document.all.eac001.value;
		var aaz216=document.all.aaz216.value;
		var aae016=document.all.aae016.value;
		var rvDTO={};
		rvDTO.ake010_str=document.all.ake010_str.value;
		rvDTO.ake010_end=document.all.ake010_end.value;
		rvDTO.akc190=document.all.akc190.value;
		rvDTO.aaz107=document.all.akb020.value;
		rvDTO.eac001=document.all.eac001.value;
		rvDTO.aaz216=document.all.aaz216.value;
		rvDTO.aae016=document.all.aae016.value;
		rvDTO.aac003=document.all.aac003.value;
		rvDTO.aae135=document.all.aae135.value;
  		getApplyInfo(rvDTO,getApplyInfoSuccess,null);
	    //odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/medicalmgmt/returnverify/GetApplyInfoAction.do?method=getApplyInfo",{akc190:akc190,eac001:eac001,aaz216:aaz216},getVeryInfoSuccess,null);	
  	}
  	function getApplyInfoSuccess(response){
  		var kc24ListStore=Ext.getCmp("kc24List").store;
  		var kc24ListData=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){		
  			kc24ListData[i]=new Ext.data.Record({});
  			kc24ListData[i].data.check=false;
  			kc24ListData[i].data.aaz107=(response.data[i])[9];
  			kc24ListData[i].data.eaz040=(response.data[i])[19];
  			kc24ListData[i].data.aac003=(response.data[i])[1];
  			kc24ListData[i].data.aaz216=(response.data[i])[10];
  			kc24ListData[i].data.eac001=(response.data[i])[0];
  			kc24ListData[i].data.aac001=(response.data[i])[18];
  			kc24ListData[i].data.akc021=(response.data[i])[2];
  			kc24ListData[i].data.ake023=(response.data[i])[4];
  			kc24ListData[i].data.akc264=(response.data[i])[11];
  			kc24ListData[i].data.akc228=(response.data[i])[12];
  			kc24ListData[i].data.ake029=(response.data[i])[14];
  			kc24ListData[i].data.ake039=(response.data[i])[13];
  			kc24ListData[i].data.ake035=(response.data[i])[15];
  			kc24ListData[i].data.akb067=(response.data[i])[16];
  			kc24ListData[i].data.ake020=(response.data[i])[8];
  			kc24ListData[i].data.aae030=(response.data[i])[5];
  			kc24ListData[i].data.aae031=(response.data[i])[6];
  			kc24ListData[i].data.akc190=(response.data[i])[3]; 
  			kc24ListData[i].data.aka121=(response.data[i])[7]; 	
  			kc24ListData[i].data.elc007=(response.data[i])[17];	
  			kc24ListData[i].data.aae044=(response.data[i])[20];	
  			kc24ListData[i].data.aae016=(response.data[i])[21];			
  		}  
		kc24ListStore.removeAll();
  		kc24ListStore.add(kc24ListData);
  	}
	function save(){
		document.all.biaoji.value="1";
		var store = odin.ext.getCmp('kc24List').store;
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
			odin.getGridJsonData("kc24List");	
            odin.submit(document.ReturnVerifyForm,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		alert("复核通过");
  		odin.reset();
  	}
  	
  	function update(){
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('kc24List').store;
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
			odin.getGridJsonData("kc24List");	 
            odin.submit(document.ReturnVerifyForm,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("复核不通过");
  		odin.reset();
  	}

