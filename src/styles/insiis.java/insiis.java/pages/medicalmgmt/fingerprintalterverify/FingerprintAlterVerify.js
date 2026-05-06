	function openHospitalInfoCommonQuery(){
  	    var flag="1";
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c="+flag+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
		}	
	}
	
	function query(){
		//if(document.all.eac001.value=="")
	  	//    {
	  	//       alert("社保编号不能为空");
	  	//       return false;   
	  	//    }
		var eac001=document.all.eac001.value;
		var aaz107=document.all.aaz107.value;
		var akc190=document.all.akc190.value;
		var qfDTO = {};
		qfDTO.eac001=document.all.eac001.value;
  		qfDTO.aaz107=document.all.aaz107.value;
  		qfDTO.akc190=document.all.akc190.value;
  		queryFingerVerify(qfDTO,queryFingerVerifySuccess,null); 			
  	}
  	
	function queryFingerVerifySuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.aae044=(response.data[i])[2];
  			grid1Data[i].data.akc190=(response.data[i])[3];
  			grid1Data[i].data.ake023=(response.data[i])[4];	
  			grid1Data[i].data.ekc005=(response.data[i])[5];	
  			grid1Data[i].data.aae030=(response.data[i])[6];
  			grid1Data[i].data.aae031=(response.data[i])[7];
  			grid1Data[i].data.aaz217=(response.data[i])[11];
  			grid1Data[i].data.ekc006=(response.data[i])[8];			
  			grid1Data[i].data.ekc007=(response.data[i])[9];
  			grid1Data[i].data.ekc008=(response.data[i])[10];			
  			grid1Data[i].data.eke066=(response.data[i])[13];
  			grid1Data[i].data.eke075=(response.data[i])[12];
  			grid1Data[i].data.ekz023=(response.data[i])[14];
  			grid1Data[i].data.ekz024=(response.data[i])[15];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 function save(){
		document.all.biaoji.value="1";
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
            odin.submit(document.FingerprintAlterVerifyForm,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		alert("审核通过");
  		odin.reset();
  	}
  	
  	function update(){
  		document.all.biaoji.value="2";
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
            odin.submit(document.FingerprintAlterVerifyForm,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("审核不通过");
  		odin.reset();
  	}

